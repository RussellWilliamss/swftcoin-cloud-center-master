package com.swftcoin.db.dao.stakingTxRecord;

import lombok.Data;

@Data
public class StakingTxRecordExtPo extends StakingTxRecordPo {
    private Integer pageNum;

    private String orderBy = "create_time desc";
}
