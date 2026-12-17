package com.swftcoin.swap.domain.model.nft;

import cn.hutool.core.util.ObjectUtil;

public enum NftTypeEmun {
    collection("collection","Y"),
    platform("platform","Y");

    private final String code;

    private final String value;



    NftTypeEmun(String code,String value) {
        this.code = code;
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public String getCode() {
        return code;
    }


    public static NftTypeEmun getEnumByMsg(String type){
        if(ObjectUtil.isEmpty(type)){
            return null;
        }

        for (NftTypeEmun value : values()) {
            if(value.getCode().equalsIgnoreCase(type)){
                return value;
            }
        }
        return null;
    }
}
