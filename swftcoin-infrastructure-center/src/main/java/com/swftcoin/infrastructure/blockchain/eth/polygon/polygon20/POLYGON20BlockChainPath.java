package com.swftcoin.infrastructure.blockchain.eth.polygon.polygon20;

import com.swftcoin.infrastructure.blockchain.eth.polygon.POLYGONBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class POLYGON20BlockChainPath extends POLYGONBlockChainPath {

    @Override
    @Value("${blockchain.polygon20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    @Override
    @Value("${blockchain.polygon20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.polygon20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    @Override
    public String getAddress() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getAddressField();
    }

    @Override
    public String getConfirm() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getConfirmField();
    }

    @Override
    public String getTx() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getTxField();
    }

    @Override
    public String getTransactionReceipt() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getTransactionReceiptField();
    }

    @Override
    public String getCurrencyBlockNumber() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getCurrencyBlockNumberField();
    }

    @Override
    public String getBlock() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getBlockField();
    }
}
