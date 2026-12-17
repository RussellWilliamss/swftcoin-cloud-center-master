package com.swftcoin.infrastructure.blockchain.eth.laika;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LAIKABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.laika.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "laikaApi";
    }
}