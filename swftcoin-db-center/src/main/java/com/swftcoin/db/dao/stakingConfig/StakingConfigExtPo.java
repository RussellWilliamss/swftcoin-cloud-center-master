package com.swftcoin.db.dao.stakingConfig;

import lombok.Data;

@Data
public class StakingConfigExtPo extends StakingConfigPo {
    private Integer pageNum;

    private String orderBy = "create_time desc";
}
