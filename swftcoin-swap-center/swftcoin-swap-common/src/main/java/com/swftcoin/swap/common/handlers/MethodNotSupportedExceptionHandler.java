package com.swftcoin.swap.common.handlers;


import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.NoRollbackException;
import com.swftcoin.swap.common.base.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author wangxiaozheng
 *
 */
@Slf4j
@Order(3)
@RestControllerAdvice
public class MethodNotSupportedExceptionHandler {

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public BaseResponse handlerRechargeWebException(HttpRequestMethodNotSupportedException e) {
        return new BaseResponse(ResponseErrorCodeEnum.LLEGAL_REQUEST);
    }
}
