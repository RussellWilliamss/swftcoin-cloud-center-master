package com.swftcoin.infrastructure.blockchain.model;

public class CreateFreezeSendModel extends BaseChainModel {
    public String size;
    public String sourceAddress;
    private String targetAddress;
    private String amount;
    private String label;

    private String coinCode;
    private String contractAddress;
    private String precision;

    public CreateFreezeSendModel(BaseChainModel model, String sourceAddress, String targetAddress, String amount, String label, TokenContractModel contractModel,String size) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.amount = amount;
        this.label = label;
        this.size = size;
        this.coinCode = contractModel.getCoinCode();
        this.contractAddress = contractModel.getContractAddress();
        this.precision = contractModel.getPrecision();
    }
    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
