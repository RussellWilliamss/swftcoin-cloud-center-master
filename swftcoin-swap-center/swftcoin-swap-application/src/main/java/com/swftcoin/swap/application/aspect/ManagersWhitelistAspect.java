package com.swftcoin.swap.application.aspect;

import cn.hutool.core.util.ObjectUtil;
import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.model.CityResponse;
import com.swftcoin.db.dao.configParam.ConfigParamMapper;
import com.swftcoin.db.dao.configParam.ConfigParamPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.BaseReqModel;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Aspect
@Component
@Slf4j
public class ManagersWhitelistAspect {

    @Before("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(managersWhitelist))")
    public void managersWhitelist(final JoinPoint joinPoint, ManagersWhitelist managersWhitelist) throws Throwable {

        String ip = DataUtils.getRemoteIp(getRequest());
        String ips = DataUtils.getConfig("MANAGE_SYS_WHITE_IP");
        if(ObjectUtil.isEmpty(ips) || !Arrays.asList(ips.split(",")).contains(ip)) {
            throw new BusinessException(ResponseErrorCodeEnum.MANAGE_SYS_NO_SUPPORT_COUNTRY);
        }
    }

    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
    }

}
