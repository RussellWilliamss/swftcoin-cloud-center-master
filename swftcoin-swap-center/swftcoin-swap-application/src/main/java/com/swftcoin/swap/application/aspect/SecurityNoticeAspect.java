package com.swftcoin.swap.application.aspect;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.errorMessage.ErrorMessagePo;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.api.request.SwftSwapReq;
import com.swftcoin.swap.infrastructure.utils.*;

import lombok.extern.slf4j.Slf4j;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Aspect
@Component
@Slf4j
@Order(2)
public class SecurityNoticeAspect {


    @Before("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(securityNotice))")
    public void securityNotice(final JoinPoint joinPoint, SecurityNotice securityNotice) {
        HttpServletRequest request = getRequest();
        String ip = DataUtils.getRemoteIp(request);

        String params  = buildParams(joinPoint);

        try {
            // 请求的路径
            String url = request.getRequestURL().toString();
            String config = DataUtils.getConfig("SECURITY_NOTICE_INPOURING");
            List<String> list = Arrays.asList(config.split(","));

            if(!ObjectUtil.isEmpty(params) ){
                for (String str:list) {
                    if (params.toLowerCase().contains(str.toLowerCase())){
                        log.info("[IP:" + ip + " visit " + request.getRequestURI() + "]Request is " + params);
                        ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();
                        String contentIp = "";
                        String whiteListIp = managerUtils.getRedisUtil().get("WHITE_LIST_IP");

                        if (!StringUtils.isEmpty(whiteListIp) && whiteListIp.contains(ip)){
                            contentIp = contentIp + "WHITE_LIST_IP 白名单IP,";
                        }

                        if (!IpUtils.isPublicIp(ip)) { // false为内网
                            contentIp = contentIp + "内网IP,";
                        }

                        if (isThreeIp(ip)) { // false为内网
                            contentIp = contentIp + "三方IP,";
                        }

                        if (StringUtils.isEmpty(contentIp)) {
                            contentIp = contentIp + "用户IP";
                        }

                        //发邮件,注意内容要相同
//                        String content = String.format("【严重】有注入的安全问题，请值班人员立即通知后台人员查看处理\n 注入特殊字符"+str+",请求的接口为："+url+",攻击者ip为（多个ip会逗号分割，加黑请分别加黑）："+ip+"\n"+
//                                "修改方式：遇到受到攻击的邮件时,可以将攻击者ip加入全局拦截得key里 如下:\n" +
//                                "hset ATTACKER_IP_INTERCEPTION key value\n" +
//                                "例如 hset ATTACKER_IP_INTERCEPTION 141.8.43.253 1\n" +
//                                "只要value 不为空即可\n" +
//                                contentIp + "\n 如IP类型为 内网IP,白名单IP,三方IP请不要加黑, 请联系ip所属系统或三方进行说明，并通知对方拦截"
//                        );

                        String content = String.format("【严重】有参数注入攻击的安全问题，请值班人员立即查看处理！！！\n" +
                                "1. 攻击情况\n" +
                                "1.1. 注入的字符：" + str + "\n" +
                                "1.2. 请求的接口：" + url + "\n" +
                                "1.3. 攻击者IP（多个会逗号分割，分别加黑）：" + ip + "\n" +
                                "1.4. 攻击者IP类型：" + contentIp + "（由系统判断）\n" +
                                "1.5. 系统判断的IP类型说明：内网IP、三方IP、白名单IP、用户IP\n" +
                                "\n" +
                                "2. 判断方式\n" +
                                "2.1. 根据ip查询系统订单，是否有大量订单，如果有，并且订单渠道都一样，可能为三方IP；\n" +
                                "2.2. 使用ip查询网站查询所属地；（除了新加坡、日本，其他地区的ip不属于我们服务器ip）\n" +
                                "\n" +
                                "3. 处理方式\n" +
                                "3.1. 如果ip是内网IP、三方IP、白名单IP，请暂时不要加黑，加黑会导致三方系统异常；请联系ip所属系统或三方进行说明，并通知对方拦截；\n" +
                                "3.2. 如果是用户IP，请加黑拦截，避免进一步攻击；\n" +
                                "3.3. 加黑方式：使用管理系统在redis设置以下内容：\n" +
                                "hset ATTACKER_IP_INTERCEPTION key value\n" +
                                "例如 hset ATTACKER_IP_INTERCEPTION xxx 1\n" +
                                "\n" +
                                "4. 其他；\n" +
                                "4.1. 如果发现系统对IP类型判断错误，请联系后台；（比如认为判断是三方IP，但是系统判断是用户）\n" +
                                "4.2. 无法判断，不清楚的情况，联系后台；"
                        );
                        if (!params.contains("please select another")) {
                            String title = "【生产】系统受到恶意攻击，入参：" + params;
                            SendEmailUtils.sendOnDutyALLLevel(title, content,
                                    managerUtils);

                            ErrorMessagePo po = new ErrorMessagePo();
                            po.setTitle(title);
                            po.setContent(content);
                            managerUtils.getErrorMessageMapper().insertSelective(po);

                        }
                    }
                }

            }
        } catch (Exception e) {
            log.error("[IP:" + ip + " visit " + request.getRequestURI() + "] SecurityNotice parser params error, skip printing", e);
        }
    }



    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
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


    public boolean isThreeIp(String userIp) {
        String config = DataUtils.getConfig(Constants.THIRD_SERVER_WHITE_IP);
        JSONObject object = JSONObject.parseObject(config);
        for (String key : object.keySet()) {
            List<String> threeIp = new ArrayList<>(Arrays.asList(object.getString(key).split(",")));
            if (threeIp.contains(userIp)) {
                return true;
            }
        }
        return false;
    }

}
