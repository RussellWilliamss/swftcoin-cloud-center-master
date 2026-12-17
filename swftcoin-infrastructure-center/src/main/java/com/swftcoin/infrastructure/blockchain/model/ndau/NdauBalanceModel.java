/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.model.ndau;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

public class NdauBalanceModel extends BaseChainModel {

    /**
     * 获取余额的地址
     */
    private String address;

    public NdauBalanceModel(BaseChainModel model, String address) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.address = address;
    }

    public NdauBalanceModel(String serialNo, String timeStamp, String channelNo, String sign, String address) {
        super(serialNo, timeStamp, channelNo, sign);
        this.address = address;
    }

    public NdauBalanceModel() {
        super();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
