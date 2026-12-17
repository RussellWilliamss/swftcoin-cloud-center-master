package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class FLOWBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType(){
        return "FLOW";
    }
    @Override
    public String getAddressRegex(){
        return "^(0x)[0-9A-Fa-f]{16}$";
    }
}
