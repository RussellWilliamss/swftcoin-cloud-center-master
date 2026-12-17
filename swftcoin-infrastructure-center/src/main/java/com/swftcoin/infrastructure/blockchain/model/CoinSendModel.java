package com.swftcoin.infrastructure.blockchain.model;

public class CoinSendModel extends BaseChainModel {

    public String sourceAddress;
    private String targetAddress;
    private String amount;
    private String label;

    private String coinCode;
    private String contractAddress;
    private String precision;
    private String isAllTransfer;

    public CoinSendModel(BaseChainModel model, String sourceAddress, String targetAddress, String amount, String label, TokenContractModel contractModel) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.label = label;
        this.coinCode = contractModel.getCoinCode();
        this.contractAddress = contractModel.getContractAddress();
        this.precision = contractModel.getPrecision();
    }
    
    public CoinSendModel(BaseChainModel model, String sourceAddress, String targetAddress, String amount, String label) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.label = label;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public String getIsAllTransfer() {
        return isAllTransfer;
    }

    public void setIsAllTransfer(String isAllTransfer) {
        this.isAllTransfer = isAllTransfer;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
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

    public CoinSendModel() {
        super();
    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public CoinSendModel setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
        return this;
    }

    public String getTargetAddress() {
        return targetAddress;
    }

    public CoinSendModel setTargetAddress(String targetAddress) {
        this.targetAddress = targetAddress;
        return this;
    }

    public String getAmount() {
        return amount;
    }

    public CoinSendModel setAmount(String amount) {
        this.amount = amount;
        return this;
    }

    public String getLabel() {
        return label;
    }

    public CoinSendModel setLabel(String label) {
        this.label = label;
        return this;
    }
}
