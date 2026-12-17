package com.swftcoin.infrastructure.blockchain.model.mobi;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * 
 * @ClassName:MobiusSendCoinModel
 * @Description:
 * @author: Boris
 *
 */
public class MobiusSendCoinModel extends BaseChainModel {

    /**
     * 源
     */
    public String sourceAccountId;

    /**
     * 目标
     */
    private String targetAccountId;

    /**
     * 金额
     */
    private String amount;

    /**
     * 标签
     */
    private String label;
    /**
     * 币种
     */
    private String currency;
    // memo类型
    private String memoType;
    // memoContent
    private String memoContent;

    private String targetAddress;

    public MobiusSendCoinModel() {
        super();
    }

    public MobiusSendCoinModel(String serialNo, String timeStamp, String channelNo, String sign,
                               String sourceAccountId, String targetAccountId, String amount, String label, String currency,
                               String memoType, String memoContent) {
        super(serialNo, timeStamp, channelNo, sign);
        this.sourceAccountId = sourceAccountId;
        this.targetAccountId = targetAccountId;
        this.amount = amount;
        this.label = label;
        this.currency = currency;
        this.memoType = memoType;
        this.memoContent = memoContent;
    }

    public MobiusSendCoinModel(BaseChainModel model,
                               String sourceAccountId, String targetAccountId, String amount, String label, String currency,
                               String memoType, String memoContent) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAccountId = sourceAccountId;
        this.targetAccountId = targetAccountId;
        this.targetAddress = targetAccountId;
        this.amount = amount;
        this.label = label;
        this.currency = currency;
        this.memoType = memoType;
        this.memoContent = memoContent;
    }

    public String getTargetAddress() {
        return targetAddress;
    }

    public void setTargetAddress(String targetAddress) {
        this.targetAddress = targetAddress;
    }

    public String getMemoType() {
        return memoType;
    }

    public void setMemoType(String memoType) {
        this.memoType = memoType;
    }

    public String getMemoContent() {
        return memoContent;
    }

    public void setMemoContent(String memoContent) {
        this.memoContent = memoContent;
    }

    public String getSourceAccountId() {
        return sourceAccountId;
    }

    public void setSourceAccountId(String sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public String getTargetAccountId() {
        return targetAccountId;
    }

    public void setTargetAccountId(String targetAccountId) {
        this.targetAccountId = targetAccountId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
