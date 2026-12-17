package com.swftcoin.infrastructure.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;

import java.util.Date;

public class ShiSuSMSUtils {


    private static final String url = "http://shisuapi.com:18002/send.do";
    private static final Integer uid = 29742;
    private static final String pass = "F5C8B5F2";


    public static String sendSms(String phone, String code, Boolean isEnglish){
        try {
            String msg = "";
//            if (isEnglish){
//                msg = "【SWFT】Your verification code is " + code + ", the verification code is valid within 5 minutes. Please do not disclose it to others.";
//            } else {
//                msg = "【SWFT】您的验证码为" + code + ", 该验证码 5 分钟内有效,请勿泄露于他人" ;
//            }
            msg = "【布谷鸟】您的验证码为" + code + ", 该验证码 5 分钟内有效,请勿泄露于他人" ;
            String tm = DateUtil.format(new Date(), "yyyyMMddHHmmss");
            JSONObject paramMap = new JSONObject();
            paramMap.put("uid", uid);
            paramMap.put("pw",  SecureUtil.md5(pass + tm));
            paramMap.put("mb", phone);
            paramMap.put("ms", msg);
            paramMap.put("tm", tm);

            String result = HttpRequest.get(url)
                    .header(Header.CONTENT_TYPE, "application/x-www-form-urlencoded")//头信息，多个头信息多次调用此方法即可
                    .form(paramMap)//表单内容
                    .timeout(20000)//超时，毫秒
                    .execute().body();

           return result;
        } catch (Exception e) {
            return null;
        }
    }

    public static String sendSmsRecoverPWD(String phone, String path, Boolean isEnglish){
        try {
            String msg = "";
            if (isEnglish){
                msg = "【布谷鸟】Your account " + phone + " is trying to reset the password, please confirm whether it is you. " +
                        "If it's you, please use the link below to reset your password. " + path + " This text message is valid within 5 minutes. Please do not disclose it to others";
            }else {
                msg = "【布谷鸟】您的账号" + phone + "尝试重置密码，请确认是否是本人操作。如果是您本人操作，请使用下面的链接重置密码。" + path + "  ,该短信 5 分钟内有效,请勿泄露于他人";
            }
            String tm = DateUtil.format(new Date(), "yyyyMMddHHmmss");
            JSONObject paramMap = new JSONObject();
            paramMap.put("uid", uid);
            paramMap.put("pw",  SecureUtil.md5(pass + tm));
            paramMap.put("mb", phone);
            paramMap.put("ms", msg);
            paramMap.put("tm", tm);

            String result = HttpRequest.get(url)
                    .header(Header.CONTENT_TYPE, "application/x-www-form-urlencoded")//头信息，多个头信息多次调用此方法即可
                    .form(paramMap)//表单内容
                    .timeout(20000)//超时，毫秒
                    .execute().body();

            return result;
        } catch (Exception e) {
            return null;
        }
    }

    public static String sendSmsBindEmail(String phone, String code, Boolean isEnglish){
        try {
            String msg = "";
            if (isEnglish){
                msg = "【布谷鸟】Your account " + phone + " is trying to bind the mailbox, please confirm your identity.If it is you, please use the verification code below to bind your email. " + code + " The verification code will expire after 30 minutes. Never share the verification code with others.";
            } else {
                msg = "【布谷鸟】您的账号 " + phone + " 正在尝试绑定邮箱，请确认是否是本人操作 如果是您本人操作，请使用下面的验证码绑定邮箱。 " + code + " 验证码将在30分钟后失效。切勿向他人透漏验证码。";
                ;
            }
            String tm = DateUtil.format(new Date(), "yyyyMMddHHmmss");
            JSONObject paramMap = new JSONObject();
            paramMap.put("uid", uid);
            paramMap.put("pw",  SecureUtil.md5(pass + tm));
            paramMap.put("mb", phone);
            paramMap.put("ms", msg);
            paramMap.put("tm", tm);

            String result = HttpRequest.get(url)
                    .header(Header.CONTENT_TYPE, "application/x-www-form-urlencoded")//头信息，多个头信息多次调用此方法即可
                    .form(paramMap)//表单内容
                    .timeout(20000)//超时，毫秒
                    .execute().body();

            return result;
        } catch (Exception e) {
            return null;
        }
    }


    public static void main(String[] args) {
        System.out.println(sendSms("18201353431", "12345", false));
    }
}
