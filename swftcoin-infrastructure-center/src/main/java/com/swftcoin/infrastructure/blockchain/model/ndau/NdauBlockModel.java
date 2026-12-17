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
public class NdauBlockModel extends BaseChainModel {
    /**
     * 区块数
     */
    private String blockNumber;

    public NdauBlockModel(String serialNo, String timeStamp, String channelNo, String sign, String blockNumber) {
        super(serialNo, timeStamp, channelNo, sign);
        this.blockNumber = blockNumber;
    }

    public NdauBlockModel(BaseChainModel model, String blockNumber) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.blockNumber = blockNumber;
    }

    public NdauBlockModel() {
        super();
    }

    public String getBlockNumber() {
        return blockNumber;
    }

    public void setBlockNumber(String blockNumber) {
        this.blockNumber = blockNumber;
    }
}
