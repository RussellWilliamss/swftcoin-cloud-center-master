package com.swftcoin.swap.common.handlers;

import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.swap.common.base.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 默认的异常处理器
 *
 * @author wangxiaozheng
 *
 */
@Slf4j
@Order(100)
@RestControllerAdvice
public class DefaultExceptionHandler {
    @ExceptionHandler(Exception.class)
    public BaseResponse handlerRechargeWebException(Exception e) {
        log.error("Exception:", e);
        return new BaseResponse(ResponseErrorCodeEnum.UNKNOW);
    }

}
