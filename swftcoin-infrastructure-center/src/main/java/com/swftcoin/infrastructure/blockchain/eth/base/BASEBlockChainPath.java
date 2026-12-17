package com.swftcoin.infrastructure.blockchain.eth.base;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BASEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.base.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "baseApi";
    }
}
