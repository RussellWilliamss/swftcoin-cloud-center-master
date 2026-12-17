package com.swftcoin.infrastructure.blockchain.vet;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class VETBlockChainPath extends ETHBlockChainPath {

    @Value("${blockchain.vet.vthoBalance}")
    private String vthoBalance;

    @Override
    @Value("${blockchain.vet.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getVthoBalance() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + vthoBalance;
    }

    public void setVthoBalance(String vthoBalance) {
        this.vthoBalance = vthoBalance;
    }
}
