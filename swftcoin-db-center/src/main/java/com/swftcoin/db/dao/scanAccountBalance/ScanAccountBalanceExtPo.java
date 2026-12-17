package com.swftcoin.db.dao.scanAccountBalance;

import lombok.Data;

@Data
public class ScanAccountBalanceExtPo extends ScanAccountBalancePo {
    private Integer pageNum;

    private String orderBy = "create_time desc";
}
