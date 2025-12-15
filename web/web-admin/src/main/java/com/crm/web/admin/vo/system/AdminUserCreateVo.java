package com.crm.web.admin.vo.system;

import com.crm.model.enums.AdminRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminUserCreateVo {

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotBlank
    private String phone;

    @NotBlank
    private String contactInfo;

    @NotNull(message = "权限不能为空")
    private AdminRole role;
}
