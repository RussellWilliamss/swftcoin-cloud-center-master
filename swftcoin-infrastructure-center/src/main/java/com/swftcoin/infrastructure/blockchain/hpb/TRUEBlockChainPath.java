package com.swftcoin.infrastructure.blockchain.hpb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TRUEBlockChainPath extends HPBBlockChainPath {
    @Override
    @Value("${blockchain.true.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
}

    @Override
    @Value("${blockchain.eth.confirm}")
    public void setConfirm(String confim) {
        super.setConfirm(confim);
    }

}
