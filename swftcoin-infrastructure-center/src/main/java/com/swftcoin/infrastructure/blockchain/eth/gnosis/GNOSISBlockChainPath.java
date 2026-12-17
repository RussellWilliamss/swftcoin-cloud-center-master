package com.swftcoin.infrastructure.blockchain.eth.gnosis;


import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GNOSISBlockChainPath extends ETHBlockChainPath {

    @Override
    @Value("${blockchain.gnosis.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "gnosisApi";
    }
}
