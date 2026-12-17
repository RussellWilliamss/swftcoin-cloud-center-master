package com.swftcoin.swap.infrastructure.client.dex.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class GenerateTxReq implements Serializable {

    private String chain;
    private String fromAddress;
    private String toAddress;
    private String tokenAddress;
    private String gasPrice;
    private Long gasLimit;
    private String tokenAmount;
    private String decimal;

}
