package com.swftcoin.infrastructure.blockchain.model.pcx;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

public class PcxValidateModel extends BaseChainModel {

    private String address;

    public PcxValidateModel(String serialNo, String timeStamp, String channelNo, String sign, String address) {
        super(serialNo, timeStamp, channelNo, sign);
        this.address = address;
    }

    public PcxValidateModel(BaseChainModel model, String address) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.address = address;
    }

    public PcxValidateModel() {
        super();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
