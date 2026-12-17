package com.swftcoin.swap.infrastructure.client.aggr;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrQuoteReq;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrSwapReq;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrUpdateDataAndStatusReq;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrQuoteResp;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrSwapResp;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrUpdateDataAndStatusResp;
import com.swftcoin.swap.infrastructure.client.path.resp.PathQuoteResp;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.Optional;

@Component
@Slf4j
public class AggrClient {


    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    /**
     * aggr 渠道询价
     * @return
     */
    public AggrQuoteResp quote(AggrQuoteReq req) {
        try {
            String bridgers3Url = swapApplicationUtils.getBridgers3Url();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("equipmentNo", req.getEquipmentNo());
            jsonObject.put("sourceFlag", req.getSourceFlag());
            jsonObject.put("fromTokenAddress", req.getFromTokenAddress());
            jsonObject.put("fromTokenChain", req.getFromTokenChain());
            jsonObject.put("fromTokenAmount", req.getFromTokenAmount());
            jsonObject.put("toTokenAddress", req.getToTokenAddress());
            jsonObject.put("toTokenChain", req.getToTokenChain());

            log.info("AggrClient.quote request url is {}, params is {}", bridgers3Url + "/api/v2/quote", jsonObject.toJSONString());
            String result = HttpUtil.post(bridgers3Url + "/api/v2/quote", jsonObject.toJSONString(), 10000);
            log.info("AggrClient.quote request url is {}, response is ok", bridgers3Url + "/api/v2/quote");

            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> x.getJSONArray("txData"))
                    .filter(x -> !CollectionUtils.isEmpty(x))
                    .map(x -> x.getJSONObject(0))
                    .map(x -> {
                        AggrQuoteResp resp = new AggrQuoteResp();
                        resp.setFromTokenAmount(x.getString("fromTokenAmount"));
                        resp.setFromTokenDecimal(x.getInteger("fromTokenDecimal"));
                        resp.setToTokenAmount(x.getString("toTokenAmount"));
                        resp.setToTokenDecimal(x.getInteger("toTokenDecimal"));
                        resp.setDex(x.getString("dex"));
                        resp.setFee(x.getString("fee"));
                        resp.setFeeToken(x.getString("feeToken"));
                        resp.setContractAddress(x.getString("contractAddress"));
                        resp.setAmountOutMin(x.getString("amountOutMin"));
                        resp.setLogoUrl(x.getString("logoUrl"));
                        resp.setDexStatus(x.getString("dexStatus"));
                        resp.setDepositMin(x.getString("depositMin"));
                        resp.setDepositMax(x.getString("depositMax"));
                        resp.setChainFee(x.getString("chainFee"));
                        resp.setCrossDetails(x.getJSONObject("crossDetails"));

                        //计算不带精度接收数量
                        String toTokenDecimal = NumberValidationUtils.pow(10, x.getInteger("toTokenDecimal"));
                        String toAmount = NumberValidationUtils.divide(x.getString("amountOutMin"), toTokenDecimal, Constants.NUMBER_6);
                        resp.setToAmount(toAmount);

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
            log.error("AggrClient.quote hash error ", exception);
            return null;
        }
    }


    /**
     * aggr 渠道询价
     * @return
     */
    public AggrSwapResp swap(AggrSwapReq req) {
        try {
            String bridgers3Url = swapApplicationUtils.getBridgers3Url();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("equipmentNo", req.getEquipmentNo());
            jsonObject.put("sourceFlag", "omniswap");
            jsonObject.put("fromTokenAddress", req.getFromTokenAddress());
            jsonObject.put("fromTokenChain", req.getFromTokenChain());
            jsonObject.put("fromTokenAmount", req.getFromTokenAmount());
            jsonObject.put("toTokenAddress", req.getToTokenAddress());
            jsonObject.put("toTokenChain", req.getToTokenChain());
            jsonObject.put("fromAddress", req.getFromAddress());
            jsonObject.put("toAddress", req.getToAddress());
            jsonObject.put("amountOutMin", req.getAmountOutMin());
            jsonObject.put("slippage", req.getSlippage());
            jsonObject.put("dex", req.getDex());
            jsonObject.put("relateOrderId", req.getRelateOrderId());
            jsonObject.put("crossDetails", req.getCrossDetails());


            log.info("AggrClient.swap request url is {}, params is {}", bridgers3Url + "/api/v2/swap", jsonObject.toJSONString());
            String result = HttpUtil.post(bridgers3Url + "/api/v2/swap", jsonObject.toJSONString(), 10000);
            log.info("AggrClient.swap request url is {}, response is ok", bridgers3Url + "/api/v2/swap");

            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> x.getJSONObject("txData"))
                    .map(x -> {
                        AggrSwapResp resp = new AggrSwapResp();
                        resp.setData(x.getString("data"));
                        resp.setTo(x.getString("to"));
                        resp.setValue(x.getString("value"));
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("AggrClient.swap hash error ", exception);
            return null;
        }
    }


    /**
     * 上传 hash接口
     */
    public AggrUpdateDataAndStatusResp updateDataAndStatus(AggrUpdateDataAndStatusReq req) {
        try {
            String bridgers3Url = swapApplicationUtils.getBridgers3Url();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("equipmentNo", "swft2.0");
            jsonObject.put("sourceFlag", req.getSourceFlag());
            jsonObject.put("fromTokenAddress", req.getFromTokenAddress());
            jsonObject.put("fromTokenChain", req.getFromTokenChain());
            jsonObject.put("fromTokenAmount", req.getFromTokenAmount());
            jsonObject.put("toTokenAddress", req.getToTokenAddress());
            jsonObject.put("toTokenChain", req.getToTokenChain());
            jsonObject.put("fromAddress", req.getFromAddress());
            jsonObject.put("toAddress", req.getToAddress());
            jsonObject.put("amountOutMin", req.getAmountOutMin());
            jsonObject.put("slippage", req.getSlippage());
            jsonObject.put("dex", req.getDex());
            jsonObject.put("hash", req.getHash());

            log.info("AggrClient.updateDataAndStatus request url is {}, params is {}", bridgers3Url + "/api/exchangeRecord/updateDataAndStatus", jsonObject.toJSONString());
            String result = HttpUtil.post(bridgers3Url + "/api/exchangeRecord/updateDataAndStatus", jsonObject.toJSONString());

            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> {
                        AggrUpdateDataAndStatusResp resp = new AggrUpdateDataAndStatusResp();
                        resp.setOrderId(x.getString("orderId"));
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("AggrClient.updateDataAndStatus hash error ", exception);
            return null;
        }
    }
}
