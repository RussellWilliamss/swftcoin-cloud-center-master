package com.swftcoin.infrastructure.blockchain.eth.ethf;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ETHFBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ethf.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "ethfApi";
    }
}
