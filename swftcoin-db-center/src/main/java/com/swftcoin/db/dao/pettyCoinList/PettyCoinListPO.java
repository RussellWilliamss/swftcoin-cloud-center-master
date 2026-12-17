package com.swftcoin.db.dao.pettyCoinList;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class PettyCoinListPO implements Serializable {
    private Long id;

    private String symbol;

    private String coinCode;

    private String decimals;

    private String contract;

    private String mainNetwork;

    private String isEnable;

    private String remarks;

    private String bridgeFee;

    private String chainFee;

    private Date createTime;

    private Date updateTime;

    private String exchangeRange;

}