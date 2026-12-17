package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;


public class NoGasSwapVO implements Serializable {
    private String orderId;
    private String transactionHash;


    public NoGasSwapVO(String orderId, String transactionHash) {
        this.orderId = orderId;
        this.transactionHash = transactionHash;

    }

    @Override
    public String toString() {
        return "NoGasSwapVO{" +
                "orderId='" + orderId + '\'' +
                ", transactionHash='" + transactionHash + '\'' +
                '}';
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
