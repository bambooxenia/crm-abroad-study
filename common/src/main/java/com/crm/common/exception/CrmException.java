package com.crm.common.exception;

import com.crm.common.result.ResultCodeEnum;
import lombok.Data;

@Data

public class CrmException extends RuntimeException {
    private Integer code;
    public CrmException(Integer code, String msg) {
        super(msg);
        this.code = code;
    }
    public CrmException(ResultCodeEnum resultCodeEnum) {
        super(resultCodeEnum.getMessage());
        this.code = resultCodeEnum.getCode();
    }
}
