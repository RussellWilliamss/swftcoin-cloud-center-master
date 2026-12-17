package com.swftcoin.db.dao.sswapExchangeRecord;

import java.util.Date;
import java.util.List;

import com.swftcoin.db.dao.coinOrder.CoinOrderPO;

import lombok.Data;

@Data
public class SswapExchangeRecordExtPO extends SswapExchangeRecordPO{

    private String orderBy = "create_time desc";
    private String source;
    private String endTime;
    private String startTime;
    private String minUpdateTime;

    private List<String> detailStateListIn;
    private List<String> detailStateListNotIn;
    private List<String> sourceFlagList;
    private String queryTime;

}
