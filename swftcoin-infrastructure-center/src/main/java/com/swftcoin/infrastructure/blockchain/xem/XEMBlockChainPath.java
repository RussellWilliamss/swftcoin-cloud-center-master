package com.swftcoin.infrastructure.blockchain.xem;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XEMBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.xem.blockcount}")
    private String blockCount;
    @Value("${blockchain.xem.block}")
    private String block;
    @Value("${blockchain.xem.confirm}")
    private String confirm;

    @Override
    public String getType() {
        return "XEM";
    }

    @Override
    @Value("${blockchain.xem.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.xem.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.xem.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getBlockCount() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + blockCount;
    }

    public void setBlockCount(String blockCount) {
        this.blockCount = blockCount;
    }

    public String getBlock() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public String getConfirm() {
        return this.getDomain() + "/" + confirm;
    }

    public void setConfirm(String confim) {
        this.confirm = confim;
    }
}
