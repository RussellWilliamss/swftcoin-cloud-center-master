package com.swftcoin.infrastructure.blockchain.eos;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class VAULTABlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.vaulta.blockcount}")
    private String blockCount; // 根据交易id查询区块确认数
    @Value("${blockchain.vaulta.block}")
    private String block; // 获取ETH当前的区块上的交易信息
    @Value("${blockchain.vaulta.confirm}")
    private String confirm; // 获取区块确认书


    @Override
    public String getType() {
        return "A(Vaulta)";
    }

    @Override
    @Value("${blockchain.vaulta.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.vaulta.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.vaulta.send}")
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

    public void setConfirm(String confirm) {
        this.confirm = confirm;
    }
}
