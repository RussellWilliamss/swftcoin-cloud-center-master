package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class ZECBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType(){
        return "ZEC";
    }
    @Override
    public String getAddressRegex(){
        return "^(t)[A-Za-z0-9]{34}$";
    }
}
