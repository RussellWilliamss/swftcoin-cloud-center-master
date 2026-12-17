package com.swftcoin.infrastructure.blockchain.model;

import lombok.Data;

@Data
public class EthBlockModel extends BaseChainModel {

    private String blockNumber;

    public EthBlockModel(BaseChainModel model, String blockNumber) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.blockNumber = blockNumber;
    }
}
