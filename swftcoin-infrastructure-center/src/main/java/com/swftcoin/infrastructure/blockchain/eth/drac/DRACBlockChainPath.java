package com.swftcoin.infrastructure.blockchain.eth.drac;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DRACBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.drac.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "dracApi";
    }
}
