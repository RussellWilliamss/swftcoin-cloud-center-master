package com.swftcoin.swap.application.aspect;

import cn.hutool.core.util.ObjectUtil;
import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.model.CityResponse;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.api.request.BaseReqModel;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.IpUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.*;

@Aspect
@Component
@Slf4j
@Order(2)
public class SwapLimitCountryAspect {



    @Before("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(swapLimitCountry)")
    public void limitCountry(final JoinPoint joinPoint, SwapLimitCountry swapLimitCountry) {

        String ip = DataUtils.getRemoteIp(getRequest());
        try {
            String ips = DataUtils.getConfig("WHITE_IP");
            if(ObjectUtil.isEmpty(ips) || !new ArrayList<>(Arrays.asList(ips.split(","))).contains(ip)){

                String country = DataUtils.getConfig("SWFT_SWAP_DENY_COUNTRY_CODE");
                if(!ObjectUtil.isEmpty(swapLimitCountry.countryCode())){
                    country = swapLimitCountry.countryCode();
                }

                //校验 ip
                String code =  IpUtils.getCountryCode(ip);
                if (!ObjectUtil.isEmpty(code)
                        && !ObjectUtil.isEmpty(country)
                        && new ArrayList<>(Arrays.asList(country.split(","))).contains(code)
                ) {
                    throw new BusinessException(ResponseErrorCodeEnum.NO_SUPPORT_COUNTRY);
                }
            }
        }catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("[IP:" + ip + " visit " + getRequest().getRequestURI() + "] limitCountry parser params error, skip printing", e);
        }
    }


    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
    }

}
