package com.swftcoin.infrastructure.blockchain.model.btc;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * Btc发币实体
 * @ClassName:EthSendCoinModel
 * @Description:
 * @author: admin
 *
 */
public class BtcSendCoinOfflineModel extends BaseChainModel {


    /**
     * 打币金额
     */
    private String amount;

    /**
     * 目标地址
     */
    private String targetAddress;

    // CNET、CKUSD所用
    private String sourceAddress;

    /**
     * 离线签名的币种
     */
    private String label;
    private String gasFee;
    private String env;
    private String memo;
    private String account;

    public BtcSendCoinOfflineModel(BaseChainModel model, String walletId, String amount, String targetAddress, String label, String gasFee, String env, String memo, String account) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.amount = amount;
        this.targetAddress = targetAddress;
        this.sourceAddress = walletId;
        this.label = label;
        this.gasFee = gasFee;
        this.env = env;
        this.memo = memo;
        this.account = account;
    }
    public BtcSendCoinOfflineModel(String serialNo, String timeStamp, String channelNo, String sign, String walletId,
                                   String amount, String targetAddress, String label, String gasFee, String env, String memo) {
        super(serialNo, timeStamp, channelNo, sign);
        this.amount = amount;
        this.targetAddress = targetAddress;
        this.sourceAddress = walletId;
        this.label = label;
        this.gasFee = gasFee;
        this.env = env;
        this.memo = memo;
    }

    public BtcSendCoinOfflineModel() {
        super();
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
    public String getSourceAddress() {
        return sourceAddress;
    }
    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getGasFee() {
        return gasFee;
    }

    public void setGasFee(String gasFee) {
        this.gasFee = gasFee;
    }

    public String getEnv() {
        return env;
    }

    public void setEnv(String env) {
        this.env = env;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}
