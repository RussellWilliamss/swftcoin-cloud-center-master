package com.swftcoin.infrastructure.blockchain.eth.grc;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GRCBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.grc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "grcApi";
    }
}
