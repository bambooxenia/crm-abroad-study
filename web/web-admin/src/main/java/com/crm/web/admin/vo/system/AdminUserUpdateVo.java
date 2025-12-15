package com.crm.web.admin.vo.system;

import com.crm.model.enums.AdminRole;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "后台用户更新请求 VO")
public class AdminUserUpdateVo {

    @Schema(description = "姓名（可选）")
    @Size(max = 50, message = "姓名长度不能超过50个字符")
    private String name;

    @Schema(description = "手机号（可选）")
    @Size(max = 20, message = "手机号长度不能超过20个字符")
    private String phone;

    @Schema(description = "联系方式（可选，微信/LINE/邮箱等）")
    @Size(max = 100, message = "联系方式长度不能超过100个字符")
    private String contactInfo;

    @Schema(description = "角色（必填）", example = "STAFF")
    @NotNull(message = "角色不能为空")
    private AdminRole role;

    @Schema(description = "新密码（可选，不传则不修改密码）")
    @Size(min = 6, max = 255, message = "密码长度必须在6~255个字符之间")
    private String password;
}
