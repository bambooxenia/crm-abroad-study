package com.crm.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crm.common.exception.CrmException;
import com.crm.common.result.ResultCodeEnum;
import com.crm.model.entity.AdminUser;
import com.crm.model.enums.AdminRole;
import com.crm.web.admin.mapper.AdminUserMapper;
import com.crm.web.admin.service.SystemUserService;
import com.crm.web.admin.vo.system.AdminUserBriefVo;
import com.crm.web.admin.vo.system.AdminUserCreateVo;
import com.crm.web.admin.vo.system.AdminUserDetailVo;
import com.crm.web.admin.vo.system.AdminUserUpdateVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;


@Service  // ← 关键：让 Spring 注册成 Bean
public class SystemUserServiceImpl extends ServiceImpl<AdminUserMapper, AdminUser>
        implements SystemUserService {

    @Autowired
    private AdminUserMapper adminUserMapper;
    private final PasswordEncoder passwordEncoder;

    public SystemUserServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }



    @Override
    public IPage<AdminUserBriefVo> page(int pageNo, int pageSize, String keyword, AdminRole role) {
        Page<AdminUserBriefVo> page = new Page<>(pageNo, pageSize);
        return adminUserMapper.pageAdminUserByQuery(page, keyword, role);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminUserDetailVo getDetailById(Long id) {
        AdminUserDetailVo vo = adminUserMapper.getDetailById(id);
        if (vo != null && vo.getRole() != null) {
            vo.setRoleCode(vo.getRole().getCode());
            vo.setRoleName(vo.getRole().getName());
        }
        return vo;
    }

    @Override
    @Transactional
    public Long create(AdminUserCreateVo req) {
        // 检查用户名是否已存在
        long count = lambdaQuery()
                .eq(AdminUser::getUsername, req.getUsername())
                .count();
        if (count > 0) {
            throw new CrmException(ResultCodeEnum.ADMIN_ACCOUNT_EXIST_ERROR);
        }

        // 检查手机号是否已存在（非空时）
        if (req.getPhone() != null && !req.getPhone().isEmpty()) {
            long phoneCount = lambdaQuery()
                    .eq(AdminUser::getPhone, req.getPhone())
                    .count();
            if (phoneCount > 0) {
                throw new CrmException(ResultCodeEnum.APP_REGISTER_PHONE_EXISTS);
            }
        }

        // 构造实体，给 null 字段赋默认值
        AdminUser entity = new AdminUser();
        entity.setUsername(req.getUsername() != null ? req.getUsername() : "");
        entity.setPassword(passwordEncoder.encode(
                req.getPassword() != null ? req.getPassword() : "123456" // 默认密码
        ));
        entity.setName(req.getName() != null ? req.getName() : "");
        entity.setPhone(req.getPhone() != null ? req.getPhone() : "");
        entity.setContactInfo(req.getContactInfo() != null ? req.getContactInfo() : "");
        entity.setRole(req.getRole() != null ? req.getRole() : AdminRole.STAFF); // 默认普通工作人员
        entity.setIsDeleted(0);
        entity.setCreateTime(LocalDateTime.now());
        entity.setUpdateTime(LocalDateTime.now());

        save(entity);
        return entity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(Long id, AdminUserUpdateVo req) {
        // 1) 目标用户是否存在 & 未被删除
        AdminUser db = getById(id);
        if (db == null || (db.getIsDeleted() != null && db.getIsDeleted() == 1)) {
            throw new CrmException(ResultCodeEnum.DATA_ERROR); // 可换成更贴切的枚举
        }

        // 2) 手机号唯一性（当请求里带了 phone 且与当前不同才校验）
        if (StringUtils.hasText(req.getPhone()) && !req.getPhone().equals(db.getPhone())) {
            long phoneCount = lambdaQuery()
                    .eq(AdminUser::getPhone, req.getPhone())
                    .ne(AdminUser::getId, id)
                    .count();
            if (phoneCount > 0) {
                throw new CrmException(ResultCodeEnum.APP_REGISTER_PHONE_EXISTS);
            }
        }

        // 3) 选择性更新（只更新非 null 的字段，避免把数据库里已有值置空）
        LocalDateTime now = LocalDateTime.now();
        var uw = com.baomidou.mybatisplus.core.toolkit.Wrappers.<AdminUser>lambdaUpdate()
                .eq(AdminUser::getId, id)
                .set(req.getName() != null, AdminUser::getName, req.getName())
                .set(req.getPhone() != null, AdminUser::getPhone, req.getPhone())
                .set(req.getContactInfo() != null, AdminUser::getContactInfo, req.getContactInfo())
                .set(req.getRole() != null, AdminUser::getRole, req.getRole())
                // 只有当密码有内容时才更新，并进行加密
                .set(StringUtils.hasText(req.getPassword()), AdminUser::getPassword,
                        StringUtils.hasText(req.getPassword()) ? passwordEncoder.encode(req.getPassword()) : null)
                .set(AdminUser::getUpdateTime, now);

        return update(uw);
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Long id) {
        // 软删：is_deleted=1，同时更新时间
        var uw = com.baomidou.mybatisplus.core.toolkit.Wrappers.<AdminUser>lambdaUpdate()
                .eq(AdminUser::getId, id)
                .set(AdminUser::getIsDeleted, 1)
                .set(AdminUser::getUpdateTime, LocalDateTime.now());
        return update(uw);
    }
}
