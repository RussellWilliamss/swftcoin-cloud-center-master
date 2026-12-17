package com.swftcoin.db.dao.sswapv3ExchangeRecord;

import java.util.List;

import lombok.Data;

@Data
public class Sswapv3ExchangeRecordExtPO extends Sswapv3ExchangeRecordPO {

    private String orderBy = "create_time desc";
    private String source;
    private String endTime;
    private String startTime;
    private List<String> detailStateListIn;
    private List<String> detailStateListNotIn;
    private List<String> sourceFlagList;

}
