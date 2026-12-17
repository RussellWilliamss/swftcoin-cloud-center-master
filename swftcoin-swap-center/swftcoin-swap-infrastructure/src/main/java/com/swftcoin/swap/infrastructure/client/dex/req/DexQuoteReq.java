package com.swftcoin.swap.infrastructure.client.dex.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class DexQuoteReq implements Serializable {
    private String channel;
    private String dexName;
    private String fromTokenAddress;
    private String fromTokenChain;
    private String toTokenAddress;
    private String toTokenChain;
    private String fromTokenAmount;

}
