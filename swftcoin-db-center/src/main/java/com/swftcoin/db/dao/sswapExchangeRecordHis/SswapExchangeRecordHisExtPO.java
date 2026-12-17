package com.swftcoin.db.dao.sswapExchangeRecordHis;

import lombok.Data;

import java.util.List;

@Data
public class SswapExchangeRecordHisExtPO extends SswapExchangeRecordHisPO {

    private String orderBy = "create_time desc";
    private String source;
    private String endTime;
    private String startTime;
    private List<String> detailStateListIn;
    private List<String> detailStateListNotIn;
    private List<String> sourceFlagList;
    private String queryTime;

}
