package com.swftcoin.infrastructure.blockchain.model.usdt;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * usdt发币实体
 * @ClassName:EthSendCoinModel
 * @Description:
 * @author: admin
 *
 */
public class UsdtSendCoinModel extends BaseChainModel {



    /**
     * 打币金额
     */
    private String amount;

    /**
     * 发币地址
     */
    private String sourceAddress;

    /**
     * 目标地址
     */
    private String targetAddress;

    /**
     * 离线签名的币种
     */
    private String label;

    public UsdtSendCoinModel(BaseChainModel model, String amount, String sourceAddress, String targetAddress) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.amount = amount;
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
    }
    
    public UsdtSendCoinModel(String serialNo, String timeStamp, String channelNo, String sign, String amount, String sourceAddress, String targetAddress) {
        super(serialNo, timeStamp, channelNo, sign);
        this.amount = amount;
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
    }

    public UsdtSendCoinModel() {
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
}
