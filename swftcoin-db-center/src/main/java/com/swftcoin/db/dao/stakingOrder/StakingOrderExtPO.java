package com.swftcoin.db.dao.stakingOrder;

import lombok.Data;

@Data
public class StakingOrderExtPO extends StakingOrderPO {
    private Integer pageNum;

    private String orderBy = "create_time desc";
}
