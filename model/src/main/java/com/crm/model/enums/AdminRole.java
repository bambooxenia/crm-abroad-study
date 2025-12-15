package com.crm.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum AdminRole implements BaseEnum {

    ADMIN(1, "超级管理员"),
    STAFF(2, "普通工作人员");

    private final int code;
    private final String label; // 避免和 Enum.name() 混淆，别叫 name

    AdminRole(int code, String label) {
        this.code = code;
        this.label = label;
    }

    /** 序列化：只输出 code（如 1 / 2） */
    @JsonValue
    public int getCode() {
        return code;
    }

    @Override
    public String getName() {
        return "";
    }

    /** 反序列化：支持 1/2 或 "1"/"2" */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AdminRole from(Object raw) {
        if (raw == null) return null;
        String s = String.valueOf(raw).trim();
        if (s.matches("\\d+")) {
            int c = Integer.parseInt(s);
            for (AdminRole r : values()) if (r.code == c) return r;
        }
        // 可选：同时兼容 "ADMIN"/"STAFF"
        for (AdminRole r : values()) if (r.name().equalsIgnoreCase(s)) return r;
        throw new IllegalArgumentException("Invalid AdminRole: " + raw);
    }
}
