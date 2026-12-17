package com.swftcoin.infrastructure.blockchain.hpb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class WANBlockChainPath extends HPBBlockChainPath {
    @Override
    @Value("${blockchain.wan.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
}

    @Override
    @Value("${blockchain.eth.confirm}")
    public void setConfirm(String confim) {
        super.setConfirm(confim);
    }

}
