package com.swftcoin.infrastructure.blockchain.blocx;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BLOCXBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.blocx.confirm}")
    private String confirm;

    @Value("${blockchain.blocx.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "BLOCX";
    }

    @Override
    @Value("${blockchain.blocx.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.blocx.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.blocx.send}")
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
