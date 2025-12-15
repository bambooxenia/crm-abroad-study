// com.crm.web.admin.controller.auth.AdminAuthController
package com.crm.web.admin.controller.auth;

import com.crm.common.result.Result;
import com.crm.web.admin.service.AdminAuthService;
import com.crm.web.admin.vo.auth.AdminLoginReq;
import com.crm.web.admin.vo.auth.AdminLoginResp;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台登录与账号")
@RestController
@RequestMapping("/admin")
public class AdminAuthController {

    @Autowired
    private AdminAuthService authService;

    @Operation(summary = "登录（签发 access-token）")
    @PostMapping("/login")
    public Result<AdminLoginResp> login(@Valid @RequestBody AdminLoginReq req) {
        return Result.ok(authService.login(req));
    }

    @Operation(summary = "当前登录用户信息")
    @GetMapping("/me")
    public Result<AdminLoginResp> me(@RequestAttribute(name = "uid", required = false) Long uid,
                                     @RequestAttribute(name = "username", required = false) String username,
                                     @RequestAttribute(name = "role", required = false) String role) {
        AdminLoginResp resp = new AdminLoginResp();
        resp.setUserId(uid);
        resp.setUsername(username);
        resp.setRole(role);
        resp.setToken(null);
        resp.setExpireAt(null);
        return Result.ok(resp);
    }

    @Operation(summary = "注销（无状态，前端丢弃token即可）")
    @PostMapping("/logout")
    public Result<Boolean> logout() {
        return Result.ok(Boolean.TRUE);
    }
}
