package com.swftcoin.infrastructure.blockchain.eth.sonic;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SONICBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.sonic.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "sonicApi";
    }
}