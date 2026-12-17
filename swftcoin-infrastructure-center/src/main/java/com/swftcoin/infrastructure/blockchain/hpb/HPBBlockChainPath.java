package com.swftcoin.infrastructure.blockchain.hpb;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HPBBlockChainPath extends ETHBlockChainPath {

    @Value("${blockchain.hpb.blockcount}")
    private String blockCount;
    @Value("${blockchain.hpb.block}")
    private String block;
    @Value("${blockchain.eth.confirm}")
    private String confirm;

    @Override
    public String getType() {
        return "HPB";
    }

    @Override
    @Value("${blockchain.hpb.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.hpb.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.hpb.send}")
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
        return this.getDomain() + "/" + this.getPrefix() + "/" + confirm;
    }

    public void setConfirm(String confim) {
        this.confirm = confim;
    }
}
