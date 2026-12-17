package com.swftcoin.infrastructure.blockchain.eth.frz;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FRZBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.frz.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "frzApi";
    }
}
