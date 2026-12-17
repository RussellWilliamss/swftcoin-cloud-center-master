package com.swftcoin.infrastructure.blockchain.aurora;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AURORABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.aurora.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "auroraApi";
    }
}
