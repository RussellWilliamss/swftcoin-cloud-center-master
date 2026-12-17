package com.swftcoin.db.dao.stakingAddress;

import lombok.Data;

@Data
public class StakingAddressExtPo extends StakingAddressPo {
    private Integer pageNum;

    private String orderBy = "create_time desc";
}
