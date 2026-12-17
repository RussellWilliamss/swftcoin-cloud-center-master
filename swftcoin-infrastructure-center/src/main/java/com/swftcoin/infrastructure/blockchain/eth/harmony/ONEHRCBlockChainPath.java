package com.swftcoin.infrastructure.blockchain.eth.harmony;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ONEHRCBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.hrc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "harmonyApi";
    }
}
