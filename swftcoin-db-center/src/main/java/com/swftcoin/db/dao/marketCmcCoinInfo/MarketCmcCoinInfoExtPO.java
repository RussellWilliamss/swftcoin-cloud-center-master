package com.swftcoin.db.dao.marketCmcCoinInfo;

import lombok.Data;

import java.util.List;

@Data
public class MarketCmcCoinInfoExtPO extends MarketCmcCoinInfoPO {
    private String orderBy = "id asc";

    private String marketCodeLike;

    private List<String> cmcCoinIdList;
}