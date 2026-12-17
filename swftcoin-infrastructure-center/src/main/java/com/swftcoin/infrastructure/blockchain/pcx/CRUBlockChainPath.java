package com.swftcoin.infrastructure.blockchain.pcx;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CRUBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.cru.confirm}")
    private String confirm;

    @Value("${blockchain.cru.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "CRU";
    }

    @Override
    @Value("${blockchain.cru.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.cru.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.cru.send}")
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
