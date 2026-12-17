package com.swftcoin.swap.api.vo.swap;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import java.io.Serializable;

public class QueryWalletAddressVO implements Serializable {

    private JSONObject info;

    public QueryWalletAddressVO(String info) {
        this.info = JSON.parseObject(info);
    }

    public JSONObject getInfo() {
        return info;
    }

    public void setInfo(JSONObject info) {
        this.info = info;
    }

    @Override
    public String toString() {
        return "QueryWalletAddressVO{" +
                "info=" + info +
                '}';
    }
}
