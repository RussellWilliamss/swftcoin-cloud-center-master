package com.swftcoin.swap.infrastructure.client.path.resp;

import com.alibaba.fastjson.JSONObject;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class QueryNftCollectionsResp implements Serializable {

    private List<Assets> assets ;

    private String total;


    @Data
    public static class Assets {
        private String id;
        private String name;
        private String contractAddress;
        private String imageUrl;
        private Integer itemNum;
        private String type;

    }

    public QueryNftCollectionsResp(List<Assets> list, String total) {
        this.assets = list;
        this.total = total;
    }


    public QueryNftCollectionsResp() {
    }
}
