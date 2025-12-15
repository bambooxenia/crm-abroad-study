package com.crm.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Getter
@Schema(description = "申请进度枚举")
public enum ProgressStatus implements BaseEnum {

    CONSULTATION(1, "咨询中"),
    SIGNED(2, "已签约"),
    LANGUAGE_COURSE_DONE(3, "语言课程完成"),
    COMPANY_REGISTERED(4, "公司注册完成"),
    VISA_GRANTED(5, "签证获批"),
    ARRIVED(6, "已抵达");

    @EnumValue
    @JsonValue
    private final int code;
    private final String name;

    ProgressStatus(int code, String name) {
        this.code = code;
        this.name = name;
    }
}