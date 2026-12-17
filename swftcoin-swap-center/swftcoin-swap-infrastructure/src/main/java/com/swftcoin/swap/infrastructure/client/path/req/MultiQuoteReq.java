package com.swftcoin.swap.infrastructure.client.path.req;

import lombok.Data;

import java.io.Serializable;

@Data
public class MultiQuoteReq implements Serializable {
    private String equipmentNo;
    private String source;
    private String fromTokenAddress;
    private String toTokenAddress;
    private String fromTokenAmount;
    private String fromTokenChain;
    private String toTokenChain;
    private String userAddr;
    private String toAddress;
    private String slippage = "1";


}
