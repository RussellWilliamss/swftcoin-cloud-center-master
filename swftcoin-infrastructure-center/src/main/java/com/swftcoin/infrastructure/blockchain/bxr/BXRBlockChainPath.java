package com.swftcoin.infrastructure.blockchain.bxr;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BXRBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.bxr.confirm}")
    private String confirm;

    @Value("${blockchain.bxr.validateAddress}")
    private String validateAddress;
    @Value("${blockchain.bxr.blockcount}")
    private String blockCount;
    @Value("${blockchain.bxr.block}")
    private String block;
    @Override
    public String getType() {
        return "BXR";
    }

    @Override
    @Value("${blockchain.bxr.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.bxr.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.bxr.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getPrefixField(){
        return "bxrApi";
    }
    public String getConfirmField(){
        return this.confirm;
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
        return this.getDomain() + "/" + this.getPrefix()  + "/" + confirm;
    }

    public String getValidateAddress() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateAddress;
    }
}
