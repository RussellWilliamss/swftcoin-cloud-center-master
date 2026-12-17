package com.swftcoin.infrastructure.blockchain.eth.metis;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class METISBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.metis.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "metisApi";
    }
}
