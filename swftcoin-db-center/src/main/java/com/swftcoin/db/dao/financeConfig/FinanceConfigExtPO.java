package com.swftcoin.db.dao.financeConfig;

import lombok.Data;

@Data
public class FinanceConfigExtPO extends FinanceConfigPO {
    private String orderBy = "id asc";

    private String minCreateTime;

    private String maxCreateTime;
}