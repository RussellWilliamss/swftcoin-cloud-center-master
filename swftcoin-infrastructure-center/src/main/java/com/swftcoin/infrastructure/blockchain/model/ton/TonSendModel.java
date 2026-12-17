package com.swftcoin.infrastructure.blockchain.model.ton;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.model.TokenContractModel;

/**
 * @ClassName:TonSendModel
 * @Description:
 * @author:
 */
public class TonSendModel extends BaseChainModel {
    public String sourceAccountId;
    private String targetAccountId;
    private String amount;
    private String memo;
    private String label;

    private String currency;
    private String contractAddress;
    private String precision;

    public TonSendModel(BaseChainModel model, String sourceAccountId, String targetAccountId, String amount, String memo, TokenContractModel contractModel) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAccountId = sourceAccountId;
        this.targetAccountId = targetAccountId;
        this.amount = amount;
        this.memo = memo;
        this.currency = contractModel.getCoinCode();
        this.contractAddress = contractModel.getContractAddress();
        this.precision = contractModel.getPrecision();
    }

    public TonSendModel(String serialNo, String timeStamp, String channelNo, String sign, String sourceAccountId, String targetAccountId, String amount, String memo) {
        super(serialNo, timeStamp, channelNo, sign);
        this.sourceAccountId = sourceAccountId;
        this.targetAccountId = targetAccountId;
        this.amount = amount;
        this.memo = memo;
    }

    public TonSendModel() {
    }


    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public String getPrecision() {
        return precision;
    }

    public void setPrecision(String precision) {
        this.precision = precision;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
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
