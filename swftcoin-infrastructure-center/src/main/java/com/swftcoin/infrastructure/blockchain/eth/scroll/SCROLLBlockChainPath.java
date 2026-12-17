package com.swftcoin.infrastructure.blockchain.eth.scroll;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SCROLLBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.scroll.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "scrollApi";
    }
}
