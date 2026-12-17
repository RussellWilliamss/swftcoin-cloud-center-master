package com.swftcoin.infrastructure.blockchain.model.xrp;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.model.TokenContractModel;

/**
 * @ClassName:EosIOSendModel
 * @Description:
 * @author: Boris
 */
public class XrpSendModel extends BaseChainModel {
    public String sourceAddress;
    private String targetAddress;
    private String amount;
    private String memo;
    private String label;
    private String contractAddress;
    private String currency;

    public XrpSendModel(BaseChainModel model, String sourceAddress, String targetAddress, String amount,
                          String memo, TokenContractModel contractModel) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.memo = memo;
        this.contractAddress = contractModel.getContractAddress();
        this.currency = contractModel.getContractCode();
    }

    public XrpSendModel(String serialNo, String timeStamp, String channelNo, String sign, String sourceAddress, String targetAddress, String amount, String memo) {
        super(serialNo, timeStamp, channelNo, sign);
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.memo = memo;

    }

    public XrpSendModel() {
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

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
