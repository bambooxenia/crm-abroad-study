package com.crm.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.crm.common.exception.CrmException;
import com.crm.common.result.ResultCodeEnum;
import com.crm.common.validation.ClientProgressValidator;
import com.crm.model.entity.AdminUser;
import com.crm.model.entity.ClientInfo;
import com.crm.model.enums.BusinessType;
import com.crm.model.enums.Gender;
import com.crm.model.enums.ProgressStatus;
import com.crm.web.admin.mapper.AdminUserMapper;
import com.crm.web.admin.mapper.ClientInfoMapper;
import com.crm.web.admin.service.AdminClientService;
import com.crm.web.admin.vo.client.ClientCreateReq;
import com.crm.web.admin.vo.client.ClientDetailVo;
import com.crm.web.admin.vo.client.ClientListVo;
import com.crm.web.admin.vo.client.ClientUpdateReq;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminClientServiceImpl implements AdminClientService {

    @Autowired
    private final ClientInfoMapper clientInfoMapper;

    @Autowired
    private final AdminUserMapper adminUserMapper;

    @Override
    public IPage<ClientListVo> page(int pageNo, int pageSize,
                                    String name, String phone, String businessType, String progressStatus,
                                    String sourceChannel, Long staffId,
                                    LocalDateTime createdFrom, LocalDateTime createdTo,
                                    Boolean includeDeleted) {

        Page<ClientListVo> page = Page.of(pageNo, pageSize);
        List<ClientListVo> records = clientInfoMapper.selectPageVo(
                page, name, phone, businessType, progressStatus, sourceChannel,
                staffId, createdFrom, createdTo, Boolean.TRUE.equals(includeDeleted)
        );
        page.setRecords(records);
        return page;
    }

    @Override
    public ClientDetailVo getDetailById(Long id) {
        ClientDetailVo vo = clientInfoMapper.selectDetailVoById(id);
        if (vo == null) {
            // 不存在或已删除
            throw new com.crm.common.exception.CrmException(com.crm.common.result.ResultCodeEnum.DATA_ERROR);
        }

        // 便捷字段：studyClient / immigrationClient
        vo.setStudyClient("STUDY".equalsIgnoreCase(vo.getBusinessType()));
        vo.setImmigrationClient("IMMIGRATION".equalsIgnoreCase(vo.getBusinessType()));

        // hasContract / hasAppointment
        if (vo.getContractCount() != null) {
            vo.setHasContract(vo.getContractCount() > 0);
        } else {
            vo.setHasContract(vo.getLatestContractId() != null);
        }
        if (vo.getAppointmentCount() != null) {
            vo.setHasAppointment(vo.getAppointmentCount() > 0);
        } else {
            vo.setHasAppointment(vo.getNextAppointmentId() != null);
        }

        return vo;
    }

    @Override
    public Long create(ClientCreateReq req) {
        // 1) 解析枚举（非法即 202）
        Gender gender = parseGender(req.getGender());
        BusinessType bt = parseBusinessType(req.getBusinessType());
        ProgressStatus ps = req.getProgressStatus() == null || req.getProgressStatus().isBlank()
                ? ProgressStatus.CONSULTATION
                : parseProgress(req.getProgressStatus());

        // 2) 进度-业务类型相容校验（沿用之前的校验器）
        ClientProgressValidator.assertAllowed(bt.name(), ps.name());

        // 3) 校验 staffId 存在且未删
        AdminUser staff = adminUserMapper.selectOne(new LambdaQueryWrapper<AdminUser>()
                .eq(AdminUser::getId, req.getStaffId())
                .eq(AdminUser::getIsDeleted, 0)
                .last("limit 1"));
        if (staff == null) throw new CrmException(ResultCodeEnum.DATA_ERROR); // 204

        // 4) 组装实体（注意：这里给枚举字段赋值的是“枚举对象”，不是字符串）
        ClientInfo e = new ClientInfo();
        e.setName(req.getName());
        e.setGender(gender);
        e.setPhone(req.getPhone());
        e.setContactInfo(req.getContactInfo());
        e.setSourceChannel(req.getSourceChannel());
        e.setBusinessType(bt);
        e.setProgressStatus(ps);
        e.setStaffId(req.getStaffId());
        // STUDY
        e.setIntendedMajor(req.getIntendedMajor());
        e.setCurrentEducation(req.getCurrentEducation());
        e.setJapaneseLevel(req.getJapaneseLevel());
        // IMMIGRATION
        e.setInvestmentDirection(req.getInvestmentDirection());
        e.setFamilyStatus(req.getFamilyStatus());
        e.setIsDeleted(0);

        // 5) 插入（抓手机号唯一）
        try {
            clientInfoMapper.insert(e);
        } catch (DuplicateKeyException ex) {
            throw new CrmException(ResultCodeEnum.ADMIN_ACCOUNT_EXIST_ERROR); // 301
        }
        return e.getId();
    }

    @Override
    public Boolean update(Long id, ClientUpdateReq req) {
        // 1) 取旧数据
        ClientInfo db = clientInfoMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ClientInfo>()
                        .eq(ClientInfo::getId, id)
                        .eq(ClientInfo::getIsDeleted, 0)
                        .last("limit 1")
        );
        if (db == null) throw new CrmException(ResultCodeEnum.DATA_ERROR); // 204

        // 2) 乐观锁时间解析
        LocalDateTime oldUpdateTime;
        try {
            oldUpdateTime = LocalDateTime.parse(req.getUpdateTime(),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (Exception e) {
            throw new CrmException(ResultCodeEnum.PARAM_ERROR); // 202
        }

        // 3) 计算“将要生效”的业务类型/进度（可能部分为空 -> 继承 DB 值）
        BusinessType willBt = req.getBusinessType() != null ? parseBusinessType(req.getBusinessType()) : db.getBusinessType();
        ProgressStatus willPs = req.getProgressStatus() != null ? parseProgress(req.getProgressStatus()) : db.getProgressStatus();
        // 若两者任一发生变更或都非空，做一次相容校验
        ClientProgressValidator.assertAllowed(willBt.name(), willPs.name());

        // 4) 只更新非空字段（枚举字段同样只在传入时才赋值）
        ClientInfo e = new ClientInfo();
        e.setId(id);
        if (req.getName() != null)           e.setName(req.getName());
        if (req.getGender() != null)         e.setGender(parseGender(req.getGender()));
        if (req.getPhone() != null)          e.setPhone(req.getPhone());
        if (req.getContactInfo() != null)    e.setContactInfo(req.getContactInfo());
        if (req.getSourceChannel() != null)  e.setSourceChannel(req.getSourceChannel());
        if (req.getBusinessType() != null)   e.setBusinessType(willBt);
        if (req.getProgressStatus() != null) e.setProgressStatus(willPs);
        // STUDY
        if (req.getIntendedMajor() != null)     e.setIntendedMajor(req.getIntendedMajor());
        if (req.getCurrentEducation() != null)  e.setCurrentEducation(req.getCurrentEducation());
        if (req.getJapaneseLevel() != null)     e.setJapaneseLevel(req.getJapaneseLevel());
        // IMMIGRATION
        if (req.getInvestmentDirection() != null) e.setInvestmentDirection(req.getInvestmentDirection());
        if (req.getFamilyStatus() != null)        e.setFamilyStatus(req.getFamilyStatus());
        // staffId（仅 ADMIN 可改）——等接入登录态再判断
        if (req.getStaffId() != null) e.setStaffId(req.getStaffId());

        // 5) 带乐观锁更新（命中 uk_phone 抛 301）
        try {
            int n = clientInfoMapper.updateByIdWithLock(e, oldUpdateTime);
            if (n == 0) throw new CrmException(ResultCodeEnum.REPEAT_SUBMIT); // 206
        } catch (DuplicateKeyException ex) {
            throw new CrmException(ResultCodeEnum.ADMIN_ACCOUNT_EXIST_ERROR); // 301
        }
        return Boolean.TRUE;
    }


//
//    @Override
//    public Boolean delete(Long id) {
//        return null;
//    }

    private Gender parseGender(String s) {
        if (s == null) throw new CrmException(ResultCodeEnum.PARAM_ERROR);
        String v = s.trim().toUpperCase();
        switch (v) {
            case "1": case "M": case "MALE": case "男": return Gender.MALE;
            case "2": case "F": case "FEMALE": case "女": return Gender.FEMALE;
            default: throw new CrmException(ResultCodeEnum.PARAM_ERROR);
        }
    }

    private BusinessType parseBusinessType(String s) {
        if (s == null || s.isBlank()) throw new CrmException(ResultCodeEnum.PARAM_ERROR);
        String v = s.trim().toUpperCase();
        switch (v) {
            case "1": case "STUDY":       return BusinessType.STUDY;
            case "2": case "IMMIGRATION": return BusinessType.IMMIGRATION;
            default: throw new CrmException(ResultCodeEnum.PARAM_ERROR);
        }
    }

    private ProgressStatus parseProgress(String s) {
        if (s == null || s.isBlank()) return ProgressStatus.CONSULTATION;
        String v = s.trim().toUpperCase();
        try { return ProgressStatus.valueOf(v); }
        catch (Exception e) { throw new CrmException(ResultCodeEnum.PARAM_ERROR); }
    }

}
