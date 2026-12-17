package com.swftcoin.infrastructure.blockchain.dbc;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBCBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.dbc.confirm}")
    private String confirm;

    @Value("${blockchain.dbc.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "DBC";
    }

    @Override
    @Value("${blockchain.dbc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.dbc.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.dbc.send}")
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
