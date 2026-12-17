package com.swftcoin.infrastructure.blockchain.model.btc;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * Btc发币实体
 * @ClassName:EthSendCoinModel
 * @Description:
 * @author: admin
 *
 */
public class BtcSendCoinModel extends BaseChainModel {

    /**
     * 打币时的钱包id
     */
    private String walletId;
    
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

    public BtcSendCoinModel(BaseChainModel model, String walletId, String amount, String targetAddress) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.walletId = walletId;
        this.amount = amount;
        this.targetAddress = targetAddress;
        this.sourceAddress = walletId;
    }
    public BtcSendCoinModel(String serialNo, String timeStamp, String channelNo, String sign, String walletId,
                            String amount, String targetAddress) {
        super(serialNo, timeStamp, channelNo, sign);
        this.walletId = walletId;
        this.amount = amount;
        this.targetAddress = targetAddress;
        this.sourceAddress = walletId;
    }

    public BtcSendCoinModel() {
        super();
    }

    public String getWalletId() {
        return walletId;
    }

    public void setWalletId(String walletId) {
        this.walletId = walletId;
        this.sourceAddress = walletId;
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
}
