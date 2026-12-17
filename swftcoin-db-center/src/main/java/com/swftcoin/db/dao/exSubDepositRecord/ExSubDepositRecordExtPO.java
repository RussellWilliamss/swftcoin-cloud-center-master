package com.swftcoin.db.dao.exSubDepositRecord;

import lombok.Data;

import java.util.List;

@Data
public class ExSubDepositRecordExtPO extends ExSubDepositRecordPO{
    private List<String> orderIdList;
}
