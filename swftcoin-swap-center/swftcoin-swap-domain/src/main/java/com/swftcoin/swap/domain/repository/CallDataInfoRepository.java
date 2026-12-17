package com.swftcoin.swap.domain.repository;

import com.swftcoin.db.dao.callDataInfo.CallDataInfoExtPO;
import com.swftcoin.db.dao.callDataInfo.CallDataInfoMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.swap.domain.model.order.CallDataInfoDO;
import com.swftcoin.swap.domain.translator.CallDataInfoTranslator;
import com.swftcoin.swap.domain.translator.CoinOrderTranslator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CallDataInfoRepository {
    @Autowired
    private CallDataInfoTranslator callDataInfoTranslator;

    @Autowired
    private CallDataInfoMapper callDataInfoMapper;

    public int save(CallDataInfoDO callDataInfoDO) {
        CallDataInfoExtPO callDataInfoExtPO = callDataInfoTranslator.translator2PO(callDataInfoDO);
        return callDataInfoMapper.insertSelective(callDataInfoExtPO);
    }
}
