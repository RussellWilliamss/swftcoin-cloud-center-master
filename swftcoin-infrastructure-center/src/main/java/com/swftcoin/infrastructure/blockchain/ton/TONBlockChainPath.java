package com.swftcoin.infrastructure.blockchain.ton;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TONBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.ton.confirm}")
    private String confirm;

    @Value("${blockchain.ton.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "TON";
    }

    @Override
    @Value("${blockchain.ton.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.ton.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.ton.send}")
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
