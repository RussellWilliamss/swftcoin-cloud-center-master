package com.swftcoin.infrastructure.blockchain.swap;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.stereotype.Component;

@Component
public class SWAPBlockChainPath extends BaseBlockChainPath {

    private String addressRegex;
    
    public String getAddressRegex() {
        return addressRegex;
    }
    public void setAddressRegex(String addressRegex) {
        this.addressRegex = addressRegex;
    }
    @Override
    public String getDomain() {
        return null;
    }
    @Override
    public String getPrefix() {
        return null;
    }
    @Override
    public String getAddress() {
        return null;
    }
    @Override
    public String getBalance() {
        return null;
    }
    @Override
    public String getSend() {
        return null;
    }
    @Override
    public String getTx() {
        return null;
    }
    @Override
    public String getType() {
        return null;
    }
    @Override
    public String getConfirm() {
        return null;
    }
    @Override
    public String getBalanceByAccountId() {
        return null;
    }
}
