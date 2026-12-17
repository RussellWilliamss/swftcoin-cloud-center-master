package com.swftcoin.swap.domain.translator;


import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.callDataInfo.CallDataInfoExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.domain.model.order.CallDataInfoDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CallDataInfoTranslator {



    public CallDataInfoExtPO translator2PO(CallDataInfoDO callDataInfoDO) {
        CallDataInfoExtPO callDataInfoExtPO = new CallDataInfoExtPO();
        callDataInfoExtPO.setCreateTime(callDataInfoDO.getCreateTime());
        callDataInfoExtPO.setUpdateTime(callDataInfoDO.getUpdateTime());
        callDataInfoExtPO.setR(callDataInfoDO.getR());
        callDataInfoExtPO.setS(callDataInfoDO.getS());
        callDataInfoExtPO.setV(callDataInfoDO.getV());
        callDataInfoExtPO.setRelationOrderId(callDataInfoDO.getRelationOrderId());
        callDataInfoExtPO.setCallData(callDataInfoDO.getCallData());
        callDataInfoExtPO.setMainnet(callDataInfoDO.getMainnet());
        callDataInfoExtPO.setGasFee(callDataInfoDO.getGasFee());
        callDataInfoExtPO.setGasHash(callDataInfoDO.getGasHash());
        callDataInfoExtPO.setCallDataHash(callDataInfoDO.getCallDataHash());
        callDataInfoExtPO.setMessageHash(callDataInfoDO.getMessageHash());
        callDataInfoExtPO.setRawTransaction(callDataInfoDO.getRawTransaction());
        callDataInfoExtPO.setTransactionHash(callDataInfoDO.getTransactionHash());
        if(!ObjectUtil.isEmpty(callDataInfoDO.getGasCode())){
            callDataInfoExtPO.setGasCode(callDataInfoDO.getGasCode().getCoinCode());
        }
        if(!ObjectUtil.isEmpty(callDataInfoDO.getStatus())){
            callDataInfoExtPO.setStatus(callDataInfoDO.getStatus().getCode());
        }
        if(!ObjectUtil.isEmpty(callDataInfoDO.getCoinOrderPO())){
            callDataInfoExtPO.setDepositCoinCode(callDataInfoDO.getCoinOrderPO().getDepositCoinCode());
            callDataInfoExtPO.setUserAddress(callDataInfoDO.getCoinOrderPO().getRefundAddr());
        }
        return callDataInfoExtPO;
    }

}
