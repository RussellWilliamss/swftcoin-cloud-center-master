package com.swftcoin.db.dao.contractPlatformAddressInfo;

import lombok.Data;


@Data
public class ContractPlatformAddressInfoExtPO extends ContractPlatformAddressInfoPO{
    private String orderBy;
    private String minBalance;
    private String maxBalance;

}