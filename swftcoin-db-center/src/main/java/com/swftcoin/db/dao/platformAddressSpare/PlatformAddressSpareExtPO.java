package com.swftcoin.db.dao.platformAddressSpare;

import com.swftcoin.db.dao.platformAddress.PlatformAddressPO;

import lombok.Data;

@Data
public class PlatformAddressSpareExtPO extends PlatformAddressSparePO{
    private String orderBy;

    private Integer limit = 10;

}
