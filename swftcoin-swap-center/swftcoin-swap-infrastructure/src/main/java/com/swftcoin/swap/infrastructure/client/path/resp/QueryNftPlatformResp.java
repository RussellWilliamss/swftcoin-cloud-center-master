package com.swftcoin.swap.infrastructure.client.path.resp;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class QueryNftPlatformResp implements Serializable {

    private List<Assets> assets ;

    private String total;


    @Data
    public static class Assets {
        private String id;
        private String name;
        private String imageUrl;
        private Integer itemNum;
        private String type;
        private String isSupportAny;

        public Long getLongId() {
            return Long.parseLong(id);
        }
    }


    public QueryNftPlatformResp(List<Assets> list, String total) {
        this.assets = list;
        this.total = total;
    }


    public QueryNftPlatformResp() {
    }
}
