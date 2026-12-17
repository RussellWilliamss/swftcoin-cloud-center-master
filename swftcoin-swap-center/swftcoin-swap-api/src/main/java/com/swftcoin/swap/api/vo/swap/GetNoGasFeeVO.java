package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;


public class GetNoGasFeeVO implements Serializable {
    private String orderId;
    private String depositGasFeeAmt;
    private String depositCoinCode;
    private String gasFee;
    private String gasCode;


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDepositGasFeeAmt() {
        return depositGasFeeAmt;
    }

    public void setDepositGasFeeAmt(String depositGasFeeAmt) {
        this.depositGasFeeAmt = depositGasFeeAmt;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getGasFee() {
        return gasFee;
    }

    public void setGasFee(String gasFee) {
        this.gasFee = gasFee;
    }

    public String getGasCode() {
        return gasCode;
    }

    public void setGasCode(String gasCode) {
        this.gasCode = gasCode;
    }

    @Override
    public String toString() {
        return "GetNoGasFeeVO{" +
                "orderId='" + orderId + '\'' +
                ", depositGasFeeAmt='" + depositGasFeeAmt + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", gasFee='" + gasFee + '\'' +
                ", gasCode='" + gasCode + '\'' +
                '}';
    }
}
