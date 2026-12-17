package com.swftcoin.infrastructure.blockchain.eth.cfx;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CFXBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.cfx.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "cfxApi";
    }
}
