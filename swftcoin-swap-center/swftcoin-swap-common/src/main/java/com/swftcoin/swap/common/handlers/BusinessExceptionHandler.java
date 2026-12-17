package com.swftcoin.swap.common.handlers;


import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.base.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * @author wangxiaozheng
 *
 */
@Slf4j
@Order(0)
@RestControllerAdvice
public class BusinessExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public BaseResponse handlerRechargeWebException(BusinessException e) {
        return new BaseResponse(e);
    }
}
