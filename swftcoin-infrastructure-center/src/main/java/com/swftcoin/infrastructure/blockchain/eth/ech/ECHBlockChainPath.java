package com.swftcoin.infrastructure.blockchain.eth.ech;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ECHBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ech.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "echApi";
    }
}
