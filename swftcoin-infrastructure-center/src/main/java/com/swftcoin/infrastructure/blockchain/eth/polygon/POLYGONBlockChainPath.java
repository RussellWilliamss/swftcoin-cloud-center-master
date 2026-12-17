package com.swftcoin.infrastructure.blockchain.eth.polygon;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class POLYGONBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.polygon.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "polygonApi";
    }
}
