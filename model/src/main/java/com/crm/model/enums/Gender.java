package com.crm.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Getter
@Schema(description = "性别枚举")
public enum Gender implements BaseEnum {

    MALE(1, "男"),
    FEMALE(2, "女");

    @EnumValue // 存入数据库的值
    @JsonValue
    private final int code;
    private final String name;

    Gender(int code, String name) {
        this.code = code;
        this.name = name;
    }
}
