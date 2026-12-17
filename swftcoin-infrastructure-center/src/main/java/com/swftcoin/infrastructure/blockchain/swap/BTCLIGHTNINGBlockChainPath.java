package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class BTCLIGHTNINGBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType(){
        return "BTCLIGHTNING";
    }
    @Override
    public String getAddressRegex(){
        return "^lnbc[a-z0-9]{200,500}$";
    }
}
