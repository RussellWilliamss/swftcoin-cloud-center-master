package com.swftcoin.swap.api.vo.path;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

public class GetOwnedAssetsVO implements Serializable {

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

    }
}
