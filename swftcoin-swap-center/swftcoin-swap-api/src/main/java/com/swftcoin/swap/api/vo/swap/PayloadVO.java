package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;

public class PayloadVO implements Serializable {

    private String info;

    public PayloadVO(String info) {
        this.info = info;
    }


    public PayloadVO() {
    }

    @Override
    public String toString() {
        return "PayloadVO{" +
                "info='" + info + '\'' +
                '}';
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
