package com.swftcoin.infrastructure.blockchain.xmr;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XMRBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.xmr.blockcount}")
    private String blockCount;
    @Value("${blockchain.xmr.block}")
    private String block;
    @Value("${blockchain.xmr.confirm}")
    private String confirm;
    @Value("${blockchain.xmr.unlockBalance}")
    private String unlockBalance;

    @Override
    public String getType() {
        return "XMR";
    }

    @Override
    @Value("${blockchain.xmr.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.xmr.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.xmr.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    @Override
    @Value("${blockchain.xmr.getAddress}")
    public void setAddress(String address) {
        super.setAddress(address);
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

    public String getUnlockBalance() {
        return this.getDomain() + "/" + unlockBalance;
    }

    public void setUnlockBalance(String unlockBalance) {

        this.unlockBalance = unlockBalance;
    }

}
