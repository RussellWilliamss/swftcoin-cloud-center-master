/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.eth.dis;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DISBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.etf.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "etfApi";
    }
}