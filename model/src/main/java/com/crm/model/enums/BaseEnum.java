package com.crm.model.enums;
import com.fasterxml.jackson.annotation.JsonValue;

    /**
     * 枚举基类，统一规范枚举的结构
     */
    public interface BaseEnum {

        /**
         * 获取枚举的编码值（存数据库的值）
         */
        @JsonValue
        int getCode();

        /**
         * 获取枚举的显示名称（返回给前端展示用）
         */
        String getName();


}
