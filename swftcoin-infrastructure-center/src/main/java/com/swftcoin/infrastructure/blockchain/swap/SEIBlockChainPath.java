package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class SEIBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType(){
        return "SEI";
    }
    @Override
    public String getAddressRegex(){
        return "^(sei)[0-9A-Za-z]{39}$";
    }
}
