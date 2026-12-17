package com.swftcoin.swap.application.aspect;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.interfaceMonitoring.InterfaceMonitoringMapper;
import com.swftcoin.db.dao.interfaceMonitoring.InterfaceMonitoringPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.SwftSwapReq;
import com.swftcoin.swap.common.base.BaseResponse;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Aspect
@Component
public class InterfaceMonitorContract {

    private static final Logger log = LoggerFactory.getLogger(InterfaceMonitorContract.class);


    @Autowired
    private InterfaceMonitoringMapper interfaceMonitoringMapper;

    @Around("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(interfaceMonitor)")
    public Object interfaceMonitor(final ProceedingJoinPoint joinPoint, InterfaceMonitor interfaceMonitor) throws Throwable {

        Object response ;
        try {
            response = buildResponse(joinPoint);
        }catch (Throwable e) {
            if(e instanceof BusinessException){
                throw e;
            }
            throw e;
        }

        HttpServletRequest request = getRequest();
        Object params  = buildParams(joinPoint);
        String ip = DataUtils.getRemoteIp(request);
        String method = request.getRequestURI();
        String sourceFlag = getSourceFlag(params);

        try {
            if(!ObjectUtils.isEmpty(response) && response instanceof BaseResponse){

                if(interfaceMonitor.recordCorrect()
                        && ((BaseResponse<?>) response).getResCode().equals(ResponseErrorCodeEnum.SUCCESS.getCode())){
                    return response;
                }

                InterfaceMonitoringPO entity = new InterfaceMonitoringPO();
                entity.setCreateTime(new Date());
                entity.setIp(ip);
                entity.setMethod(method);
                entity.setSourceFlag(sourceFlag);
                entity.setStatus("0");
                entity.setResponse(response == null ? null : String.valueOf(response));
                entity.setParams(params == null ? null : String.valueOf(params));
                entity.setInterfaceType(Constants.INTERFACE_TYPE_ERROR);
                interfaceMonitoringMapper.insertSelective(entity);
            }
        } catch (Exception e) {
            if(e instanceof BusinessException){
                return response;
            }
            log.error("InterfaceMonitorContract Exception:", e);
        }

        return response;
    }



    private static String getSourceFlag(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("sourceFlag");
        }
        return null;
    }

    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) RequestContextHolder
                .getRequestAttributes()).getRequest();
    }

    private Object buildResponse(ProceedingJoinPoint joinPoint) throws Throwable {
        return joinPoint.proceed();
    }

    private String buildParams(ProceedingJoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        JSONArray list = new JSONArray();
        if(args != null && args.length > 0 ){
            for (Object arg : args) {
                if (arg instanceof SwftSwapReq) {
                    list.add(arg);
                }
            }
        }
        return list.toString();
    }

}
