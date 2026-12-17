package com.swftcoin.db.dao.scanAddressRecord;

import java.util.Date;

public class ScanAddressRecordExtPO extends ScanAddressRecordPO{

    private String orderBy = "height desc";

    private String heightStart;

    private String heightEnd;

    public String getHeightStart() {
        return heightStart;
    }

    public void setHeightStart(String heightStart) {
        this.heightStart = heightStart;
    }

    public String getHeightEnd() {
        return heightEnd;
    }

    public void setHeightEnd(String heightEnd) {
        this.heightEnd = heightEnd;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }
}
