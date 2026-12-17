package com.swftcoin.infrastructure.blockchain.eth.area;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AREABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.area.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "areaApi";
    }
}