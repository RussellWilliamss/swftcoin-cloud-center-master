package com.swftcoin.db.dao.financeRecord;

import lombok.Data;

@Data
public class FinanceRecordExtPO extends FinanceRecordPO {
    private String orderBy = "id asc";

    private String minCreateTime;

    private String maxCreateTime;
}