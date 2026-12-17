/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.model.ndau;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

public class NdauSendModel extends BaseChainModel {

    public String sourceAddress;
    private String targetAddress;
    private String amount;
    private String label;

    public NdauSendModel(BaseChainModel model, String sourceAddress, String label, String targetAddress,
            String amount) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.label = label;
    }

    public NdauSendModel(String serialNo, String timeStamp, String channelNo, String sign, String sourceAddress,
            String label, String targetAddress, String amount) {
        super(serialNo, timeStamp, channelNo, sign);
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.label = label;
    }

    public NdauSendModel() {
    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTargetAddress() {
        return targetAddress;
    }

    public void setTargetAddress(String targetAddress) {
        this.targetAddress = targetAddress;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
