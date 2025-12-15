package com.crm.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 预约状态枚举
 */
@Getter
@Schema(description = "预约状态枚举")
public enum AppointmentStatus {

    @Schema(description = "待确认")
    PENDING("PENDING", "待确认"),

    @Schema(description = "已确认")
    CONFIRMED("CONFIRMED", "已确认"),

    @Schema(description = "已取消")
    CANCELLED("CANCELLED", "已取消");

    private final String code;
    private final String description;

    AppointmentStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }
}
