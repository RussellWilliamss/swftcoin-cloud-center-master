package com.swftcoin.infrastructure.blockchain.aelf;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AELFBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.aelf.confirm}")
    private String confirm;

    @Value("${blockchain.aelf.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "AELF";
    }

    @Override
    @Value("${blockchain.aelf.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.aelf.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.aelf.send}")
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
