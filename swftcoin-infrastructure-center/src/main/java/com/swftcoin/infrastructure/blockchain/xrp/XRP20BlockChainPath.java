/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.xrp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XRP20BlockChainPath extends XRPBlockChainPath{

    @Override
    @Value("${blockchain.xrp20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.xrp20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }


}
