package com.swftcoin.swap.application.filter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import cn.hutool.core.util.ObjectUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.base.BaseResponse;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@Order(1)
public class IpInterceptionFilter implements Filter {

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private RedisUtil redisUtil;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        String userIp = DataUtils.getRemoteIp(httpServletRequest);
        String value = redisUtil.hget(Constants.ATTACKER_IP_INTERCEPTION,userIp);
        if (!StringUtils.isEmpty(value)){
            log.info("IpInterceptionFilter : userIp :"+userIp);
            DataUtils.writeJsonToClient(servletResponse,new BaseResponse<String>(ResponseErrorCodeEnum.LLEGAL_REQUEST));
            return;
        }

        // 域名拦截
        String origin = httpServletRequest.getHeader("Origin");
        String referer = httpServletRequest.getHeader("Referer");
        List<String> domainList = new ArrayList<>();
        String domains = DataUtils.getConfig(Constants.DOMAIN_INTERCEPTION);
        if (!StringUtils.isEmpty(domains)) {
            domainList = Arrays.asList(domains.toLowerCase().split(","));
        }
        for (String domain : domainList) {
            if (
                    (!StringUtils.isEmpty(origin) && origin.toLowerCase().endsWith(domain))
                            || (!StringUtils.isEmpty(referer) && referer.toLowerCase().endsWith(domain))
            ){
                return;
            }
        }
        filterChain.doFilter(servletRequest,servletResponse);
    }

    @Override
    public void destroy() {

    }

}
