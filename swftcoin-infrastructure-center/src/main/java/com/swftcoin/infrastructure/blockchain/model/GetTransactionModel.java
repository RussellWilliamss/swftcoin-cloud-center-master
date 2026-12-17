package com.swftcoin.infrastructure.blockchain.model;

public class GetTransactionModel extends BaseChainModel {

    private String orderId;

    public GetTransactionModel(BaseChainModel model, String orderId) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}