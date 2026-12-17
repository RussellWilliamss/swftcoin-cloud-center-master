package com.swftcoin.infrastructure.blockchain.eth.btt;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BTTCBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.bttc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "bttcApi";
    }
}
