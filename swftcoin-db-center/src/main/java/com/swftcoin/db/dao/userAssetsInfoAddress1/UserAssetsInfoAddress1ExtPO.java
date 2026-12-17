package com.swftcoin.db.dao.userAssetsInfoAddress1;

import lombok.Data;

import java.util.List;

@Data
public class UserAssetsInfoAddress1ExtPO extends UserAssetsInfoAddress1PO {

    private String orderBy = "id asc";

    private String equivalentUSDT;
    private String freezeNumUSDT;
    private String avaliableNum = "0";
    private String freezeNum = "0";

    private String minAvailableAmount;
    private String maxAvailableAmount;
    private List<String> currencyTypeListIn;


    private String minTotalAmount;
    private String maxTotalAmount;
}
