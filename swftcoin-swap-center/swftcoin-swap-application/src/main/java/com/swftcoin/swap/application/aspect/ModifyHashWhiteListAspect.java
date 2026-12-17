package com.swftcoin.swap.application.aspect;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Objects;

@Aspect
@Component
@Slf4j
public class ModifyHashWhiteListAspect {
    @Before("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(modifyHashWhiteList))")
    public void managersWhitelist(final JoinPoint joinPoint, ModifyHashWhiteList modifyHashWhiteList) throws Throwable {

        String ip = DataUtils.getRemoteIp(getRequest());
        String ips = DataUtils.getConfig("MODIFY_HASH_WHITE_IP");
        if(ObjectUtil.isEmpty(ips) || !Arrays.asList(ips.split(",")).contains(ip)) {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }
    }

    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
    }

}
