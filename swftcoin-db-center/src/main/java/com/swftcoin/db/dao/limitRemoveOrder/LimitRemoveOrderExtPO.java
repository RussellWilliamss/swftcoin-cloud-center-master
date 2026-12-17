package com.swftcoin.db.dao.limitRemoveOrder;

import lombok.Data;

import java.util.List;

@Data
public class LimitRemoveOrderExtPO extends LimitRemoveOrderPO{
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
