package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;

public class QueryBRC20Req  extends BaseReqModel {
    private String address;
    private String ticker;

    @Override
    public String toString() {
        return "QueryBRC20Req{" +
                "address='" + address + '\'' +
                ", ticker='" + ticker + '\'' +
                '}';
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }
}
