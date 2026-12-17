package com.swftcoin.infrastructure.blockchain.btc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class BSVBlockChainPath extends BTCBlockChainPath {
    @Override
    @Value("${blockchain.bsv.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.bsv.checkaddr}")
    public void setCheckaddr(String checkaddr) {
        super.setCheckaddr(checkaddr);
    }

    @Override
    @Value("${blockchain.btc.balancebyaccountid}")
    public void setBalanceByAccountId(String balanceByAccountId) {
        super.setBalanceByAccountId(balanceByAccountId);
    }

}
