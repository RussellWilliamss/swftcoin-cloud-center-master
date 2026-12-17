package com.swftcoin.swap.infrastructure.client.tronify.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class NulsVerifyMessageReq implements Serializable {

    private String message;
    private String signedMsg;
    private String address;
    private String uniqueKey;

    public NulsVerifyMessageReq() {
    }

    public NulsVerifyMessageReq(String message, String signedMsg, String address, String uniqueKey) {
        this.message = message;
        this.signedMsg = signedMsg;
        this.address = address;
        this.uniqueKey = uniqueKey;
    }
}
