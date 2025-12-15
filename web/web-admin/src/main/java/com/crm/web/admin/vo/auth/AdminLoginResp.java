package com.crm.web.admin.vo.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "AdminLoginResp")
public class AdminLoginResp {
    private Long   userId;
    private String username;
    private String role;     // ADMIN / STAFF（可选）
    private String token;    // access-token
    private Long   expireAt; // 过期时间戳(秒) —— 方便前端展示
}

