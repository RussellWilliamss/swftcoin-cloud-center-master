package com.swftcoin.infrastructure.blockchain.ddam;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DDAMBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.ddam.confirm}")
    private String confirm;

    @Override
    public String getType() {
        return "DDAM";
    }

    @Override
    @Value("${blockchain.ddam.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.ddam.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.ddam.send}")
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
