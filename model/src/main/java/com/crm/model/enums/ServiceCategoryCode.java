package com.crm.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 增值服务分类编码
 */
@Getter
@Schema(description = "增值服务分类编码枚举")
public enum ServiceCategoryCode {

    @Schema(description = "通用服务")
    GENERAL("GENERAL", "通用服务"),

    @Schema(description = "留学服务")
    STUDY("STUDY", "留学服务"),

    @Schema(description = "移民服务")
    IMMIGRATION("IMMIGRATION", "移民服务");

    private final String code;
    private final String description;

    ServiceCategoryCode(String code, String description) {
        this.code = code;
        this.description = description;
    }
}

