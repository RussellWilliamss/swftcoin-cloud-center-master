package com.swftcoin.infrastructure.blockchain.eth.fvm;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FVMBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.fvm.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "fvmApi";
    }
}
