package com.swftcoin.swap.api.vo.petty;

import java.io.Serializable;

public class PettyCoinRateVo implements Serializable {
    private String instantRate;
    private String depositMin;
    private String depositMax;
    private String bridgeFee;
    private String chainFee;
    private String arrivalTime;
    private String contractAddress;

    public String getInstantRate() {
        return instantRate;
    }

    public void setInstantRate(String instantRate) {
        this.instantRate = instantRate;
    }

    public String getDepositMin() {
        return depositMin;
    }

    public void setDepositMin(String depositMin) {
        this.depositMin = depositMin;
    }

    public String getDepositMax() {
        return depositMax;
    }

    public void setDepositMax(String depositMax) {
        this.depositMax = depositMax;
    }

    public String getBridgeFee() {
        return bridgeFee;
    }

    public void setBridgeFee(String bridgeFee) {
        this.bridgeFee = bridgeFee;
    }

    public String getChainFee() {
        return chainFee;
    }

    public void setChainFee(String chainFee) {
        this.chainFee = chainFee;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }
}
