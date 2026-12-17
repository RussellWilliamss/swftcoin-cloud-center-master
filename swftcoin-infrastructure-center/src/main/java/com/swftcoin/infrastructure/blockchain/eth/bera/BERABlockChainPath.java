package com.swftcoin.infrastructure.blockchain.eth.bera;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BERABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.bera.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "beraApi";
    }
}