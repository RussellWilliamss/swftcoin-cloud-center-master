package com.swftcoin.infrastructure.blockchain.btc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SPRTSBlockChainPath extends BTCBlockChainPath {
    @Override
    @Value("${blockchain.sprts.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.btc.balancebyaccountid}")
    public void setBalanceByAccountId(String balanceByAccountId) {
        super.setBalanceByAccountId(balanceByAccountId);
    }

    @Override
    @Value("${blockchain.btc.checkaddr}")
    public void setCheckaddr(String checkaddr) {
        super.setCheckaddr(checkaddr);
    }
}
