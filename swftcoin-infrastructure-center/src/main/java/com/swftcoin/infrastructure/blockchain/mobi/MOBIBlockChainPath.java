package com.swftcoin.infrastructure.blockchain.mobi;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MOBIBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.mobi.address}")
    private String address;
    @Value("${blockchain.mobi.initsend}")
    private String initsend;
    @Value("${blockchain.mobi.send}")
    private String send;
    @Value("${blockchain.mobi.transaction}")
    private String transaction;
    @Value("${blockchain.mobi.balancebyaccountid}")
    private String balancebyaccountid;
    @Value("${blockchain.mobi.addtrust}")
    private String addtrust;
    @Value("${blockchain.mobi.validateacct}")
    private String validateacct;
    @Value("${blockchain.mobi.validatetrust}")
    private String validatetrust;

    @Override
    public String getType() {
        return "MOBI";
    }

    @Override
    @Value("${blockchain.mobi.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    public String getAddress() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    public String getInitsend() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + initsend;
    }

    public void setInitsend(String initsend) {
        this.initsend = initsend;
    }

    @Override
    public String getSend() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + send;
    }

    @Override
    public void setSend(String send) {
        this.send = send;
    }

    public String getTransaction() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }

    public String getBalancebyaccountid() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + balancebyaccountid;
    }

    public void setBalancebyaccountid(String balancebyaccountid) {
        this.balancebyaccountid = balancebyaccountid;
    }

    public String getAddtrust() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + addtrust;
    }

    public void setAddtrust(String addtrust) {
        this.addtrust = addtrust;
    }

    public String getValidateacct() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateacct;
    }

    public void setValidateacct(String validateacct) {
        this.validateacct = validateacct;
    }

    public String getValidatetrust() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validatetrust;
    }

    public void setValidatetrust(String validatetrust) {
        this.validatetrust = validatetrust;
    }
}
