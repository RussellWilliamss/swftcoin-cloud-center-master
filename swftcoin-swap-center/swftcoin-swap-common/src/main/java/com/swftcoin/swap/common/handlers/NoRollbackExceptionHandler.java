package com.swftcoin.swap.common.handlers;


import com.swftcoin.infrastructure.exception.NoRollbackException;
import com.swftcoin.swap.common.base.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author wangxiaozheng
 *
 */
@Slf4j
@Order(2)
@RestControllerAdvice
public class NoRollbackExceptionHandler {

    @ExceptionHandler(NoRollbackException.class)
    public BaseResponse handlerRechargeWebException(NoRollbackException e) {
        return new BaseResponse(e);
    }
}
