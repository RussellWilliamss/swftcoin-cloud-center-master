package com.swftcoin.db.dao.pettyCoinList;

import lombok.Data;

@Data
public class PettyCoinListExtPo extends PettyCoinListPO{
    private String orderBy = "create_time desc";
}
