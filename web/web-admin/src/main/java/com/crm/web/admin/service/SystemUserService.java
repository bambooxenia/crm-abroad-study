package com.crm.web.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.crm.model.enums.AdminRole;
import com.crm.web.admin.vo.system.AdminUserBriefVo;
import com.crm.web.admin.vo.system.AdminUserCreateVo;
import com.crm.web.admin.vo.system.AdminUserDetailVo;
import com.crm.web.admin.vo.system.AdminUserUpdateVo;

public interface SystemUserService {

    /**
     * 分页查询后台用户
     */
    IPage<AdminUserBriefVo> page(int pageNo, int pageSize, String keyword, AdminRole role);

        /**
         * 查询后台管理员详情
         * @param id 管理员ID
         * @return 详情VO
         */
        AdminUserDetailVo getDetailById(Long id);



    /**
     * 创建后台用户
     * @return 新用户ID
     */
    Long create(AdminUserCreateVo req);

    /**
     * 更新后台用户信息
     * @param id 用户ID
     * @param req 更新参数
     * @return 是否更新成功
     */
    boolean update(Long id, AdminUserUpdateVo req);

    /**
     * 删除后台用户（软删）
     */
    boolean delete(Long id);
}

