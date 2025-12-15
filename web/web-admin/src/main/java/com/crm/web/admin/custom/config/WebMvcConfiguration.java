package com.crm.web.admin.custom.config;

import com.crm.web.admin.custom.converter.StringToBaseEnumConverter;
import com.crm.web.admin.custom.interception.AuthenticationInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    @Autowired
    private StringToBaseEnumConverter stringToBaseEnumConverter;

    @Autowired
    private AuthenticationInterceptor authenticationInterceptor;

    @Override
    public void addFormatters(FormatterRegistry registry) {
        // 支持在请求参数中用字符串直接映射到枚举（如 ?status=SIGNED）
        registry.addConverterFactory(this.stringToBaseEnumConverter);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this.authenticationInterceptor)
                .addPathPatterns("/admin/**")
                // 登录相关放行
                .excludePathPatterns(
                        "/admin/login/**",
                        "/admin/me",      // 若你的 /admin/me 需要登录可移除此行
                        "/admin/logout"   // 若需要登录校验也可移除此行
                )
                // Knife4j / Swagger 文档放行，避免被拦截器拦住
                .excludePathPatterns(
                        "/v3/api-docs/**",
                        "/swagger-ui/**",
                        "/doc.html",
                        "/swagger-resources/**",
                        "/webjars/**"
                )
                // 常见静态与错误页放行（可按需保留）
                .excludePathPatterns(
                        "/error",
                        "/favicon.ico"
                );
    }
}
