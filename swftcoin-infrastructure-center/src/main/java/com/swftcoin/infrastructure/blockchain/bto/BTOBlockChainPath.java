package com.swftcoin.infrastructure.blockchain.bto;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BTOBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.bto.blockcount}")
    private String blockCount; // 根据交易id查询区块确认数
    @Value("${blockchain.bto.block}")
    private String block; // 获取ETH当前的区块上的交易信息

    @Override
    public String getType() {
        return "BTO";
    }

    @Override
    @Value("${blockchain.bto.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.bto.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.bto.send}")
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
}
