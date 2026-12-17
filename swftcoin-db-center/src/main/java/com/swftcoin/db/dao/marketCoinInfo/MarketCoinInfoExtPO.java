package com.swftcoin.db.dao.marketCoinInfo;

import lombok.Data;

import java.util.List;

@Data
public class MarketCoinInfoExtPO extends MarketCoinInfoPO {

    private String orderBy = "id asc";

    private String marketCodeLike;

    private List<String> coinIdList;
}