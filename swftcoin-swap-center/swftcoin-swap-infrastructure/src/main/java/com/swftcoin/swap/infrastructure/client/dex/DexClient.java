package com.swftcoin.swap.infrastructure.client.dex;

import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.HexUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.infrastructure.client.dex.req.DexQuoteReq;
import com.swftcoin.swap.infrastructure.client.dex.req.EstimateGasTransferReq;
import com.swftcoin.swap.infrastructure.client.dex.req.GenerateTxReq;
import com.swftcoin.swap.infrastructure.client.dex.req.VerifyTransActionReq;
import com.swftcoin.swap.infrastructure.client.dex.resp.DexQuoteResp;
import com.swftcoin.swap.infrastructure.client.dex.resp.EstimateGasTransferResp;
import com.swftcoin.swap.infrastructure.utils.HttpUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
@Slf4j
public class DexClient {

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;


//    private static final String DexUrl = "http://8.214.111.67:8001";

    public EstimateGasTransferResp estimateGasTransfer(EstimateGasTransferReq req){

        try {
            String url = swapApplicationUtils.getDexCommonUrl() + "/common/estimateGasByData";
//            String url = DexUrl + "/common/estimateGasByData";

            JSONObject reqParam = new JSONObject();
            reqParam.put("chain", req.getChain());
            reqParam.put("from", req.getFrom());
            reqParam.put("to", req.getContract());

            String callData = buildCallData(req.getValue(), req.getDecimail(), req.getTo()).toLowerCase();
            reqParam.put("data", callData);
            String reqParamStr = JSON.toJSONString(reqParam);
            log.info("DexClient.estimateGasTransfer reqUrl: {}, param: {}", url, reqParamStr);
            String result = HttpUtil.post(url, reqParamStr, 2000);
            JSONObject resultObj = JSON.parseObject(result);
            if (resultObj.getInteger("resCode") != 100) {
                return null;
            }

            JSONObject jsonObject = resultObj.getJSONObject("data").getJSONObject("txData");
            return EstimateGasTransferResp.builder()
                    .gasLimit(jsonObject.getString("gasLimit"))
                    .gas(jsonObject.getString("gas"))
                    .gasPrice(jsonObject.getString("gasPrice"))
                    .build();
        } catch (Exception e) {
            log.error("DexClient.estimateGasTransfer has error ", e);
            return null;
        }
    }

    public String buildCallData(String value, Integer decimail, String to){
        // 构造data
        String valueDecimal = NumberValidationUtils.multiply(value, NumberValidationUtils.pow("10", decimail), 0);
        String data = "0xa9059cbb" + NumberValidationUtils.stringToPaddedHexString(to.substring(2), 64)
                + NumberValidationUtils.stringToPaddedHexString(new BigInteger(valueDecimal).toString(16), 64);
        return data;
    }


    public boolean verifyTransAction(VerifyTransActionReq req) {

        try {
            String url = swapApplicationUtils.getDexCommonUrl() + "/common/verifyTransAction";

            String reqParamStr = JSON.toJSONString(req);
            log.info("DexClient.verifyTransAction reqUrl: {}, param: {}", url, reqParamStr);
            String result = HttpUtils.sendHttpPostStr(url, reqParamStr, Constants.HTTP_TYPE_JSON);
            JSONObject resultObj = JSON.parseObject(result);
            if (resultObj.getInteger("resCode") != 100) {
                return false;
            }

            return resultObj.getBoolean("data");

        } catch (Exception e) {
            log.error("DexClient.verifyTransAction has error ", e);
            return false;
        }
    }


    public String generateTx(GenerateTxReq req){

        try {
            String url = swapApplicationUtils.getDexCommonUrl() + "/common/generateTx";

            JSONObject reqParam = new JSONObject();
            reqParam.put("chain", req.getChain());
            reqParam.put("fromAddress", req.getFromAddress());
            reqParam.put("tokenAddress", req.getTokenAddress());
            reqParam.put("gasPrice", req.getGasPrice());
            reqParam.put("gasLimit", req.getGasLimit());
            reqParam.put("tokenAmount", req.getTokenAmount());
            reqParam.put("toAddress", req.getToAddress());
            reqParam.put("decimal", req.getDecimal());

            String reqParamStr = JSON.toJSONString(reqParam);
            log.info("DexClient.generateTx reqUrl: {}, param: {}", url, reqParamStr);
            String result = HttpUtils.sendHttpPostStr(url, reqParamStr, Constants.HTTP_TYPE_JSON);
            JSONObject resultObj = JSON.parseObject(result);
            if (resultObj.getInteger("resCode") != 100) {
                return null;
            }

            JSONObject jsonObject = resultObj.getJSONObject("data");
            return jsonObject.toJSONString();
        } catch (Exception e) {
            log.error("DexClient.generateTx has error ", e);
            return null;
        }
    }

    public String getTransactionHash(String rawTransaction) {
        try {
            String url = swapApplicationUtils.getDexCommonUrl() + "/common/getTransactionHash";

            JSONObject reqParam = new JSONObject();
            reqParam.put("rawTransaction", rawTransaction);

            String reqParamStr = JSON.toJSONString(reqParam);
            log.info("DexClient.getTransactionHash reqUrl: {}, param: {}", url, reqParamStr);
            String result = HttpUtils.sendHttpPostStr(url, reqParamStr, Constants.HTTP_TYPE_JSON);
            JSONObject resultObj = JSON.parseObject(result);
            if (resultObj.getInteger("resCode") != 100) {
                return null;
            }

            return resultObj.getString("data");
        } catch (Exception e) {
            log.error("DexClient.getTransactionHash has error ", e);
            return null;
        }
    }

    public String extendExpiration(String transaction) {
        try {
            String url = swapApplicationUtils.getDexCommonUrl() + "/common/extendExpiration";

            JSONObject reqParam = new JSONObject();
            reqParam.put("transaction", transaction);

            String reqParamStr = JSON.toJSONString(reqParam);
            log.info("DexClient.extendExpiration reqUrl: {}, param: {}", url, reqParamStr);
            String result = HttpUtils.sendHttpPostStr(url, reqParamStr, Constants.HTTP_TYPE_JSON);
            JSONObject resultObj = JSON.parseObject(result);
            if (resultObj.getInteger("resCode") != 100) {
                return null;
            }
            return resultObj.getString("data");
        } catch (Exception e) {
            log.error("DexClient.extendExpiration has error ", e);
            return null;
        }
    }

    public DexQuoteResp quote(DexQuoteReq req) {
        try {
            String dexUrl = swapApplicationUtils.getDexCommonUrl() + "/api/multiQuote";
//            String dexUrl = "http://8.219.40.82:8001/api/multiQuote";
            Map<String, Object> map = new HashMap<>();
            map.put("channel", req.getChannel());
            map.put("dexName", req.getDexName());
            map.put("fromTokenAddress", req.getFromTokenAddress());
            map.put("fromTokenChain", req.getFromTokenChain());
            map.put("fromTokenAmount", req.getFromTokenAmount());
            map.put("toTokenAddress", req.getToTokenAddress());
            map.put("toTokenChain", req.getToTokenChain());

            log.info("DexClient.quote request url is {}, params is {}", dexUrl, map);
            String result = HttpUtil.get(dexUrl, map, 3000);
            log.info("DexClient.quote request url is {}, response is ok", dexUrl);

            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> x.getJSONArray("txData"))
                    .filter(x -> !CollectionUtils.isEmpty(x))
                    .map(x -> x.getJSONObject(0))
                    .map(x -> {
                        DexQuoteResp resp = new DexQuoteResp();
                        resp.setFromTokenAmount(x.getString("fromTokenAmount"));
                        resp.setFromTokenDecimal(x.getInteger("fromTokenDecimal"));
                        resp.setToTokenAmount(x.getString("toTokenAmount"));
                        resp.setToTokenDecimal(x.getInteger("toTokenDecimal"));
                        resp.setDex(x.getString("dex"));
                        resp.setFee(x.getString("fee"));
                        resp.setFeeToken(x.getString("feeToken"));
                        resp.setContractAddress(x.getString("contractAddress"));

                        //计算不带精度存币数量
                        String fromTokenDecimal = NumberValidationUtils.pow(10, x.getInteger("fromTokenDecimal"));
                        String fromAmount = NumberValidationUtils.divide(x.getString("fromTokenAmount"), fromTokenDecimal, Constants.NUMBER_6);
                        resp.setFromAmount(fromAmount);
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("DexClient.quote hash error ", exception);
            return null;
        }
    }
}
