package com.swftcoin.infrastructure.blockchain.daps;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DAPSBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.btc.confirm}")
    private String confirm; // 交易确认的区块数量
    @Value("${blockchain.btc.balancebyaccountid}")
    private String balanceByAccountId;	//根据账户ID查询余额
    @Value("${blockchain.btc.balancebyaccountid}")
    private String balance;  //根据账户ID查询余额

    @Override
    @Value("${blockchain.daps.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    public String getType() {
        return "DAPS";
    }

    public String getConfirm() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + confirm;
    }

    public void setConfirm(String confirm) {
        this.confirm = confirm;
    }


    public String getBalanceByAccountId() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + balanceByAccountId;
    }

    public void setBalanceByAccountId(String balanceByAccountId) {
        this.balanceByAccountId = balanceByAccountId;
    }
    
    public String getBalance() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }
}
