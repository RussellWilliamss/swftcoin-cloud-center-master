package com.swftcoin.db.dao.limitCoinOrder;

import lombok.Data;

import java.util.List;

@Data
public class LimitCoinOrderExtPO extends LimitCoinOrderPO{

    private List<String> orderStateListIn;

    private List<String> detailStateListIn;

    private String receiveCoinCode;
    private String depositCoinCode;
    private String minCreateTime;
    private String maxCreateTime;
    private String flag;
    private String activeFlag;
    private String orderBy;

}
