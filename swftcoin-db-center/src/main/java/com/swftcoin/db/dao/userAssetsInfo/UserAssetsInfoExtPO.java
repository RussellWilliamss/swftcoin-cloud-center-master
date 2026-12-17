package com.swftcoin.db.dao.userAssetsInfo;

import lombok.Data;

import java.util.List;

@Data
public class UserAssetsInfoExtPO extends UserAssetsInfoPO {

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
