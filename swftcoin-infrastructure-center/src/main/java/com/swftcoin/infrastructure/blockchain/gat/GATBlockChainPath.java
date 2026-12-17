package com.swftcoin.infrastructure.blockchain.gat;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GATBlockChainPath extends BaseBlockChainPath {

    @Override
    public String getType() {
        return "GAT";
    }

    @Override
    @Value("${blockchain.gat.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.gat.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.gat.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
    
    @Value("${blockchain.gat.validatename}")
    private String validateAcctName;

    public String getValidateAcctName() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateAcctName;
    }

    public void setValidateAcctName(String validateAcctName) {
        this.validateAcctName = validateAcctName;
    }
}
