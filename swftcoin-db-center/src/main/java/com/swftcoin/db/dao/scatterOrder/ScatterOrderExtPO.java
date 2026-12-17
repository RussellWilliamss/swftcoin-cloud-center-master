package com.swftcoin.db.dao.scatterOrder;

import lombok.Data;

import java.util.Date;

@Data
public class ScatterOrderExtPO extends ScatterOrderPO{

    private String orderBy = "create_time desc";

    private Date createTimeGt;

    private String endDate;

    private String nowDate;
}
