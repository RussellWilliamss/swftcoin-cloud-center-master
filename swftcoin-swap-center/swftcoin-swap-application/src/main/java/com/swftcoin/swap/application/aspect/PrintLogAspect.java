package com.swftcoin.swap.application.aspect;

import cn.hutool.core.exceptions.ExceptionUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.interfaceMonitoring.InterfaceMonitoringMapper;
import com.swftcoin.db.dao.interfaceMonitoring.InterfaceMonitoringPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.exception.SystemInnerException;
import com.swftcoin.swap.api.request.SwftSwapReq;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.common.utils.CollectionUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Aspect
@Component
@Slf4j
@Order(1)
public class PrintLogAspect {

    @Autowired
    private InterfaceMonitoringMapper interfaceMonitoringMapper;


    @Around("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(printLog))")
    public Object printLog(final ProceedingJoinPoint joinPoint, PrintLog printLog) throws Throwable {

        HttpServletRequest request = getRequest();
//        String ip = getRemoteIp(request);
        String ip = org.apache.dubbo.common.utils.StringUtils.join(DataUtils.getRemoteIpUser(request), ",");
        String printIp = ip.contains(",") ? "(Proxy)" + ip : ip;
        String remoteIp = DataUtils.getRemoteIp(request);
        String sourceFlag = null;
        Object response = null;

        //打印入参
        String params = null;
        try {
            params  = buildParams(joinPoint);
            sourceFlag = getSourceFlag(params);
            if(printLog.inputParam()){
                if(printLog.isDebugPrint()){
                    log.debug("[IP:{}, remoteIp:{}, visit: {}] Request is: {}", printIp, remoteIp, request.getRequestURI(), params);
                }else {
                    log.info("[IP:{}, remoteIp:{}, visit: {}] Request is: {}", printIp, remoteIp, request.getRequestURI(), params);
                }

            }
        } catch (Exception e) {
            log.error("[IP:{}, remoteIp:{}, visit: {}] PrintLog parser params error, skip printing. Exception: {}", printIp, remoteIp, request.getRequestURI(), e);
        }

        try {
            //打印 validation 的参数
            parserValidation(joinPoint);

            // 请求进入时间
            long start = System.currentTimeMillis();
            response = buildResponse(joinPoint);
            long time = System.currentTimeMillis() - start;
            detectionTimeOut(time, joinPoint, request, printLog);

            //打印出参
            if(printLog.outputParam()){
                if(printLog.isDebugPrint()){
                    log.debug("[IP:{}, remoteIp:{}, visit: {}] consuming is {}, Request is: {}", printIp, remoteIp, request.getRequestURI(), time, params);
                }else {
                    log.info("[IP:{}, remoteIp:{}, visit: {}] consuming is {}, Request is: {}", printIp, remoteIp, request.getRequestURI(), time, params);
                }
            }
        }catch (Throwable e) {
            try {
                if(printLog.saveRecord()){
                    InterfaceMonitoringPO entity = new InterfaceMonitoringPO();
                    entity.setCreateTime(new Date());
                    entity.setIp(ip);
                    entity.setMethod(request.getRequestURI());
                    entity.setSourceFlag(sourceFlag);
                    entity.setStatus("0");
                    entity.setResponse(e.getMessage());
                    entity.setParams(params);
                    entity.setInterfaceType(Constants.INTERFACE_TYPE_ERROR);
                    interfaceMonitoringMapper.insertSelective(entity);
                }
            } catch (Exception exception) {
                log.error("printLog.saveRecord has error ", exception);
            }
            //打印异常
            if(printLog.putError() &&! (e instanceof SystemInnerException)){
                log.error("[ip: {}, remoteIp:{}, visit {}, params {} ]has Exception:", printIp, remoteIp, request.getRequestURI(), params, e);
                if(printLog.isDebugPrint()){
                    log.debug("[ip: {}, remoteIp:{}, visit {}, params {} ]has Exception: {}", printIp, remoteIp, request.getRequestURI(), params, ExceptionUtil.getMessage(e));
                }
            }

            //打印异常出参
            if(printLog.outputParam() && e instanceof SystemInnerException){
                if(printLog.isDebugPrint()){
                    log.debug("[IP:{}, remoteIp:{}, visit: {}] Request is: {}, Response is: {}", printIp, remoteIp, request.getRequestURI(), params, e.getMessage());
                }else {
                    log.info("[IP:{}, remoteIp:{}, visit: {}] Request is: {}, Response is: {}", printIp, remoteIp, request.getRequestURI(), params, e.getMessage());
                }
            }
            throw e;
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

    private void parserValidation(ProceedingJoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        if(args != null && args.length > 0 ){
            for (Object arg : args) {
                if (arg instanceof BindingResult && !((BindingResult) arg).getAllErrors().isEmpty()) {
                    throw new BusinessException(ResponseErrorCodeEnum.getEnumByMsg(getErrorMsg((BindingResult)arg)));
                }
            }
        }
    }


    private Object buildResponse(ProceedingJoinPoint joinPoint) throws Throwable {
        return joinPoint.proceed();
    }

    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
    }

    private String buildParams(ProceedingJoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        JSONArray list = new JSONArray();
        if(args != null && args.length > 0 ){
            for (Object arg : args) {
                if (arg instanceof SwftSwapReq || arg instanceof JSONObject || arg instanceof JSONArray) {
                    list.add(arg);
                }
            }
        }
        return list.toString();
    }



    private String getErrorMsg(BindingResult bindingResult) {
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        if (!CollectionUtils.isEmpty(fieldErrors)) {
            //当有多条参数错误时，只返回第一条提示信息
            FieldError fieldError = fieldErrors.get(0);
            return fieldError.getDefaultMessage();
        }
        return null;
    }

    private void detectionTimeOut(long time, ProceedingJoinPoint joinPoint, HttpServletRequest request, PrintLog printLog) {
        String packagePath = "com.swftcoin.system.application.aspect.detectionTimeOut";
        long config = Long.parseLong(DataUtils.getConfig(Constants.API_MONITOR_TIME));
        if (time > config) {
            String requestURL = request.getRequestURI();
            if(printLog.isDebugPrint()){
                log.debug("[Api Monitor] timeOut API URL: {}, duration: {}ms", requestURL, time);
            }else {
                log.info("[Api Monitor] timeOut API URL: {}, duration: {}ms", requestURL, time);
            }
            try {
                String ip = org.apache.dubbo.common.utils.StringUtils.join(DataUtils.getRemoteIpUser(request), ",");
                String params = buildParams(joinPoint);
                String sourceFlag = getSourceFlag(params);

                InterfaceMonitoringPO entity = new InterfaceMonitoringPO();
                entity.setInterfaceType(Constants.INTERFACE_TYPE_TIME_OUT);
                entity.setConsumeTime(String.valueOf(time));
                entity.setCreateTime(new Date());
                entity.setIp(ip);
                entity.setMethod(requestURL);
                entity.setSourceFlag(sourceFlag);
                entity.setStatus("0");
                entity.setParams(params);
                interfaceMonitoringMapper.insertSelective(entity);
            } catch (Exception e) {
                log.error("[ApiAccessFilter] Interface exception package: {}, Exception: {}", packagePath, e.getMessage());
            }
        }
    }

}
