package com.swftcoin.db.dao.coinOrder;

import lombok.Data;

import java.util.List;

@Data
public class CoinOrderExtPO extends CoinOrderPO{

    private Integer pageNum;
    private String orderBy = "create_time desc";
    private String flag;
    // 最小交易日期
    private String minExchangeTime;
    //是否组合查询状态
    private String activeFlag;
    private String minCreateTime;
    private String maxCreateTime;
    private String minUpdateTime;

    private List<String> detailStateListIn;
    private List<String> detailStateListNotIn;
    private List<String> orderStateListIn;
    private List<String> sourceFlagList;
    private List<String> swapTypeList;
    private String queryTime;
}
