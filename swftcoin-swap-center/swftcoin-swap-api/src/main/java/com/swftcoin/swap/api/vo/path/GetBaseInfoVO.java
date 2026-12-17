package com.swftcoin.swap.api.vo.path;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

public class GetBaseInfoVO implements Serializable {

    private Long total = Long.parseLong("0");

    private List<Info> lists;

    public GetBaseInfoVO(long total, List<Info> lists) {
        this.total = total;
        this.lists = lists;
    }

    public GetBaseInfoVO() {
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }


    public static class Info {
        @ApiModelProperty(value = "合约地址")
        private String contractAddress;
        @ApiModelProperty(value = "id")
        private String id;
        @ApiModelProperty(value = "图片")
        private String imageUrl;
        @ApiModelProperty(value = "该分类的NFT数量", required = true)
        private String itemNum;
        @ApiModelProperty(value = "平台或分类名", required = true)
        private String name;
        @ApiModelProperty(value = "类型", required = true)
        private String type;


        public String getContractAddress() {
            return contractAddress;
        }

        public void setContractAddress(String contractAddress) {
            this.contractAddress = contractAddress;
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

        public String getItemNum() {
            return itemNum;
        }

        public void setItemNum(String itemNum) {
            this.itemNum = itemNum;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        @Override
        public String toString() {
            return "Info{" +
                    "contractAddress='" + contractAddress + '\'' +
                    ", id='" + id + '\'' +
                    ", imageUrl='" + imageUrl + '\'' +
                    ", itemNum='" + itemNum + '\'' +
                    ", name='" + name + '\'' +
                    ", type='" + type + '\'' +
                    '}';
        }
    }

    public List<Info> getLists() {
        return lists;
    }

    public void setLists(List<Info> lists) {
        this.lists = lists;
    }

    @Override
    public String toString() {
        return "GetBaseInfoVO{" +
                "total=" + total +
                ", lists=" + lists +
                '}';
    }
}
