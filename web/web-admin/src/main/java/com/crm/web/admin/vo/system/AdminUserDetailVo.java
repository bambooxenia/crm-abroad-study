package com.crm.web.admin.vo.system;

import com.crm.model.enums.AdminRole;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(name = "AdminUserDetailVo", description = "后台用户-详情视图对象")
public class AdminUserDetailVo {

    @Schema(description = "管理员ID")
    private Long id;

    @Schema(description = "登录用户名")
    private String username;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "联系方式（微信/LINE/邮箱等）")
    private String contactInfo;

    @Schema(description = "角色：ADMIN / STAFF 枚举值")
    private AdminRole role;

    @Schema(description = "角色编码（枚举中的 code）")
    private Integer roleCode;

    @Schema(description = "角色名称（枚举中的 name）")
    private String roleName;

    @Schema(description = "是否删除 0否 1是")
    private Integer isDeleted;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
