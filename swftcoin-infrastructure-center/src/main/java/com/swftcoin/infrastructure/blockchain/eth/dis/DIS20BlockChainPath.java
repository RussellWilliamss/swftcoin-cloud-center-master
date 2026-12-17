/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.eth.dis;

import com.swftcoin.infrastructure.blockchain.eth.ethf.ETHFBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DIS20BlockChainPath extends DISBlockChainPath {

    @Override
    @Value("${blockchain.etf20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.etf20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.etf20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
