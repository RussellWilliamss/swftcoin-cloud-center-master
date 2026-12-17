package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.utils.EmailUtils;
import lombok.extern.slf4j.Slf4j;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
public class SendEmailUtils {

    public static void sendOnDutyALLLevel(String title, String content, ManagerUtils managerUtils) {
        String value = DataUtils.getConfig(Constants.EMAIL_USERS_ON_DUTY_SECOND_LEVEL);
        List<String> sendList = new ArrayList<String>(Arrays.asList(value.split(",")));
        if (checkSendFrequency(title, content, sendList, managerUtils)){
            return;
        }

        try {
            EmailUtils.sendInnerEmail(title, content, sendList);
        } catch (Exception e) {
            log.error("send email has error ", e);
        }
    }

    private static boolean checkSendFrequency(String title, String content, List<String> sendList, ManagerUtils managerUtils) {
        try {
            // modify by 郑明亮 2018年12月3日17:16:13 添加频繁发送邮件限制，避免频繁报警
            RedisUtil redis = managerUtils.getRedisUtil();
            String md5Str = SignatureUtil.getMD5Str(content);
            String key = redis.get(RedisKeyContants.WARN_EMAIL_PRIFEX + md5Str);
            if(!ObjectUtil.isEmpty(key)){
                return true;
            }

            redis.set(RedisKeyContants.WARN_EMAIL_PRIFEX + md5Str,"1",30 * 60);


        } catch (Exception e) {

        }
        return false;
    }

    public static void sendInnerMag(String content, String title) {
        String method = "SendEmailUtils.send";
        String value1 = DataUtils.getConfig(Constants.EMAIL_CONTRACT_USERS);
        String value2 = DataUtils.getConfig(Constants.EMAIL_USERS_ON_DUTY_SECOND_LEVEL);
        List<String> sendList = new ArrayList<>(Arrays.asList(value1.split(",")));
        List<String> sendList2 = new ArrayList<>(Arrays.asList(value2.split(",")));
        sendList.addAll(sendList2);
        Set<String> emailsList = new HashSet<>(sendList);
        sendList = new ArrayList<>();
        sendList.addAll(emailsList);

        log.info("method:{},emails:{},title:{},content:{}",method, JSONObject.toJSONString(sendList),title,content);
        try {
            if (checkSendFrequency(title, content, sendList, ServiceUtilMS.getManagerUtils())) return;

            EmailUtils.sendInnerEmail(title, content, sendList);
        } catch (Exception e) {
            log.error("send email has error ", e);
        }
    }
}
