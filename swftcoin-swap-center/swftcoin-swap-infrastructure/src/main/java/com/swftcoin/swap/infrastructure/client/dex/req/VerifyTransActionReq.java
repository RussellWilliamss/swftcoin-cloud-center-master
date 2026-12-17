package com.swftcoin.swap.infrastructure.client.dex.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class VerifyTransActionReq implements Serializable {

    private String chain;
    private String rawTransaction;
    private String r;
    private String s;
    private String v;
    private String fromAddress;
    private String callData;
    private String transactionHash;
    private String contact;
    private String gasPrice;
    private String gasLimit;


}
