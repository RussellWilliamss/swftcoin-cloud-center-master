package com.swftcoin.db.dao.tronRent;

import lombok.Data;

import java.util.List;

@Data
public class TronRentExtPO extends TronRentPO{
    private String orderBy = "create_time desc";
    private String source;
    private String endTime;
    private String startTime;
    private List<String> detailStateListIn;
    private List<String> detailStateListNotIn;
    private List<String> sourceFlagList;
}
