package com.swftcoin.infrastructure.blockchain.daps;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PRCYBlockChainPath extends DAPSBlockChainPath {

    @Override
    @Value("${blockchain.prcy.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    public String getType() {
        return "PRCY";
    }
}
