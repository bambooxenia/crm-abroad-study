package com.crm.web.admin.custom.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(
                new Info()
                        .title("留学移民CRM 后台管理 API")
                        .version("1.0")
                        .description("留学/移民信息管理系统-后台管理接口文档"));
    }

    /** 登录与账号 */
    @Bean
    public GroupedOpenApi loginAPI() {
        return GroupedOpenApi.builder()
                .group("后台登录与账号")
                .pathsToMatch(
                        "/admin/login/**",
                        "/admin/me",
                        "/admin/logout"
                )
                .build();
    }

    /** 系统管理（如后台用户、角色、权限等——如果有 system 模块的话） */
    @Bean
    public GroupedOpenApi systemAPI() {
        return GroupedOpenApi.builder()
                .group("系统信息管理")
                .pathsToMatch(
                        "/admin/system/**"
                )
                .build();
    }

    /** 客户管理 */
    @Bean
    public GroupedOpenApi clientAPI() {
        return GroupedOpenApi.builder()
                .group("客户管理")
                .packagesToScan("com.crm.web.admin.controller.client") // 加上这一行
                .pathsToMatch("/admin/client/**")                      // 保留
                .build();
    }

    /** 增值服务管理 */
    @Bean
    public GroupedOpenApi serviceAPI() {
        return GroupedOpenApi.builder()
                .group("增值服务管理")
                .pathsToMatch(
                        "/admin/service/**"
                )
                .build();
    }

    /** 预约咨询与进度 */
    @Bean
    public GroupedOpenApi appointmentAPI() {
        return GroupedOpenApi.builder()
                .group("预约与进度管理")
                .pathsToMatch(
                        "/admin/appointment/**"
                )
                .build();
    }

    /** 合同与资料 */
    @Bean
    public GroupedOpenApi contractAPI() {
        return GroupedOpenApi.builder()
                .group("合同与资料管理")
                .pathsToMatch(
                        "/admin/contract/**"
                )
                .build();
    }

    /** App用户管理 */
    @Bean
    public GroupedOpenApi appUserAPI() {
        return GroupedOpenApi.builder()
                .group("App用户管理")
                .pathsToMatch(
                        "/admin/appUser/**"
                )
                .build();
    }
}

