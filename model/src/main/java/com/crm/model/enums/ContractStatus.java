package com.crm.model.enums;

import lombok.Getter;

/**
 * 合同状态枚举
 */
@Getter
public enum ContractStatus implements BaseEnum {

    ACTIVE(1, "进行中"),
    COMPLETED(2, "已完成"),
    CANCELLED(3, "已取消");

    private final int code;
    private final String name;

    ContractStatus(int code, String name) {
        this.code = code;
        this.name = name;
    }
}

