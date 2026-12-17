package com.swftcoin.db.dao.userTxRecord;

import com.swftcoin.db.dao.coinTradeOrder.CoinTradeOrderPO;
import lombok.Data;

import java.util.List;

@Data
public class UserTxRecordExtPO extends UserTxRecordPO{
    private List<String> txStatusListIn;
    private List<String> tradeTypeListIn;


    private String orderBy = "id asc";

    private List<String> tradeTypeList;

    private String minCreateTime;

    private String maxCreateTime;

    private List<String> txIdIn;

    private String txIdLike;


}