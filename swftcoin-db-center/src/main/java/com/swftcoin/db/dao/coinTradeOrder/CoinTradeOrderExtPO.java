package com.swftcoin.db.dao.coinTradeOrder;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class CoinTradeOrderExtPO extends CoinTradeOrderPO {

    private String orderBy = "id asc";

    private List<String> statusList;

    private List<String> statusListNotIn;

    private String minCreateTime;

    private String maxCreateTime;
}