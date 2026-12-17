package com.swftcoin.infrastructure.blockchain.xrp;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XRPBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.xrp.blockcount}")
    private String blockCount;
    @Value("${blockchain.xrp.block}")
    private String block;
    @Value("${blockchain.xrp.confirm}")
    private String confirm;

    @Value("${blockchain.xrp.validatename}")
    private String validateAcctName;

    @Value("${blockchain.xrp20.send}")
    private String xrp20TokenSend;

    @Value("${blockchain.xrp20.balance}")
    private String xrp20TokenBalance;

    @Value("${blockchain.xrp20.trustLine}")
    private String trustLine;

    @Override
    public String getType() {
        return "XRP";
    }

    @Override
    @Value("${blockchain.xrp.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.xrp.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.xrp.send}")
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

    public String getValidateAcctName() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateAcctName;
    }

    public void setValidateAcctName(String validateAcctName) {
        this.validateAcctName = validateAcctName;
    }


    public String getXrp20TokenSend() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + xrp20TokenSend;
    }

    public void setXrp20TokenSend(String xrp20TokenSend) {
        this.xrp20TokenSend = xrp20TokenSend;
    }

    public String getXrp20TokenBalance() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + xrp20TokenBalance;
    }

    public String getTrustLine() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + trustLine;
    }

    public void setTrustLine(String trustLine) {
        this.trustLine = trustLine;
    }

    public void setXrp20TokenBalance(String xrp20TokenBalance) {
        this.xrp20TokenBalance = xrp20TokenBalance;
    }
}
