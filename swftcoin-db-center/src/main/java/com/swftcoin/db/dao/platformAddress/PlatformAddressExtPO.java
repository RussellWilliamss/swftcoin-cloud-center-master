package com.swftcoin.db.dao.platformAddress;

import lombok.Data;

@Data
public class PlatformAddressExtPO extends PlatformAddressPO{
    private String orderBy;

    private Integer limit = 10;

    private String minBalance;
    private String maxBalance;

}
