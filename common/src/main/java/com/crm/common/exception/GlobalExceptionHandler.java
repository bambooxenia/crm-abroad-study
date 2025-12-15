package com.crm.common.exception;

import com.crm.common.result.Result;
import com.crm.common.result.ResultCodeEnum;
import jakarta.validation.ConstraintViolationException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler {

    @ExceptionHandler(CrmException.class)
    public Result<?> handleCrm(CrmException e) {
        return Result.fail(e.getCode(), e.getMessage());
    }

    // 参数校验相关，统一转 202
    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class,
            ConstraintViolationException.class, HttpMessageNotReadableException.class,
            IllegalArgumentException.class})
    public Result<?> handleParam(Exception e) {
        return Result.fail(ResultCodeEnum.PARAM_ERROR.getCode(), ResultCodeEnum.PARAM_ERROR.getMessage());
    }

    // 兜底：其它异常 → 203 服务异常
    @ExceptionHandler(Throwable.class)
    public Result<?> handleAll(Throwable e) {
        return Result.fail(ResultCodeEnum.SERVICE_ERROR.getCode(), ResultCodeEnum.SERVICE_ERROR.getMessage());
    }
}

