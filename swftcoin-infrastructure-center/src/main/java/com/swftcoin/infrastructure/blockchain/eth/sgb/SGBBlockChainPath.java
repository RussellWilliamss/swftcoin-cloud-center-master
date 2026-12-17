package com.swftcoin.infrastructure.blockchain.eth.sgb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

@Component
public class SGBBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.sgb.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "sgbApi";
    }
}
