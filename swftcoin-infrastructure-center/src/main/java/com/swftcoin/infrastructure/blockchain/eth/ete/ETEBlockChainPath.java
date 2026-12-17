package com.swftcoin.infrastructure.blockchain.eth.ete;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ETEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ete.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "eteApi";
    }
}
