package com.swftcoin.swap.domain.translator;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.coin.CoinListDO;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Slf4j
public class CoinListTranslator {



    @Autowired
    private ManagerUtils managerUtils;


    public CoinListExtPO translator2PO(CoinDO coinDO, Boolean available, Boolean noSupport) {
        CoinListExtPO coinListPO = new CoinListExtPO();
        coinListPO.setContact(coinDO.getContact());
        coinListPO.setCoinCode(coinDO.getCoinCode());
        coinListPO.setIsOnline(coinDO.getIsOnline());
        coinListPO.setMainNetwork(coinDO.getMainNetwork());
        //解析CoinType
        Optional.ofNullable(coinDO.getCoinType())
                .ifPresent(x -> {
                    try {
                        String str = x.getName().substring(0,1).toUpperCase() + x.getName().substring(1);
                        Class<CoinListExtPO> coinListPOClass = (Class<CoinListExtPO>) coinListPO.getClass();
                        Method method = coinListPOClass.getMethod("set" + str, String.class);
                        method.invoke(coinListPO, x.getValue());
                    } catch (Exception e) {
                        log.error("parser CoinType error", e);
                    }
                });

        //解析SupportType
        Optional.ofNullable(coinDO.getSupportType())
                .ifPresent(x -> {
                    if(coinDO.getSupportType().equals(CoinDO.SupportType.ADVANCED)){
                        coinListPO.setIsSupportAdvanced(CoinDO.SupportType.ADVANCED.getCode());
                    }
                    //重构的接口中前端并未传递
                    if(coinDO.getSupportType().equals(CoinDO.SupportType.SIMPLE)){
                        coinListPO.setIsAvailable(CoinDO.SupportType.SIMPLE.getCode());
                    }
                });

        //为 true默认查询isAvailable
        if(available.equals(Boolean.TRUE)){

            coinListPO.setIsAvailable(CoinDO.SupportType.SIMPLE.getCode());
        }

        //解析不支持兑换的币种
        if(noSupport.equals(Boolean.TRUE)
                &&!coinDO.getNoSupportList().isEmpty()){

            List<String> coinCode = coinDO.getNoSupportList().stream().map(CoinDO::getCoinCode).collect(Collectors.toList());
            coinListPO.setCoinCodeNotIn(coinCode);
        }

        return coinListPO;
    }

    public CoinListDO translator2DO(List<CoinListPO> coinListPOList) {
        List<CoinDO> coinDOList = new ArrayList<>();
        List<String> memoCodesList = Arrays.asList(managerUtils.getApplicationUtils().getMemoCodes().split(","));

        Optional.ofNullable(coinListPOList)
                .ifPresent(coinListPOS -> coinListPOS.forEach(x ->{
                    CoinDO coinDO = new CoinDO();
                    coinDO.setId(x.getId());
                    coinDO.setCoinCode(x.getCoinCode());
                    coinDO.setMainNetwork(x.getMainNetwork());
                    coinDO.setCoinAllCode(x.getCoinAllCode());
                    coinDO.setCoinName(x.getCoinName());
                    coinDO.setCoinImageUrl(x.getCoinImageUrl());
                    coinDO.setIsOnline(x.getIsOnline());
                    coinDO.setIsCharge(x.getIsCharge());
                    coinDO.setIsWithdraw(x.getIsWithdraw());
                    coinDO.setIsTransfer(x.getIsTransfer());
                    coinDO.setIsAvailable(x.getIsAvailable());
                    coinDO.setIsSupportAdvanced(x.getIsSupportAdvanced());
                    coinDO.setIsRevert(x.getIsRevert());
                    coinDO.setIsStable(x.getIsStable());
                    coinDO.setIsDefi(x.getIsDefi());
                    coinDO.setIsNft(x.getIsNft());
                    coinDO.setIsBsc(x.getIsBsc());
                    coinDO.setIsHeco(x.getIsHeco());
                    coinDO.setIsDot(x.getIsDot());
                    coinDO.setIsCoinbase(x.getIsCoinbase());
                    coinDO.setContact(x.getContact());
                    coinDO.setCoinDecimal(x.getCoinDecimal());
                    coinDO.setCoinVersion(x.getCoinVersion());
                    coinDO.setScore(x.getScore());
                    coinDO.setDrawTips(x.getDrawTips());
                    coinDO.setTransferCoinCode(CoinDO.transferCoinCode(x.getCoinCode()));
                    coinDO.setIsSupportMemo("N");
                    if (coinDO.getIsSupportAdvanced() != null && coinDO.getIsSupportAdvanced().equals("Y")) {
//                        coinDO.setNoSupportList();
                        coinDO.setNoSupportStr();
                    }
                    if (memoCodesList.contains(x.getCoinCode())) {
                        coinDO.setIsSupportMemo("Y");
                    }
                    coinDOList.add(coinDO);
                }));

        return new CoinListDO(coinDOList);
    }
}
