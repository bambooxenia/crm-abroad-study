package com.crm.web.app.vo.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Schema(description = "APP登录请求")
@Data
public class AppLoginReq {
    @NotBlank(message = "手机号必填")
    private String phone;

    @NotBlank(message = "密码必填")
    private String password;
}

