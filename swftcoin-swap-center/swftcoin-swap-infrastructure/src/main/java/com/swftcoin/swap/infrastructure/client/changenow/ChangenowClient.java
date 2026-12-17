package com.swftcoin.swap.infrastructure.client.changenow;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.CurrencyItem;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.Estimated;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.MinAmount;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.TxItem;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

@Slf4j
public class ChangenowClient {

    private final static String API_URL = "https://changenow.io/api/v1/";

    /**
     * 可兑换币种列表
     * @param active 是否为活跃的货币
     * @param fixedRate 是否为仅返回固定汇率流程中可用的货币
     * @return
     */
    public List<CurrencyItem> currencies(Boolean active, Boolean fixedRate){
        List<CurrencyItem> itemList = Lists.newArrayList();
        String url = API_URL + "currencies";
        Map<String, Object> params = Maps.newHashMap();
        params.put("active", active);
        params.put("fixedRate", fixedRate);
        try {
            log.info("ChangenowClient.currencies request url is {}, params is {}", url, params);
            String resp = HttpUtil.get(url, params);
            log.info("ChangenowClient.currencies response is {} ", resp);
            if(ObjectUtil.isEmpty(resp)){
                return itemList;
            }
            JSONArray ja = JSONArray.parseArray(resp);
            for (int i = 0; i < ja.size(); i++) {
                if (ObjectUtil.isNotEmpty(ja.get(i))) {
                    itemList.add(ja.getObject(i, CurrencyItem.class));
                }
            }
        } catch (Exception e) {
            log.error("ChangenowClient.currencies has a error", e);
        }
        return itemList;
    }

    /**
     * 指定币种对最小交易金额
     * @param from 原币种
     * @param to 目标币种
     * @return
     */
    public static MinAmount minAmount(String from, String to, String apiKey){
        MinAmount minAmount = null;
        String url = API_URL + "min-amount/" + from + "_" + to;
        Map<String, Object> params = Maps.newHashMap();
        params.put("api_key", apiKey);
        try {
            if (StrUtil.isEmpty(from) || StrUtil.isEmpty(to)){
                return null;
            }
            log.info("ChangenowClient.minAmount request url is {}, params is {}", url, params);
            String resp = HttpUtil.get(url, params);
            log.info("ChangenowClient.minAmount response is {} ", resp);
            if(ObjectUtil.isEmpty(resp)){
                return null;
            }
            JSONObject jo = JSON.parseObject(resp);
            if (StrUtil.isNotEmpty(jo.getString("error"))) {
                log.error("ChangenowClient.minAmount response error is " + jo.getString("error"));
                return null;
            }
            minAmount = jo.toJavaObject(MinAmount.class);
        } catch (Exception e) {
            log.error("ChangenowClient.minAmount has a error", e);
        }
        return minAmount;
    }

    /**
     * 估计的兑换金额
     * @param from
     * @param to
     * @param amount
     * @return
     */
    public static Estimated estimated(String from, String to,String amount, String apiKey){
        Estimated estimated = null;
        String url = API_URL + "exchange-amount/"+ amount + "/" + from + "_" + to;
        Map<String, Object> params = Maps.newHashMap();
        params.put("api_key", apiKey);
        try {
            if (StrUtil.isEmpty(from) || StrUtil.isEmpty(to) || StrUtil.isEmpty(amount)){
                return null;
            }
            log.info("ChangenowClient.estimated request url is {}, params is {}", url, params);
            String resp = HttpUtil.get(url, params);
            log.info("ChangenowClient.estimated response is {} ", resp);
            if(ObjectUtil.isEmpty(resp)){
                return null;
            }
            JSONObject jo = JSON.parseObject(resp);
            if (StrUtil.isNotEmpty(jo.getString("error"))) {
                log.error("ChangenowClient.estimated response error is " + jo.getString("error"));
                return null;
            }
            estimated = jo.toJavaObject(Estimated.class);
        } catch (Exception e) {
            log.error("ChangenowClient.estimated has a error", e);
        }
        return estimated;
    }

    /**
     * 创建兑换交易
     * @param from
     * @param to
     * @param address
     * @param amount
     * @return
     */
    public static TxItem createTx(String from, String to, String address, String amount, String apiKey){
        TxItem txItem = null;
        String url = API_URL + "transactions/"+ apiKey;
        JSONObject params = new JSONObject();
        params.put("from", from);
        params.put("to", to);
        params.put("address", address);
        params.put("amount", amount);
        params.put("extraId", "");
        params.put("refundAddress", "");
        params.put("refundExtraId", "");
        params.put("userId", "");
        params.put("payload", "");
        params.put("contactEmail", "");
        try {
            if (StrUtil.isEmpty(from) || StrUtil.isEmpty(to) || StrUtil.isEmpty(address) || StrUtil.isEmpty(amount)){
                return null;
            }
            log.info("ChangenowClient.createTx request url is {}, params is {}", url, params);
            String resp = HttpUtil.post(url, params.toJSONString());
            log.info("ChangenowClient.createTx response is {} ", resp);
            if(ObjectUtil.isEmpty(resp)){
                return null;
            }
            JSONObject jo = JSON.parseObject(resp);
            txItem = jo.toJavaObject(TxItem.class);
        } catch (Exception e) {
            log.error("ChangenowClient.createTx has a error", e);
        }
        return txItem;
    }

    /**
     * 查询交易状态
     * @param id
     * @return
     */
    public TxItem txStatus(String id, String apiKey){
        TxItem txItem = null;
        String url = API_URL + "transactions/"+ id + "/" + apiKey;
        try {
            log.info("ChangenowClient.txStatus request url is {}", url);
            String resp = HttpUtil.get(url);
            log.info("ChangenowClient.txStatus response is {} ", resp);
            if(ObjectUtil.isEmpty(resp)){
                return null;
            }
            JSONObject jo = JSON.parseObject(resp);
            if (StrUtil.isNotEmpty(jo.getString("error"))) {
                log.error("ChangenowClient.txStatus response error is " + jo.getString("error"));
                return null;
            }
            txItem = jo.toJavaObject(TxItem.class);
        } catch (Exception e) {
            log.error("ChangenowClient.txStatus has a error", e);
        }
        return txItem;
    }
}
