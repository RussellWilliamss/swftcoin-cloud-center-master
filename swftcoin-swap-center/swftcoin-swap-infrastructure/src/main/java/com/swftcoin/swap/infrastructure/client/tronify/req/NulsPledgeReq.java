package com.swftcoin.swap.infrastructure.client.tronify.req;

import lombok.Data;

import java.io.Serializable;

@Data
//@Builder
public class NulsPledgeReq implements Serializable {

    private String orderId;
    private String address;

    public NulsPledgeReq() {
    }

    public NulsPledgeReq(String orderId, String address) {
        this.orderId = orderId;
        this.address = address;
    }
}
