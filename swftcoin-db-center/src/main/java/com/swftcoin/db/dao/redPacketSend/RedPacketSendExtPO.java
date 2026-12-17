package com.swftcoin.db.dao.redPacketSend;

import lombok.Data;

import java.util.List;

@Data
public class RedPacketSendExtPO extends RedPacketSendPO{

    private List<String> packetIdIn;


}
