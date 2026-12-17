package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.blockchain.model.TokenContractModel;
import com.swftcoin.infrastructure.blockchain.model.xrp.XrpBalanceModel;
import com.swftcoin.infrastructure.blockchain.xrp.XRPBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class WthdrawCheckUtils {

    public static String withdrawCheck(String coinCode,String targetAddress){
        String result = "";
        try {
            List<String> xrplist = CoinListUtils.getXrp20TokenList();
            xrplist.remove("XRP");
            String[] arr = targetAddress.split("#");
            String address = arr[0];
            if (xrplist.contains(coinCode)) {
                TokenContractModel tokenContractModel = CoinListUtils.getTokenContract(coinCode);
                XrpBalanceModel model =
                        new XrpBalanceModel(BlockChainUtils.getBaseModel(), address, tokenContractModel);
                String beanName = ContextBeanUtils.formatBlockChainPathBeanName(Constants.COIN_CODE_XRP);
                XRPBlockChainPath blockChainPath = (XRPBlockChainPath) SpringContextUtil.getBean(beanName);
                String blockReqUrl = blockChainPath.getXrp20TokenBalance();
                String reqParam = JSON.toJSONString(model);
                log.info("withdrawCheck" + " reqUrl:" + blockReqUrl + " Request is " + reqParam);
                String respMessage = HttpUtil.post(blockReqUrl, reqParam, 5000);
                log.info("withdrawCheck" + " Response is " + respMessage);
                JSONObject jsonObject = JSON.parseObject(respMessage);
                result = jsonObject.getString("data");
            } else {
                result = "success";
            }
        } catch (Exception e) {
            log.error("WthdrawCheckUtils.withdrawCheck " + JSONObject.toJSONString(e));
        }
        return result;
    }


    public static String balanceCheck(String coinCode,String targetAddress){
        String result = "";
        try {
            List<String> xrplist = CoinListUtils.getXrp20TokenList();
            xrplist.remove("XRP");
            String[] arr = targetAddress.split("#");
            String address = arr[0];
            if (xrplist.contains(coinCode)) {
                TokenContractModel tokenContractModel = CoinListUtils.getTokenContract(coinCode);
                XrpBalanceModel model =
                        new XrpBalanceModel(BlockChainUtils.getBaseModel(), address, tokenContractModel);
                String beanName = ContextBeanUtils.formatBlockChainPathBeanName(Constants.COIN_CODE_XRP);
                XRPBlockChainPath blockChainPath = (XRPBlockChainPath) SpringContextUtil.getBean(beanName);
                String blockReqUrl = blockChainPath.getTrustLine();
                String reqParam = JSON.toJSONString(model);
                log.info("balanceCheck" + " reqUrl:" + blockReqUrl + " Request is " + reqParam);
                String respMessage = HttpUtil.post(blockReqUrl, reqParam, 5000);
                log.info("balanceCheck" + " Response is " + respMessage);
                JSONObject jsonObject = JSON.parseObject(respMessage);
                result = jsonObject.getString("data");
            }
        } catch (Exception e) {
            log.error("WthdrawCheckUtils.balanceCheck " + JSONObject.toJSONString(e));
        }
        return result;
    }
}
