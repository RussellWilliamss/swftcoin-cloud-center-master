package com.swftcoin.swap.infrastructure.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;

import com.alibaba.fastjson.JSON;
import com.swftcoin.db.dao.configParam.ConfigParamPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.utils.ExceptionUtils;
import com.swftcoin.swap.common.base.BaseResponse;

import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

@Slf4j
public class DataUtils {


    public static String getConfig(String configCode, ManagerUtils managerUtils) {
        String config = "";
        RedisUtil redisUtil = managerUtils.getRedisUtil();
        config = redisUtil.get(configCode);
        if (StringUtils.isEmpty(config)) {
            try {
                ConfigParamPO configEntity = managerUtils.getConfigParamMapper().selectByConfigCode(configCode);
                if (configEntity == null) {
                    return "";
                }
                if (Constants.FLAG_Y.equals(configEntity.getIsAvailable())) {
                    config = configEntity.getConfigValue();
                    redisUtil.set(configCode,config,60*60);
                }else{
                    log.error("config_param表中【{}】配置未启用", configCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return config;
    }

    public static String getConfig(String configCode) {
       return getConfig(configCode, ServiceUtilMS.getManagerUtils());
    }


    public static String getConfig(String configCode, boolean sendErrEmail) {
        String config = "";
        RedisUtil redisClientTemplate = ServiceUtilMS.getManagerUtils().getRedisUtil();
        config = redisClientTemplate.get(configCode);
        if (StringUtils.isEmpty(config)) {
            try {
                ConfigParamPO configEntity = ServiceUtilMS.getManagerUtils().getConfigParamMapper().selectByConfigCode(configCode);
                if (configEntity == null) {
                    if (sendErrEmail){
                        String title = "数据库没有配置相应字段";
                        String content = "config_param表中未配置："+configCode;
                        try {
                            SendEmailUtils.sendInnerMag(title, content);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    return "";
                }
                if (Constants.FLAG_Y.equals(configEntity.getIsAvailable())) {
                    config = configEntity.getConfigValue();
                    redisClientTemplate.set(configCode,config,60*60);
                }else{
                    log.warn("config_param表中【{}】配置未启用",configCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return config;
    }
    /**
     * 当source 和targets中的任意一个相等，则返回true，否则返回false
     * @param source
     * @param targets
     * @return
     */
    public static boolean orEquals(Object source,Object... targets){
        if (source == null) {
            return false;
        }
        if (targets == null){
            return false;
        }

        for (Object target : targets) {
            if (source.equals(target)){
                return true;
            }
        }
        return false;
    }

    public static String getRemoteIp(HttpServletRequest request) {
        String ip = request.getRemoteAddr();
        try {
            List<String> userIpList = getRemoteIpUser(request);
            if (userIpList.size() > 0) {
                ip = userIpList.get(userIpList.size() - 1);
            }
        } catch (Exception e) {
            log.error("getRemoteIp: {}, Exception: {}", ip, ExceptionUtils.getExceptionMsg(e));
        }

        return ip;

//        //优先内部 ip
//        String innerIp = request.getHeader("x-inner-ip");
//        if(!ObjectUtil.isEmpty(innerIp)){
//            return innerIp;
//        }
//
//        String ip = request.getHeader("X-FORWARDED-FOR");
//        if(ObjectUtil.isEmpty(ip)){
//            ip = request.getRemoteHost();
//        }
//        // ip可能存在的情况
//        // (1)使用阿里云ddos: 用户xff + 用户real_ip + aliyun_ip + 127.0.0.1
//        // (2)使用cf: 用户xff + 用户real_ip + cloudflare_ip + 127.0.0.1
//        // (3)使用cf: 用户xff + 用户real_ip + cloudflare_ip + 服务器内网 + 127.0.0.1
//        ip = ip.trim().replaceAll(" ", "").replaceAll(",127.0.0.1", "").replaceAll("127.0.0.1", "");
//        if (ip.contains(",")) {
//
//            String[] ipArr = ip.split(",");
//            // 剔除内网的ip
//            List<String> newIpList = new ArrayList<>();
//            for (String checkIp: ipArr) {
//                if (isPublicIP(checkIp)) {
//                    newIpList.add(checkIp);
//                }
//            }
//            if (newIpList.size() == 0) {
//                ip = ipArr[0];
//            } else {
//                ip = newIpList.get(0);
//            }
//        }
//        return ip;

    }

    /**
     * 返回用户相关的ip,如果有代理ip，则也返回代理ip
     * @param request
     * @return
     */
    public static List<String> getRemoteIpUser(HttpServletRequest request) throws UnknownHostException {
        List<String> ipList = getRemoteIpAll(request);
        if (ipList.size() > 1) {
            // 剔除内网及已知代理的ip
            List<String> newIpList = new ArrayList<>();
            for (String checkIp: ipList) {
                if (IpUtils.isPublicIp(checkIp) && !IpUtils.isCfIP(checkIp) && !IpUtils.isAliYunIP(checkIp)) {
                    newIpList.add(checkIp);
                }
            }
            return newIpList;
        }
        return ipList;
    }

    /**
     * 返回可能的ip，多个ip用,隔开
     * @param request
     * @return
     */
    public static List<String> getRemoteIpAll(HttpServletRequest request) {
        //优先内部 ip
        String ip = "";
//        String innerIp = request.getHeader("X-Real-IP");
//        if (!ObjectUtil.isEmpty(innerIp)) {
//            ip += innerIp + ",";
//        }
        String xffIp = request.getHeader("X-FORWARDED-FOR");
        if(ObjectUtil.isEmpty(xffIp)){
            xffIp = request.getRemoteAddr();
        }
        ip += xffIp;
        // ip可能存在的情况
        // (1)使用阿里云ddos: 用户xff + 用户real_ip + aliyun_ip + 127.0.0.1
        // (2)使用cf: 用户xff + 用户real_ip + cloudflare_ip + 127.0.0.1
        // (3)使用cf: 用户xff + 用户real_ip + cloudflare_ip + 服务器内网 + 127.0.0.1
        ip = ip.trim().replaceAll(" ", "");
        List<String> ipList = CollUtil.newArrayList(ip.split(","))
                .stream()
                .filter(item -> IpUtils.isValidIPv4(item) || IpUtils.isValidIPv6(item))
                .distinct()
                .collect(Collectors.toList());
        if (ipList.isEmpty()) {
            ipList.add(request.getRemoteAddr());
        }
        return ipList;
    }

    // 判断是否为公网ip
    public static boolean isPublicIP(String ip) {
        return !(ip.startsWith("10.") || ip.startsWith("192.168.")
                || ip.startsWith("172.16.") || ip.startsWith("172.17.") || ip.startsWith("172.18.") || ip.startsWith("172.19.")
                || ip.startsWith("172.20.") || ip.startsWith("172.21.") || ip.startsWith("172.22.") || ip.startsWith("172.23.")
                || ip.startsWith("172.24.") || ip.startsWith("172.25.") || ip.startsWith("172.26.") || ip.startsWith("172.27.")
                || ip.startsWith("172.28.") || ip.startsWith("172.29.") || ip.startsWith("172.30.") || ip.startsWith("172.31."));
    }

    public static void writeJsonToClient(ServletResponse response, BaseResponse tidings) throws IOException {
        response.setContentType("application/json;charset=utf-8");
        PrintWriter writer = response.getWriter();
        writer.println(JSON.toJSONString(tidings));
        writer.flush();
    }
}
