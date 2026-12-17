package com.swftcoin.infrastructure.blockchain.eth.zkSync;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ZKSYNCBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.zkSync.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "zksyncApi";
    }
}
