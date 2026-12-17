package com.swftcoin.db.dao.exchangeAddress;

import lombok.Data;

import java.util.Date;

@Data
public class ExchangeAddressExtPO extends ExchangeAddressPO {
    private String orderBy = "id asc";

    private String minCreateTime;

    private String maxCreateTime;
}