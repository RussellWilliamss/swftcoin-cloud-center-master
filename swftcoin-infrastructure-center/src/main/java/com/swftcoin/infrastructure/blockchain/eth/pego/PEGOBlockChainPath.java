package com.swftcoin.infrastructure.blockchain.eth.pego;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PEGOBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.pego.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "pegoApi";
    }
}
