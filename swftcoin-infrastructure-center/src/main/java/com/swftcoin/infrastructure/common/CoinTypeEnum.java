package com.swftcoin.infrastructure.common;

public enum CoinTypeEnum {

    SOL("SOL", "SOL系列"),
    DEFAULT("", "");

    private final String value;

    private final String desc;


    public String getValue() {
        return value;
    }

    public String getDesc() {
        return desc;
    }

    CoinTypeEnum(String value, String desc) {
        this.value = value;
        this.desc = desc;
    }
}
