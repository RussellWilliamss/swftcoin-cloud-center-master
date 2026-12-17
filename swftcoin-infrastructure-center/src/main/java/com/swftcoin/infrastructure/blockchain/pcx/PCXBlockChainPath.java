package com.swftcoin.infrastructure.blockchain.pcx;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PCXBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.pcx.confirm}")
    private String confirm;

    @Value("${blockchain.pcx.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "PCX";
    }

    @Override
    @Value("${blockchain.pcx.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.pcx.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.pcx.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getConfirm() {
        return this.getDomain() + "/" + this.getPrefix()  + "/" + confirm;
    }

    public String getValidateAddress() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateAddress;
    }
}
