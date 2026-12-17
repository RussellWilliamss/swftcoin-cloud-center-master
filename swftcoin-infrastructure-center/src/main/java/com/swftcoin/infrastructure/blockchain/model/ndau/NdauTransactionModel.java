/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.model.ndau;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * @ClassName:EosBlockModel
 * @Description:
 * @author: Boris
 */
public class NdauTransactionModel extends BaseChainModel {
    /**
     * 交易哈希
     */
    private String txId;

    public NdauTransactionModel(String serialNo, String timeStamp, String channelNo, String sign, String txId) {
        super(serialNo, timeStamp, channelNo, sign);
        this.txId = txId;
    }

    public NdauTransactionModel(BaseChainModel model, String txId) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.txId = txId;
    }

    public NdauTransactionModel() {
        super();
    }

    public String getTxId() {
        return txId;
    }

    public void setTxId(String txId) {
        this.txId = txId;
    }
}
