package com.swftcoin.swap.infrastructure.client.aggr.req;

import com.swftcoin.swap.api.request.path.QuoteReq;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class AggrQuoteReq implements Serializable {


    private String equipmentNo;
    private String sourceFlag;
    private String fromTokenAddress;
    private String fromTokenChain;
    private String toTokenAddress;
    private String toTokenChain;
    private String fromTokenAmount;



}
