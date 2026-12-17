package com.swftcoin.infrastructure.blockchain.eth.orc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

@Component
public class WONGBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ontorc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "ontevmApi";
    }
}
