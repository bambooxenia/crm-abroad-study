package com.crm.model.enums;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Getter
@Schema(description = "业务类型枚举")
public enum BusinessType implements BaseEnum {

    STUDY(1, "留学"),
    IMMIGRATION(2, "移民");

    @EnumValue
    @JsonValue
    private final int code;
    private final String name;

    BusinessType(int code, String name) {
        this.code = code;
        this.name = name;
    }
}
