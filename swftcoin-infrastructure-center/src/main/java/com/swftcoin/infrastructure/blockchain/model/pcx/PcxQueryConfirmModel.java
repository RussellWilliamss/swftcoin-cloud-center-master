package com.swftcoin.infrastructure.blockchain.model.pcx;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

public class PcxQueryConfirmModel extends BaseChainModel {

    private String trxId;

    public PcxQueryConfirmModel(String serialNo, String timeStamp, String channelNo, String sign, String trxId) {
        super(serialNo, timeStamp, channelNo, sign);
        this.trxId = trxId;
    }
    public PcxQueryConfirmModel(BaseChainModel model, String trxId) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.trxId = trxId;
    }

    public PcxQueryConfirmModel() {
        super();
    }

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }
}
