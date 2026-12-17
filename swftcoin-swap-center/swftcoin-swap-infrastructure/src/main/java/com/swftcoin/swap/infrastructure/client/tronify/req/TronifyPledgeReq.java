package com.swftcoin.swap.infrastructure.client.tronify.req;

import lombok.Data;

import java.io.Serializable;

@Data
//@Builder
public class TronifyPledgeReq implements Serializable {

    private String userAddress;
    private String amount;
    private String productId;

    public TronifyPledgeReq() {
    }

    public TronifyPledgeReq(String userAddress, String amount) {
        this.userAddress = userAddress;
        this.amount = amount;
    }

    public TronifyPledgeReq(String userAddress, String amount, String productId) {
        this.userAddress = userAddress;
        this.amount = amount;
        this.productId = productId;
    }
}
