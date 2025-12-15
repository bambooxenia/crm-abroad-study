package com.crm.web.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.crm.common.result.Result;
import com.crm.web.admin.controller.client.AdminClientController;
import com.crm.web.admin.vo.client.ClientCreateReq;
import com.crm.web.admin.vo.client.ClientDetailVo;
import com.crm.web.admin.vo.client.ClientListVo;
import com.crm.web.admin.vo.client.ClientUpdateReq;
import jakarta.validation.Valid;

import java.time.LocalDateTime;

public interface AdminClientService {
    IPage<ClientListVo> page(int pageNo, int pageSize,
                             String name, String phone, String businessType, String progressStatus,
                             String sourceChannel, Long staffId,
                             LocalDateTime createdFrom, LocalDateTime createdTo,
                             Boolean includeDeleted);


    ClientDetailVo getDetailById(Long id);

    Long create(@Valid ClientCreateReq req);

    Boolean update(Long id, @Valid ClientUpdateReq req);
}

