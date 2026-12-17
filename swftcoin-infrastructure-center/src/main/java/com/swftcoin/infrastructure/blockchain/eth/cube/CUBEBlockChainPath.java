package com.swftcoin.infrastructure.blockchain.eth.cube;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CUBEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.cube.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "cubeApi";
    }
}
