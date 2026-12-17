package com.swftcoin.infrastructure.blockchain.eth.mantle;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MANTLEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.mantle.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "mantleApi";
    }
}
