package com.swftcoin.swap.infrastructure.client.path.resp;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class QueryNftItemResp implements Serializable {


    private List<Assets> assets ;

    private String total;


    @Data
    public static class Assets {
        private String id;
        private String name;
        private String platformId;
        private String collectionId;

        private String contractAddress;
        private String tokenId;
        private String currentPrice;
        private String paymentContract;
        private Integer paymentDecimals;
        private String paymentUrl;
        private String ownerAddress;
        private String imageUrl;
        private String mainnet;
        private String index;

        public Long getLongPlatformId() {
            return Long.parseLong(platformId);
        }

        public Long getLongCollectionId() {
            return Long.parseLong(collectionId);
        }

        public Long getLongId() {
            return Long.parseLong(id);
        }
    }


    public QueryNftItemResp(List<Assets> list, String total) {
        this.assets = list;
        this.total = total;
    }


    public QueryNftItemResp() {
    }
}
