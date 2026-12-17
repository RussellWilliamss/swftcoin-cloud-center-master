package com.swftcoin.infrastructure.blockchain.hvh;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HVHBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.hvh.confirm}")
    private String confirm;

    @Value("${blockchain.hvh.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "HVH(HVH)";
    }

    @Override
    @Value("${blockchain.hvh.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.hvh.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.hvh.send}")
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
