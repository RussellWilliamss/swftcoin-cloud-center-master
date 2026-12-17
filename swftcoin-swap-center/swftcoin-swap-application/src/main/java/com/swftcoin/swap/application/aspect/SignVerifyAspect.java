package com.swftcoin.swap.application.aspect;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.SwftSwapReq;
import com.swftcoin.swap.infrastructure.client.tronify.TronifyClient;
import com.swftcoin.swap.infrastructure.client.tronify.req.NulsVerifyMessageReq;
import com.swftcoin.swap.infrastructure.client.tronify.req.TronifyVerifyMessageReq;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyVerifyMessageResp;
import com.swftcoin.swap.infrastructure.utils.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.Date;

@Aspect
@Component
@Slf4j
@Order(1)
public class SignVerifyAspect {

    @Autowired
    private TronifyClient tronifyClient;

    @Before("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(signVerify))")
    public void signVerifyAspect(final JoinPoint joinPoint, SignVerify signVerify) {
        String params = buildParams(joinPoint);
        String address = getAddress(params);
        String signMessage = getSignMessage(params);
        String connectWalletType = getConnectWalletType(params);
        String uniqueKey = getUniqueKey(params);

        if (!StringUtils.isEmpty(uniqueKey)){
            String message = "" ;
            if (signVerify.verifyCode() == 0) {
                message = address;
            }else if (signVerify.verifyCode() == 1){
                String orderId = getOrderId(params);
                message = address + orderId;
            }else if (signVerify.verifyCode() == 2){
                String orderId = getOrderId(params);
                String timeStamp = getTimeStamp(params);
                if (DateUtil.getIntervalSeconds(new Date(), new Date(Long.parseLong(timeStamp))) > 120) {
                    throw new BusinessException(ResponseErrorCodeEnum.CODE256);
                }
                message = address + orderId + timeStamp;
            }
            NulsVerifyMessageReq req = new NulsVerifyMessageReq(message, signMessage, address, uniqueKey);
            TronifyVerifyMessageResp resp = tronifyClient.verifyNulsMessage(req);
            if (resp == null || !resp.getAddress().equals(address)) {
                throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
            }
        } else {
            String message = "";
            if (signVerify.verifyCode() == 0) {
                message = address;
            } else if (signVerify.verifyCode() == 1) {
                String orderId = getOrderId(params);
                message = address + orderId;
            } else if (signVerify.verifyCode() == 2) {
                String orderId = getOrderId(params);
                String timeStamp = getTimeStamp(params);
                if (DateUtil.getIntervalSeconds(new Date(), new Date(Long.parseLong(timeStamp))) > 120) {
                    throw new BusinessException(ResponseErrorCodeEnum.CODE256);
                }
                message = address + orderId + timeStamp;
            }
            TronifyVerifyMessageReq req = new TronifyVerifyMessageReq(message, signMessage, address, connectWalletType);
            TronifyVerifyMessageResp resp = tronifyClient.verifyMessage(req);
            if (resp == null || !resp.getAddress().equals(address)) {
                throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
            }
        }
    }

    private String buildParams(JoinPoint joinPoint) {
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

    private static String getAddress(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("address");
        }
        return null;
    }

    private static String getOrderId(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("orderId");
        }
        return null;
    }

    private static String getSignMessage(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("signMessage");
        }
        return null;
    }

    private static String getConnectWalletType(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("connectWalletType");
        }
        return null;
    }

    private static String getUniqueKey(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("uniqueKey");
        }
        return null;
    }

    private static String getTimeStamp(Object params) {
        if(ObjectUtils.isEmpty(params)){
            return null;
        }
        JSONArray jsonArray = JSON.parseArray(String.valueOf(params));
        for (Object o : jsonArray) {
            JSONObject jsonObject = (JSONObject)o;
            return jsonObject.getString("timeStamp");
        }
        return null;
    }
}
