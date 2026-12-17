package com.swftcoin.swap.infrastructure.client.aggr.resp;

import lombok.Data;

import java.io.Serializable;

@Data
public class AggrUpdateDataAndStatusResp implements Serializable {

    private String orderId;

}
