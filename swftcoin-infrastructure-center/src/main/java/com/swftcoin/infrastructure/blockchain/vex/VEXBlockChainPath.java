package com.swftcoin.infrastructure.blockchain.vex;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class VEXBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.vex.confirm}")
    private String confirm; // 获取区块确认书

    @Override
    public String getType() {
        return "VEX";
    }

    @Override
    @Value("${blockchain.vex.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.vex.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.vex.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getConfirm() {
        return this.getDomain() + "/" + confirm;
    }

    public void setConfirm(String confirm) {
        this.confirm = confirm;
    }

}
