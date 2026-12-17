package com.swftcoin.infrastructure.blockchain.eth.fon;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FONBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.fon.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "fonApi";
    }
}
