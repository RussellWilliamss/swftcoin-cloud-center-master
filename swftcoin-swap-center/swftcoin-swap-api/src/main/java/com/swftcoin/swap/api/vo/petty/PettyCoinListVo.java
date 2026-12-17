package com.swftcoin.swap.api.vo.petty;

import java.io.Serializable;

public class PettyCoinListVo implements Serializable {
    private String symbol;
    private String coinCode;
    private String mainNetwork;
    private String contact;
    private String coinDecimal;

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getMainNetwork() {
        return mainNetwork;
    }

    public void setMainNetwork(String mainNetwork) {
        this.mainNetwork = mainNetwork;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getCoinDecimal() {
        return coinDecimal;
    }

    public void setCoinDecimal(String coinDecimal) {
        this.coinDecimal = coinDecimal;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}
