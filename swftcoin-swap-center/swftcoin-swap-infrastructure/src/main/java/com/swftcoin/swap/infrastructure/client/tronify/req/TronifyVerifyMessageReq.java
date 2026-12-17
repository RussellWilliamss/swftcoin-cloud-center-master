package com.swftcoin.swap.infrastructure.client.tronify.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class TronifyVerifyMessageReq implements Serializable {

    private String message;
    private String signature;
    private String address;
    private String connectWalletType;

    public TronifyVerifyMessageReq() {
    }

    public TronifyVerifyMessageReq(String message, String signature, String address, String connectWalletType) {
        this.message = message;
        this.signature = signature;
        this.address = address;
        this.connectWalletType = connectWalletType;
    }
}
