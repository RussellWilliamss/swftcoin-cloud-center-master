package com.swftcoin.infrastructure.blockchain.model.btc;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

public class BtcBalanceModel extends BaseChainModel {

    /**
     * 获取余额时的地址
     */
    private String address;

    public BtcBalanceModel(String serialNo, String timeStamp, String channelNo, String sign, String address) {
        super(serialNo, timeStamp, channelNo, sign);
        this.address = address;
    }
    public BtcBalanceModel(BaseChainModel model, String address) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.address = address;
    }
    public BtcBalanceModel() {
        super();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
