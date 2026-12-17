package com.swftcoin.swap.infrastructure.client.path.req;

import lombok.Data;

import java.io.Serializable;

@Data
public class QueryNftItemReq implements Serializable {
    private Integer pageSize;
    private Integer page;
    private Long platformId;
    private Long collectionId;
    private String mainnet;
    private String mainnetIn;
    private String buyNow;
    private String orderBy;
    private String keywords;
    private Long id;
    private String idIn;
    private String index;

    public QueryNftItemReq() {
    }
}
