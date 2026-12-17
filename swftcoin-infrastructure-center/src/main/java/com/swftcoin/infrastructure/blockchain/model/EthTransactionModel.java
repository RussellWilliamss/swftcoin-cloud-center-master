package com.swftcoin.infrastructure.blockchain.model;

import lombok.Data;

@Data
public class EthTransactionModel extends BaseChainModel {

    private String trxId;

    public EthTransactionModel(BaseChainModel model, String trxId) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.trxId = trxId;
    }
}
