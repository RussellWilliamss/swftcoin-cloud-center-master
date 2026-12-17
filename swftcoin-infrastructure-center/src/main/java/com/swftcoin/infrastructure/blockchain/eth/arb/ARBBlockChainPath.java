/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.eth.arb;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ARBBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.arb.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "arbApi";
    }
}
