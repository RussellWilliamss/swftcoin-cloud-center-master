package com.swftcoin.db.dao.redPacketStatus;

import lombok.Data;

@Data
public class RedPacketStatusExtPO extends RedPacketStatusPO{
    private String orderBy = "create_time desc";

}
