package com.swftcoin.db.dao.pettyCoinOrder;

import lombok.Data;

import java.util.List;

@Data
public class PettyCoinOrderExtPo extends PettyCoinOrderPO{
    private String orderBy = "create_time desc";
    private List<String> detailStateListIn;
    private String queryTime;
}
