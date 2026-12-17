package com.swftcoin.infrastructure.blockchain.nerve;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NVTNERVEBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.nvtnerve.blockcount}")
    private String blockCount;
    @Value("${blockchain.nvtnerve.block}")
    private String block;
    @Value("${blockchain.nvtnerve.confirm}")
    private String confirm;
    @Value("${blockchain.nvtnerve.checkaddr}")
    private String checkaddr;

    @Override
    public String getType() {
        return "NVT(NERVE)";
    }

    @Override
    @Value("${blockchain.nvtnerve.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.nvtnerve.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.nvtnerve.send}")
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

    public String getCheckaddr() {
        return this.getDomain() + "/" + checkaddr;
    }

    public void setCheckaddr(String checkaddr) {
        this.checkaddr = checkaddr;
    }
}