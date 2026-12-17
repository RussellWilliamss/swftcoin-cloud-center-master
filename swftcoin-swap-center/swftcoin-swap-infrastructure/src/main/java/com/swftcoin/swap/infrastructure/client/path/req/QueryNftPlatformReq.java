package com.swftcoin.swap.infrastructure.client.path.req;

import lombok.Data;

import java.io.Serializable;

@Data
public class QueryNftPlatformReq implements Serializable {
    private Integer pageSize;
    private Integer page;
    private String orderBy;
    private String keywords;
    private String idIn;
    private String isGamefi;

}
