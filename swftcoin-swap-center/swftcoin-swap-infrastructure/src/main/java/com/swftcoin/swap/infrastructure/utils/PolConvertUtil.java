package com.swftcoin.swap.infrastructure.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

@Slf4j
public class PolConvertUtil {

    public static String convertCoinCode(String coinCode) {
        String result = "";
        try {
            ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();
            String config = managerUtils.getRedisUtil().get(Constants.POL_CONVERT_CONFIG);
            if (StringUtils.isEmpty(config)) {
                return "";
            }
            JSONObject jsonObject = JSON.parseObject(config);
            result = jsonObject.getString(coinCode);
        } catch (Exception e) {
            log.error("PolConvertUtil is error: {}", e);
        }
        return result;
    }
}
