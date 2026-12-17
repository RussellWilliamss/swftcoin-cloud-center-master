package com.swftcoin.infrastructure.blockchain.iotx;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class IOTXBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.iotx.confirm}")
    private String confirm;

    @Override
    public String getType() {
        return "IOTX";
    }

    @Override
    @Value("${blockchain.iotx.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.iotx.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.iotx.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getConfirm() {
        return this.getDomain() + "/" + confirm;
    }

    public void setConfirm(String confim) {
        this.confirm = confim;
    }
}
