package com.swftcoin.db.dao.baseWallet;

import lombok.Data;

import java.util.Date;

@Data
public class BaseWalletExtPO extends BaseWalletPO {
    private String orderBy = "id asc";

    private String coinCodeLike;

    private String minCreateTime;

    private String maxCreateTime;
}
