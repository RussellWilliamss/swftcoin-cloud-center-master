package com.swftcoin.infrastructure.blockchain.model.yoyo;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

public class YoyoSendModel extends BaseChainModel {
    public String sourceAddress;
    private String targetAddress;
    private String amount;
    private String memo;
    private String label;

    public YoyoSendModel(BaseChainModel model, String sourceAddress, String targetAddress, String amount, String memo) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.memo = memo;
    }

    public YoyoSendModel(String serialNo, String timeStamp, String channelNo, String sign, String sourceAddress, String targetAddress, String amount, String memo) {
        super(serialNo, timeStamp, channelNo, sign);
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.memo = memo;
    }

    public YoyoSendModel() {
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

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
