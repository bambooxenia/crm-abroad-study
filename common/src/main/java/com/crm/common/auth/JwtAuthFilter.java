// com.crm.common.auth.JwtAuthFilter
package com.crm.common.auth;

import com.crm.common.exception.CrmException;
import com.crm.common.result.ResultCodeEnum;
import com.crm.common.utils.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse resp, FilterChain chain)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        // 登录与公开端点直接放行（按需完善）
        if (uri.equals("/admin/login") || uri.equals("/admin/logout")
                || uri.startsWith("/v3/api-docs") || uri.contains("/swagger") || uri.contains("/doc.html")) {
            chain.doFilter(req, resp);
            return;
        }

        try {
            String token = resolveToken(req);
            if (token == null || token.isBlank()) {
                write401(resp, 401, "缺少访问令牌（header: access-token 或 Authorization: Bearer）");
                return;
            }
            var claims = JwtUtil.parseToken(token); // 你自己的 JwtUtil：会抛 CrmException
            req.setAttribute("uid", ((Number)claims.get("userId")).longValue());
            req.setAttribute("username", String.valueOf(claims.get("username")));
            Object role = claims.get("role");
            if (role != null) req.setAttribute("role", String.valueOf(role));
            chain.doFilter(req, resp);
        } catch (CrmException e) {
            write401(resp, e.getCode(), e.getMessage());
        } catch (Exception e) {
            write401(resp, ResultCodeEnum.TOKEN_INVALID.getCode(), ResultCodeEnum.TOKEN_INVALID.getMessage());
        }
    }

    private String resolveToken(HttpServletRequest req) {
        String t = req.getHeader("access-token");
        if (t == null || t.isBlank()) {
            String auth = req.getHeader("Authorization");
            if (auth != null && auth.startsWith("Bearer ")) t = auth.substring(7);
        }
        return t;
    }

    private void write401(HttpServletResponse resp, int code, String msg) throws IOException {
        resp.setStatus(401);
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write("{\"code\":" + code + ",\"message\":\"" + msg + "\"}");
    }
}
