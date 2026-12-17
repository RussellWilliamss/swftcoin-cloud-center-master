package com.swftcoin.db.dao.coldWalletBalance;

import lombok.Data;

import java.util.Date;

@Data
public class ColdWalletBalanceExtPO extends ColdWalletBalancePO {
    private String orderBy = "id asc";

    private String coinCodeLike;
    private String minCreateTime;

    private String maxCreateTime;
}