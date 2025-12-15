package com.crm.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.crm.model.enums.AdminRole;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 后台用户表
 */
@Schema(description = "后台用户表")
@TableName(value = "admin_user")
@Data
public class AdminUser extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "登录用户名")
    @TableField(value = "username")
    private String username;

    @Schema(description = "登录密码（加密存储）")
    @TableField(value = "password")
    private String password;

    @Schema(description = "姓名")
    @TableField(value = "name")
    private String name;

    @Schema(description = "手机号")
    @TableField(value = "phone")
    private String phone;

    @Schema(description = "联系方式（微信、LINE、邮箱等）")
    @TableField(value = "contact_info")
    private String contactInfo;

    @Schema(description = "角色：ADMIN超级管理员 STAFF普通工作人员")
    @TableField(value = "role")
    private AdminRole role;
}
