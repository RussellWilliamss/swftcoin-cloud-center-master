package com.swftcoin.swap.infrastructure.client.path.req;

import io.swagger.models.auth.In;
import lombok.Data;

import java.io.Serializable;

@Data
public class CommonSwapReq implements Serializable {

    private String equipmentNo;
    private String source;
    private String fromTokenAddress;
    private String toTokenAddress;
    private String fromAddress;
    private String toAddress;
    private String amountOutMin;
    private String dex;
    private String fromTokenChain;
    private String toTokenChain;
    private String fromTokenAmount;
    private Integer slippage = 1;

}
