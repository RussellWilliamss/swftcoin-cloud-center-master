package com.swftcoin.infrastructure.blockchain.libra;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LIBRABlockChainPath extends BaseBlockChainPath {


    @Override
    public String getType() {
        return "LIBRA";
    }

    @Override
    @Value("${blockchain.libra.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.libra.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.libra.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

}
