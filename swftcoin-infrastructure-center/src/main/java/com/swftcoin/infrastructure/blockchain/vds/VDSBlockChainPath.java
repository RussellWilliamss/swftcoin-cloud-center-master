package com.swftcoin.infrastructure.blockchain.vds;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class VDSBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.vds.blockcount}")
    private String blockCount;
    @Value("${blockchain.vds.block}")
    private String block;
    @Value("${blockchain.vds.confirm}")
    private String confirm;

    @Override
    public String getType() {
        return "VDS";
    }

    @Override
    @Value("${blockchain.vds.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.vds.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
        @Value("${blockchain.vds.send}")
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
