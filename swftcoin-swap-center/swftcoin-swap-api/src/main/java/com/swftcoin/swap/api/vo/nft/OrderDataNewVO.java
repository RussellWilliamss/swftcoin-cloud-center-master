package com.swftcoin.swap.api.vo.nft;

import com.alibaba.fastjson.JSONArray;

public class OrderDataNewVO {

    private JSONArray data;

    public static OrderDataNewVO build(JSONArray data) {
        OrderDataNewVO vo = new OrderDataNewVO();
        vo.setData(data);
        return vo;
    }


    public JSONArray getData() {
        return data;
    }

    public void setData(JSONArray data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "GetCollectionVO{" +
                "data=" + data +
                '}';
    }
}
