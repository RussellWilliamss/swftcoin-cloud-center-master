package com.swftcoin.swap.infrastructure.client.tronify;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.infrastructure.client.tronify.req.NulsPledgeReq;
import com.swftcoin.swap.infrastructure.client.tronify.req.NulsVerifyMessageReq;
import com.swftcoin.swap.infrastructure.client.tronify.req.TronifyPledgeReq;
import com.swftcoin.swap.infrastructure.client.tronify.req.TronifyVerifyMessageReq;
import com.swftcoin.swap.infrastructure.client.tronify.resp.NulsTransactionResp;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyPledgeResp;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyTransactionResp;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyVerifyMessageResp;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
@Slf4j
public class TronifyClient {


    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    /**
     * tronify 验证
     * @return
     */
    public TronifyVerifyMessageResp verifyMessage(TronifyVerifyMessageReq req) {
        try {
            String tronifyUrl = swapApplicationUtils.getTronRentrl();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("message", req.getMessage());
            jsonObject.put("signature", req.getSignature());
            jsonObject.put("address", req.getAddress());
            jsonObject.put("connectWalletType", req.getConnectWalletType());

            log.info("TronifyClient.transfer request url is {}, params is {}", tronifyUrl + "/api/stake/verifyMessageV2", jsonObject.toJSONString());
            String result = HttpUtil.post(tronifyUrl + "/api/stake/verifyMessageV2", jsonObject.toJSONString());

            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> {
                        TronifyVerifyMessageResp resp = new TronifyVerifyMessageResp();
                        resp.setAddress(x.getString("address"));
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
           throw exception;
        } catch (Exception exception) {
            log.error("TronifyClient.verifyMessage error ", exception);
            return null;
        }
    }


    /**
     * nuls 验证
     * @return
     */
    public TronifyVerifyMessageResp verifyNulsMessage(NulsVerifyMessageReq req) {
        try {
            String nulsUrl = swapApplicationUtils.getNulsUrl();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("message", req.getMessage());
            jsonObject.put("signature", req.getSignedMsg());
            jsonObject.put("address", req.getAddress());
            jsonObject.put("uniqueKey", req.getUniqueKey());

            log.info("TronifyClient.transfer request url is {}, params is {}", nulsUrl + "/api/staking/check/signature", jsonObject.toJSONString());
            String result = HttpUtil.post(nulsUrl + "/api/staking/check/signature", jsonObject.toJSONString());

            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> {
                        TronifyVerifyMessageResp resp = new TronifyVerifyMessageResp();
                        resp.setAddress(x.getString("address"));
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("TronifyClient.verifyMessage error ", exception);
            return null;
        }
    }

    /**
     * tronify 本金质押
     * @return
     */
    public TronifyPledgeResp pledge(TronifyPledgeReq req) {
        try {
            String tronifyUrl = swapApplicationUtils.getTronRentrl();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("userAddress", req.getUserAddress());
            jsonObject.put("amount", req.getAmount());
            log.info("TronifyClient.pledge request url is {}, params is {}", tronifyUrl + "/api/stake/pledge", jsonObject.toJSONString());
            String result = HttpUtil.post(tronifyUrl + "/api/stake/pledge", jsonObject.toJSONString());
            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> {
                        TronifyPledgeResp resp = new TronifyPledgeResp();
                        resp.setTronRouterAddress(x.getString("tronRouterAddress"));
                        resp.setFunctionName(x.getString("functionName"));
                        resp.setOptions(x.getJSONObject("options"));
                        resp.setParameter(x.getJSONArray("parameter"));
                        resp.setFromAddress(x.getString("fromAddress"));
                        resp.setTo(x.getString("to"));
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("TronifyClient.pledge hash error ", exception);
            return null;
        }
    }

    public TronifyPledgeResp pledgeNuls(TronifyPledgeReq req) {
        try {
            String nulsUrl = swapApplicationUtils.getNulsUrl();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("userAddress", req.getUserAddress());
            jsonObject.put("amount", req.getAmount());
            // TODO 活期0 定期1
            jsonObject.put("productId", "0");
            log.info("TronifyClient.pledgeNuls request url is {}, params is {}", nulsUrl + "/api/staking/pledge", jsonObject.toJSONString());
            String result = HttpUtil.post(nulsUrl + "/api/staking/pledge", jsonObject.toJSONString());
            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> {
                        TronifyPledgeResp resp = new TronifyPledgeResp();
                        resp.setTronRouterAddress(x.getString("address"));
                        return resp;
                    })
                    .orElse(null);
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("TronifyClient.pledge hash error ", exception);
            return null;
        }
    }

    public void pledgeNulsListenOrder(NulsPledgeReq req) {
        try {
            String nulsUrl = swapApplicationUtils.getNulsUrl();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("orderId", req.getOrderId());
            jsonObject.put("address", req.getAddress());
            log.info("TronifyClient.pledgeNulsListenOrder request url is {}, params is {}", nulsUrl + "/api/staking/listen/order", jsonObject.toJSONString());
            HttpUtil.post(nulsUrl + "/api/staking/listen/order", jsonObject.toJSONString());
        }catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("TronifyClient.pledge hash error ", exception);
        }
    }

    /**
     * tronify 获取交易详情
     * @return
     */
    public TronifyTransactionResp getTransaction(String hash) {
        for (int i = 0; i < 3; i++) {
            try {
                String tronifyUrl = swapApplicationUtils.getTronRentrl();
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("txHash", hash);
                log.info("TronifyClient.getTransaction request url is {}, params is {}", tronifyUrl + "/api/stake/pledge", jsonObject.toJSONString());
                String result = HttpUtil.post(tronifyUrl + "/api/stake/getTransaction", jsonObject.toJSONString());
                log.info("TronifyClient.getTransaction response is {}", result);
                Optional<JSONObject> tranObj = Optional.ofNullable(result)
                        .map(JSON::parseObject)
                        .filter(x -> x.getString("resMsg").equals("Success"));
                if (tranObj.isPresent()) {
                    return tranObj.map(x -> x.getJSONObject("data")).map(x -> {
                        TronifyTransactionResp resp = new TronifyTransactionResp();
                        resp.setContractAddress(x.getString("contractAddress"));
                        resp.setSender(x.getString("sender"));
                        resp.setReceiver(x.getString("receiver"));
                        resp.setAmount(x.getString("amount"));
                        resp.setNonce(x.getString("nonce"));
                        resp.setStatus(x.getString("status"));
                        return resp;
                    }).orElse(null);
                }else {
                    Thread.sleep(3000);
                }
            } catch (Exception exception) {
                log.error("TronifyClient.getTransaction hash error ", exception);
            }
        }
        return null;
    }

    public NulsTransactionResp getNulsTransaction(String hash) {
        for (int i = 0; i < 3; i++) {
            try {
                String nulsUrl = swapApplicationUtils.getNulsUrl();
                Map<String, Object> map = new HashMap<>();
                map.put("txHash",hash);
                log.info("TronifyClient.getTransaction request url is {}, params is {}", nulsUrl + "/api/staking/check/txhash", map);
                String result = HttpUtil.get(nulsUrl + "/api/staking/check/txhash", map);
                log.info("TronifyClient.getTransaction response is {}", result);
                Optional<JSONObject> tranObj = Optional.ofNullable(result)
                        .map(JSON::parseObject)
                        .filter(x -> x.getString("resMsg").equals("Success"));
                if (tranObj.isPresent()) {
                    return tranObj.map(x -> x.getJSONObject("data")).map(x -> {
                        NulsTransactionResp resp = new NulsTransactionResp();
                        resp.setDecimals(x.getString("decimals"));
                        resp.setBaseGas(x.getString("baseGas"));
                        resp.setFrom(x.getString("from"));
                        resp.setTo(x.getString("to"));
                        resp.setTransferFrom(x.getString("transferFrom"));
                        resp.setTransferTo(x.getString("transferTo"));
                        resp.setBaseFree(x.getString("baseFree"));
                        return resp;
                    }).orElse(null);
                }else {
                    Thread.sleep(3000);
                }
            } catch (Exception exception) {
                log.error("TronifyClient.getTransaction hash error ", exception);
            }
        }
        return null;
    }

}
