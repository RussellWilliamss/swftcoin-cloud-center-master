package com.swftcoin.infrastructure.blockchain.nuls;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NULSBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.nuls.blockcount}")
    private String blockCount;
    @Value("${blockchain.nuls.block}")
    private String block;
    @Value("${blockchain.nuls.confirm}")
    private String confirm;
    @Value("${blockchain.nuls.checkaddr}")
    private String checkaddr;

    @Override
    public String getType() {
        return "NULS";
    }

    @Override
    @Value("${blockchain.nuls.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.nuls.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.nuls.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getPrefixField(){
        return "nulsApi";
    }
    public String getConfirmField(){
        return this.confirm;
    }
    public String getCheckaddrField(){
        return this.checkaddr;
    }
    public String getBlockCountField(){
        return this.blockCount;
    }
    public String getBlockField(){
        return this.block;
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

    public String getCheckaddr() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + checkaddr;
    }

    public void setCheckaddr(String checkaddr) {
        this.checkaddr = checkaddr;
    }
}
