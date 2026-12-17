package com.swftcoin.swap.infrastructure.converter.transaction;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.sol.SOLBlockChainPath;
import com.swftcoin.infrastructure.common.CoinTypeEnum;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.utils.ExceptionUtils;
import com.swftcoin.swap.infrastructure.converter.base.ApiConverterInterface;
import com.swftcoin.swap.infrastructure.utils.BlockChainUtils;
import com.swftcoin.swap.infrastructure.utils.ContextBeanUtils;
import com.swftcoin.swap.infrastructure.utils.HttpUtils;
import com.swftcoin.swap.infrastructure.utils.SpringContextUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component(value = "SolApiConverter")
public class SolApiConverter implements ApiConverterInterface {

    private static final Logger log = LoggerFactory.getLogger(SolApiConverter.class);

    @Override
    public CoinTypeEnum getCoinType() {
        return CoinTypeEnum.SOL;
    }


    @Override
    public String getTransactionById(String hash) {
        String method = "getTransactionById";
        String result = "";
        try {
            BaseChainModel baseModel = BlockChainUtils.getBaseModel();
            JSONObject object = JSONObject.parseObject(JSONObject.toJSONString(baseModel));
            object.put("trxId", hash);
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(getCoinType().getValue());
            SOLBlockChainPath solBlockChainPath = (SOLBlockChainPath) SpringContextUtil.getBean(beanName);

            String reqUrl = solBlockChainPath.getTransaction();
            String reqParam = JSONObject.toJSONString(object);
            log.info(method + " reqUrl:" + reqUrl + " Request is " + reqParam);
            String respMessage = HttpUtils.sendHttpPostStr(reqUrl, reqParam, Constants.HTTP_TYPE_JSON);
            JSONObject respObject = JSONObject.parseObject(respMessage);
            if (Constants.RESCODE_SUCCESS.equals(respObject.getString(Constants.RESCODE))) {
                result = respObject.getString(Constants.RESDATA);
            } else {
                log.error(method + " ERROR,respMessage:" + respMessage);
            }
        } catch (Exception e) {
            log.error("Exception: {}, hash: {}", ExceptionUtils.getExceptionMsg(e), hash);
        }
        return result;
    }

}
