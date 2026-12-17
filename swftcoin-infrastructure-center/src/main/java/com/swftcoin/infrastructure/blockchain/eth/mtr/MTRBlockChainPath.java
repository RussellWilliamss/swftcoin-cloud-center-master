package com.swftcoin.infrastructure.blockchain.eth.mtr;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MTRBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.mtr.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "mtrApi";
    }
}
