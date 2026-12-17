package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;

public class QueryUsdtRateVo implements Serializable {
    private String depositCoinCode;
    private String depositCoinAmt;
    private String rate;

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

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    @Override
    public String toString() {
        return "QueryUsdtRateVo{" +
                "depositCoinCode='" + depositCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", rate='" + rate + '\'' +
                '}';
    }
}
