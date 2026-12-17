package com.swftcoin.db.dao.redPacketConfig;

import lombok.Data;

import java.util.List;

@Data
public class RedPacketConfigExtPO extends RedPacketConfigPO{
    private List<String> coinCodeNotIn;
    private List<String> coinCodeIn;
}
