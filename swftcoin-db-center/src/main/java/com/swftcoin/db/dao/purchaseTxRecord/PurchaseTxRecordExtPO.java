package com.swftcoin.db.dao.purchaseTxRecord;

import lombok.Data;

@Data
public class PurchaseTxRecordExtPO extends PurchaseTxRecordPO{

    private String orderBy = "create_time";
}
