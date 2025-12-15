package com.crm.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.crm.model.entity.AdminUser;
import com.crm.model.enums.AdminRole;
import com.crm.web.admin.vo.system.AdminUserBriefVo;
import com.crm.web.admin.vo.system.AdminUserDetailVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AdminUserMapper extends BaseMapper<AdminUser> {

    /**
     * 后台管理员分页查询（关键词 + 角色过滤 + 软删过滤）
     * @param page    MP 分页对象
     * @param keyword 关键词（匹配 username 或 name）
     * @param role    角色过滤
     */
    IPage<AdminUserBriefVo> pageAdminUserByQuery(
            Page<AdminUserBriefVo> page,
            @Param("keyword") String keyword,
            @Param("role") AdminRole role
    );

    AdminUserBriefVo selectBriefById(Long id);

    AdminUserDetailVo getDetailById(Long id);


}

