package com.swftcoin.infrastructure.blockchain.nkn;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.BTCBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NKNBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.nkn.confirm}")
    private String confirm;

    @Value("${blockchain.nkn.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "NKN";
    }

    @Override
    @Value("${blockchain.nkn.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.nkn.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.nkn.send}")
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
