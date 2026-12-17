/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.eth.klay;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KLAYBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.klay.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    public String getType() {
        return "KLAY";
    }

    public String getPrefixField(){
        return "klayApi";
    }
    public String getAddressRegex() {
        return "^0x[0-9a-fA-F]{40}$";
    }
}
