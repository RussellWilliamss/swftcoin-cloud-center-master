package com.swftcoin.swap.api.vo.path;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GetListVO implements Serializable {

    private Long total = Long.parseLong("0");

    private List<Info> lists = new ArrayList<>();

    private List<Collection> collections = new ArrayList<>();


    public GetListVO(long total, List<Info> lists) {
        this.setTotal(total);
        this.setLists(lists == null ? new ArrayList<>() : lists);
    }

    public GetListVO() {
    }

    public GetListVO(long total, List<Info> lists, List<Collection> collectionlist) {
        this.setTotal(total);
        this.setLists(lists == null ? new ArrayList<>() : lists);
        this.setCollections(collectionlist == null ? new ArrayList<>() : collectionlist);
    }

    public static class Collection {
        @ApiModelProperty(value = "分类 id", required = true)
        private String collectionId;
        @ApiModelProperty(value = "图片", required = true)
        private String imageUrl;
        @ApiModelProperty(value = "名称", required = true)
        private String name;

        @Override
        public String toString() {
            return "Collection{" +
                    "collectionId='" + collectionId + '\'' +
                    ", imageUrl='" + imageUrl + '\'' +
                    ", name='" + name + '\'' +
                    '}';
        }

        public String getCollectionId() {
            return collectionId;
        }

        public void setCollectionId(String collectionId) {
            this.collectionId = collectionId;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class Info {
        @ApiModelProperty(value = "合约地址", required = true)
        private String contractAddress;
        @ApiModelProperty(value = "价格", required = true)
        private String currentPrice;
        @ApiModelProperty(value = "id", required = true)
        private String id;
        @ApiModelProperty(value = "图片", required = true)
        private String imageUrl;
        private Integer isSupportAny;
        @ApiModelProperty(value = "主网", required = true)
        private String mainnet;
        @ApiModelProperty(value = "nft名称", required = true)
        private String name;
        @ApiModelProperty(value = "拥有者地址", required = true)
        private String ownerAddress;
        @ApiModelProperty(value = "支付地址", required = true)
        private String paymentContract;
        @ApiModelProperty(value = "精度", required = true)
        private String paymentDecimals;
        @ApiModelProperty(value = "币种名称", required = true)
        private String paymentTokenName;
        @ApiModelProperty(value = "支付币种图片", required = true)
        private String paymentUrl;
        @ApiModelProperty(value = "平台 id", required = true)
        private String platformId;
        @ApiModelProperty(value = "tokenId", required = true)
        private String tokenId;
        @ApiModelProperty(value = "平台 url", required = true)
        private String platformUrl;
        @ApiModelProperty(value = "nftIndex", required = true)
        private String index;

        @Override
        public String toString() {
            return "Info{" +
                    "contractAddress='" + contractAddress + '\'' +
                    ", currentPrice='" + currentPrice + '\'' +
                    ", id='" + id + '\'' +
                    ", imageUrl='" + imageUrl + '\'' +
                    ", isSupportAny=" + isSupportAny +
                    ", mainnet='" + mainnet + '\'' +
                    ", name='" + name + '\'' +
                    ", ownerAddress='" + ownerAddress + '\'' +
                    ", paymentContract='" + paymentContract + '\'' +
                    ", paymentDecimals='" + paymentDecimals + '\'' +
                    ", paymentTokenName='" + paymentTokenName + '\'' +
                    ", paymentUrl='" + paymentUrl + '\'' +
                    ", platformId='" + platformId + '\'' +
                    ", tokenId='" + tokenId + '\'' +
                    ", platformUrl='" + platformUrl + '\'' +
                    '}';
        }

        public String getPlatformUrl() {
            return platformUrl;
        }

        public void setPlatformUrl(String platformUrl) {
            this.platformUrl = platformUrl;
        }

        public String getContractAddress() {
            return contractAddress;
        }

        public void setContractAddress(String contractAddress) {
            this.contractAddress = contractAddress;
        }

        public String getCurrentPrice() {
            return currentPrice;
        }

        public void setCurrentPrice(String currentPrice) {
            this.currentPrice = currentPrice;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public Integer getIsSupportAny() {
            return isSupportAny;
        }

        public void setIsSupportAny(Integer isSupportAny) {
            this.isSupportAny = isSupportAny;
        }

        public String getMainnet() {
            return mainnet;
        }

        public void setMainnet(String mainnet) {
            this.mainnet = mainnet;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getOwnerAddress() {
            return ownerAddress;
        }

        public void setOwnerAddress(String ownerAddress) {
            this.ownerAddress = ownerAddress;
        }

        public String getPaymentContract() {
            return paymentContract;
        }

        public void setPaymentContract(String paymentContract) {
            this.paymentContract = paymentContract;
        }

        public String getPaymentDecimals() {
            return paymentDecimals;
        }

        public void setPaymentDecimals(String paymentDecimals) {
            this.paymentDecimals = paymentDecimals;
        }

        public String getPaymentTokenName() {
            return paymentTokenName;
        }

        public void setPaymentTokenName(String paymentTokenName) {
            this.paymentTokenName = paymentTokenName;
        }

        public String getPaymentUrl() {
            return paymentUrl;
        }

        public void setPaymentUrl(String paymentUrl) {
            this.paymentUrl = paymentUrl;
        }

        public String getPlatformId() {
            return platformId;
        }

        public void setPlatformId(String platformId) {
            this.platformId = platformId;
        }

        public String getTokenId() {
            return tokenId;
        }

        public void setTokenId(String tokenId) {
            this.tokenId = tokenId;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<Info> getLists() {
        return lists;
    }

    public void setLists(List<Info> lists) {
        this.lists = lists;
    }

    @Override
    public String toString() {
        return "GetListVO{" +
                "total=" + total +
                ", lists=" + lists +
                ", collections=" + collections +
                '}';
    }

    public List<Collection> getCollections() {
        return collections;
    }

    public void setCollections(List<Collection> collections) {
        this.collections = collections;
    }
}
