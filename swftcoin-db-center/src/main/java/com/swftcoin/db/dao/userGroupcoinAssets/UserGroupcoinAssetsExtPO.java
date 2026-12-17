package com.swftcoin.db.dao.userGroupcoinAssets;

import lombok.Data;

@Data
public class UserGroupcoinAssetsExtPO extends UserGroupcoinAssetsPO {
    private String orderBy = "id asc";

    private String minCreateTime;

    private String maxCreateTime;
}