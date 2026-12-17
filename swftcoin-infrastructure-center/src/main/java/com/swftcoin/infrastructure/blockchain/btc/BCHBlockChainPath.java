package com.swftcoin.infrastructure.blockchain.btc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//兼容bch  使用的bcc方法
@Component
public class BCHBlockChainPath extends BTCBlockChainPath {
    @Override
    @Value("${blockchain.bch.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.btc.checkaddr}")
    public void setCheckaddr(String checkaddr) {
        super.setCheckaddr(checkaddr);
    }

    @Override
    @Value("${blockchain.btc.balancebyaccountid}")
    public void setBalanceByAccountId(String balanceByAccountId) {
        super.setBalanceByAccountId(balanceByAccountId);
    }

}
