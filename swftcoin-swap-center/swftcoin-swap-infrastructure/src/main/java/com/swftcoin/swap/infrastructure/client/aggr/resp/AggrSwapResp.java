package com.swftcoin.swap.infrastructure.client.aggr.resp;

import lombok.Data;

import java.io.Serializable;

@Data
public class AggrSwapResp implements Serializable {

    private String data;
    private String to;
    private String value;

}
