package com.swftcoin.infrastructure.blockchain.sui;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SUIBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.sui.confirm}")
    private String confirm;

    @Value("${blockchain.sui.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "SUI";
    }

    @Override
    @Value("${blockchain.sui.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.sui.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.sui.send}")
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
