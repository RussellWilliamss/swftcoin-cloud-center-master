package com.swftcoin.infrastructure.blockchain.eth.ozone;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OZONEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ozone.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "ozoneApi";
    }
}
