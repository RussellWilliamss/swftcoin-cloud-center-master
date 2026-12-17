package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class XECBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "XEC";
    }
    @Override
    public String getAddressRegex() {
        return "^[13][a-km-zA-HJ-NP-Z1-9]{25,34}$|^(ecash:)([qpzry9x8gf2tvdw0s3jn54khce6mua7l]{42})$";
    }
}