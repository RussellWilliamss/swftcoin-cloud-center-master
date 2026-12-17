package com.swftcoin.swap.infrastructure.client.aggr.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class AggrUpdateDataAndStatusReq implements Serializable {

    private String fromTokenAddress;
    private String fromTokenChain;
    private String toTokenAddress;
    private String toTokenChain;
    private String fromTokenAmount;
    private String fromAddress;
    private String toAddress;
    private String amountOutMin;
    private String sourceFlag;
    private String equipmentNo;
    private String slippage;
    private String dex;
    private String hash;


}
