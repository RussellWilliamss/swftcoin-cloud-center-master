package com.swftcoin.swap.infrastructure.client.path.resp;

import lombok.Data;

import java.io.Serializable;

@Data
public class SwapResp implements Serializable {

    private String from;
    private String to;
    private String value;
    private Integer gas;
    private String data;

}
