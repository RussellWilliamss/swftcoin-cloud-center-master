package com.swftcoin.swap.infrastructure.client.dex.req;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class EstimateGasTransferReq implements Serializable {

    private String chain;
    private String from;
    private String to;
    private String contract;
    private String value;
    private Integer decimail;

}
