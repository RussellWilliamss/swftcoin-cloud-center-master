package com.swftcoin.swap.infrastructure.client.dex.resp;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class EstimateGasTransferResp implements Serializable {

    private String gasLimit;
    private String gas;
    private String gasPrice;

}
