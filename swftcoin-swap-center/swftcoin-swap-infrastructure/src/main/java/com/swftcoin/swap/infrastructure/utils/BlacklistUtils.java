package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.blacklist.BlacklistPO;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.DBConstants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Pattern;

/**
 * 黑名单工具类
 */

@Slf4j
public class BlacklistUtils {

    public static boolean checkAddr(String address, ManagerUtils managerUtils) {
        try {
            BlacklistPO po = new BlacklistPO();
            po.setType("address");
            po.setContent(address);
            po.setIsIntercept(Constants.FLAG_Y);
            List<BlacklistPO> list = managerUtils.getBlacklistMapper().selectByParams(po);
            boolean black = list.stream().anyMatch(en -> !en.getAddType().toLowerCase().contains("risk"));
            if(black){
                return true;
            }

            //兼容漫雾
            po.setContent(SecureUtil.md5(address.toLowerCase(Locale.ROOT) + "SlowMist"));
            List<BlacklistPO> blacklistPOS = managerUtils.getBlacklistMapper().selectByParams(po);
            if (!blacklistPOS.isEmpty()) {
                insertSlowMistAddress(blacklistPOS.get(0), address, managerUtils);
            }
            return  blacklistPOS.stream().anyMatch(en -> !en.getAddType().toLowerCase().contains("risk"));

        } catch (Exception e) {
            return false;
        }
    }

    public static boolean checkAddrRisk(String address, ManagerUtils managerUtils) {
        try {
            BlacklistPO po = new BlacklistPO();
            po.setType("address");
            po.setContent(address);
            po.setIsIntercept(Constants.FLAG_Y);
            List<BlacklistPO> list = managerUtils.getBlacklistMapper().selectByParams(po);
            boolean black = list.stream().anyMatch(en -> en.getAddType().toLowerCase().equalsIgnoreCase("RISK-Binance"));
            if(black){
                return true;
            }

            //兼容漫雾
            po.setContent(SecureUtil.md5(address.toLowerCase(Locale.ROOT) + "SlowMist"));
            List<BlacklistPO> blacklistPOS = managerUtils.getBlacklistMapper().selectByParams(po);
            if (!blacklistPOS.isEmpty()) {
                insertSlowMistAddress(blacklistPOS.get(0), address, managerUtils);
            }
            return  blacklistPOS.stream().anyMatch(en -> en.getAddType().equalsIgnoreCase("RISK-Binance"));

        } catch (Exception e) {
            return false;
        }
    }

    // 校验ip
    public static boolean checkIp(String ip, ManagerUtils managerUtils) {
        try {
            BlacklistPO po = new BlacklistPO();
            po.setType("ip");
            po.setContent(ip);
            po.setIsIntercept(Constants.FLAG_Y);
            List<BlacklistPO> list = managerUtils.getBlacklistMapper().selectByParams(po);
            return list.stream().anyMatch(en -> !en.getAddType().toLowerCase().contains("risk"));
        } catch (Exception e) {
            return false;
        }
    }

    // 校验设备号
    public static boolean checkEquip(String equipment, ManagerUtils managerUtils) {
        try {
            BlacklistPO po = new BlacklistPO();
            po.setType("equipmentNo");
            po.setContent(equipment);
            po.setIsIntercept(Constants.FLAG_Y);
            List<BlacklistPO> list = managerUtils.getBlacklistMapper().selectByParams(po);
            return list.stream().anyMatch(en -> !en.getAddType().toLowerCase().contains("risk"));
        } catch (Exception e) {
            return false;
        }
    }

    public static String spiderQueryAddress(String userAddress, String mainNetwork, String size, String times, String timeOut){
        String result = "";
        try {
            JSONObject reqParam = new JSONObject();
            reqParam.put("fromAddress", userAddress);
            reqParam.put("chainShortName", mainNetwork);
            reqParam.put("size", Integer.parseInt(size));
            reqParam.put("times", Integer.parseInt(times));
            log.info("checkSpiderAddress begin. fromAddress is {}", userAddress);
            String respMessage =
                    HttpUtils.sendHttpPostStr("http://172.24.25.241:10001/gt/spider/blockchain/queryAddress",
                            reqParam.toString(),
                            Constants.HTTP_TYPE_JSON,
                            Integer.parseInt(NumberValidationUtils.multiply(timeOut, "1000", Constants.NUMBER_0)));
            log.info("checkSpiderAddress end. fromAddress is {}, respMessage is {}", userAddress, respMessage);
            JSONObject respObj = JSONObject.parseObject(respMessage);
            if (Constants.RESP_CODE800.equals(respObj.getString(Constants.RESCODE))) {
                boolean flag = respObj.getJSONObject("data").getBoolean("intercept");
                if (flag){
                    result = respObj.getJSONObject("data").toJSONString();
                }
            }
        } catch (Exception e) {
            log.error("BlacklistUtils.checkSpiderAddress has error, address is {}, Exception: {}", userAddress, e);
        }
        return result;
    }

    public static void insertSlowMistAddress(BlacklistPO blacklistPO, String address, ManagerUtils managerUtils) {
        BlacklistPO po = new BlacklistPO();
        po.setContent(address);
        List<BlacklistPO> blacklistPOS = managerUtils.getBlacklistMapper().selectByParams(po);
        if (!blacklistPOS.isEmpty()) {
            return;
        }
        BlacklistPO record = new BlacklistPO();
        record.setContent(address);
        record.setType("address");
        record.setAddTime(new Date());
        record.setTag(blacklistPO.getTag());
        record.setDetail(blacklistPO.getDetail() + "关联内容:" + blacklistPO.getContent());
        record.setAddType("BLACK-SlowMist");
        record.setIsIntercept("Y");
        record.setCreateTime(new Date());
        record.setUpdateTime(new Date());
        managerUtils.getBlacklistMapper().insertSelective(record);
    }


    public static boolean match(String pattern, String input) {
        String regex = pattern.replace("*", ".*");
        return Pattern.matches(regex, input);
    }
}
