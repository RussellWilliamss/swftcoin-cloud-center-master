package com.swftcoin.infrastructure.blockchain.eth.hyperevm;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HYPEREVMBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.hyperevm.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "hyperevmApi";
    }
}