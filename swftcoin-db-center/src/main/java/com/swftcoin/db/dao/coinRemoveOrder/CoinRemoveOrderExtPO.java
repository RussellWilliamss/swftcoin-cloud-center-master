package com.swftcoin.db.dao.coinRemoveOrder;

import lombok.Data;

import java.util.List;

@Data
public class CoinRemoveOrderExtPO extends CoinRemoveOrderPO{
    private String orderBy = "create_time desc";
    private String flag;
    // 最小交易日期
    private String minExchangeTime;
    //是否组合查询状态
    private String activeFlag;
    private String minCreateTime;
    private String maxCreateTime;
    private List<String> detailStateListIn;
    private List<String> detailStateListNotIn;
    private List<String> orderStateListIn;
}
