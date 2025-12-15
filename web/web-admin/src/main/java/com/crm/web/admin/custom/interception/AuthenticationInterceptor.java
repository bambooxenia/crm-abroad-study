package com.crm.web.admin.custom.interception;

import com.crm.common.login.LoginUser;
import com.crm.common.login.LoginUserHolder;
import com.crm.common.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    private static final String TOKEN_HEADER = "access-token";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1) 放行预检请求
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }

        String token = request.getHeader(TOKEN_HEADER);
        if (token == null || token.isBlank()) {
            return unauthorized(response, "缺少访问令牌（header: " + TOKEN_HEADER + "）");
        }

        try {
            // 2) 解析 JWT
            Claims claims = JwtUtil.parseToken(token);

            // 3) 兼容多种字段命名
            Long userId = firstNonNull(
                    claims.get("id", Long.class),
                    claims.get("userId", Long.class)
            );
            String userName = firstNonNull(
                    claims.get("username", String.class),
                    claims.get("userName", String.class),
                    claims.get("name", String.class)
            );
            String role = firstNonNull(
                    claims.get("role", String.class),
                    claims.get("authority", String.class)
            );

            if (userId == null) return unauthorized(response, "无效的令牌：缺少用户ID");
            if (userName == null || userName.isBlank()) userName = "unknown";

            // 4) 保存登录态（与尚庭风格一致）
            LoginUserHolder.setLoginUser(new LoginUser(userId, userName));

            // 5) 透传常用上下文，便于控制层/Mapper按角色与ID过滤
            request.setAttribute("currentUserId", userId);
            if (role != null) {
                request.setAttribute("currentUserRole", role);
            }

            return true;
        } catch (ExpiredJwtException e) {
            return unauthorized(response, "令牌已过期");
        } catch (JwtException e) {
            return unauthorized(response, "令牌非法：" + e.getClass().getSimpleName());
        } catch (Exception e) {
            return unauthorized(response, "令牌解析失败");
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // 清理 ThreadLocal，防止内存泄漏
        LoginUserHolder.clear();
    }

    private boolean unauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write("{\"code\":401,\"message\":\"" + message + "\"}");
        return false;
    }

    @SafeVarargs
    private static <T> T firstNonNull(T... values) {
        for (T v : values) {
            if (!Objects.isNull(v)) return v;
        }
        return null;
    }
}
