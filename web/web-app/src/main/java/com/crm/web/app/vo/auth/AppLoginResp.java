package com.crm.web.app.vo.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.Instant;

@Schema(description = "APP登录响应")
@Data
public class AppLoginResp {
    private String token;
    private Instant expiresAt;

    @Schema(description = "客户ID")
    private Long clientId;

    @Schema(description = "姓名")
    private String name;
}
