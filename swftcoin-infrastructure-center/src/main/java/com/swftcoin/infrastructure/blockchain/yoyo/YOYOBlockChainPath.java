package com.swftcoin.infrastructure.blockchain.yoyo;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class YOYOBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.yoyo.confirm}")
    private String confirm; // 获取区块确认书

    @Override
    public String getType() {
        return "YOYO";
    }

    @Override
    @Value("${blockchain.yoyo.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.yoyo.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.yoyo.send}")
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
