package com.swftcoin.infrastructure.blockchain.eth.zkEVM;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ZKEVMBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.zkevm.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "zkevmApi";
    }
}
