package com.swftcoin.db.dao.interestRecord;

import lombok.Data;

import java.util.List;

@Data
public class InterestRecordExtPO extends InterestRecordPO {
    private String orderBy = "id asc";

    private String minCreateTime;

    private String maxCreateTime;

    private List<String> interestTypeList;
}