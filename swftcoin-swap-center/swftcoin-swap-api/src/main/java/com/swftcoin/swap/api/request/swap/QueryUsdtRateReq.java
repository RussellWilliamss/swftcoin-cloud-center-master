package com.swftcoin.swap.api.request.swap;

public class QueryUsdtRateReq {

    private String depositCoinCode;
    private String depositCoinAmt;
    private String sourceFlag;

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag;
    }

    @Override
    public String toString() {
        return "QueryUsdtRateReq{" +
                "depositCoinCode='" + depositCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", sourceFlag='" + sourceFlag + '\'' +
                '}';
    }
}
