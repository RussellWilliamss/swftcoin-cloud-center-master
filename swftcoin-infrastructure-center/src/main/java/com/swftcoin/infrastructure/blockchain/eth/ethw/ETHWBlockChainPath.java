package com.swftcoin.infrastructure.blockchain.eth.ethw;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ETHWBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ethw.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "ethwApi";
    }
}
