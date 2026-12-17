package com.swftcoin.swap.infrastructure.client.path.resp;

import com.alibaba.fastjson.JSONObject;
import com.google.gson.JsonObject;
import lombok.Data;

import java.util.List;

@Data
public class PathGetOwnedAssetsResp {

    private List<Assets> assets;

    @Data
    public static class Assets {
        private String tokenId;
        private String contractAddr;
        private String name;
        private String imageUrl;
        private String canSell;
        private String platformId;
        private String mainnet;
        private String index;
        private JSONObject paymentInfo;

    }


}
