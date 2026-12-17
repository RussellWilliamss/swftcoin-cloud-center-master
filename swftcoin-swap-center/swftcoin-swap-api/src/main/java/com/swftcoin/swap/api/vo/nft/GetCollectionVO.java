package com.swftcoin.swap.api.vo.nft;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class GetCollectionVO {

    private JSONArray data;

    public static GetCollectionVO build(JSONArray data) {
        GetCollectionVO vo = new GetCollectionVO();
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
