package com.swftcoin.db.dao.coinList;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CoinListPO implements Serializable {
    private Long id;

    private String coinAllCode;

    private String coinCode;

    private String coinName;

    private String coinImageUrl;

    private String isOnline;

    private String isCharge;

    private String isWithdraw;

    private String isTransfer;

    private String isAvailable;

    private String isSupportAdvanced;

    private String isRevert;

    private String isStable;

    private String isDefi;

    private String isNft;

    private String isGamefi;

    private String isBsc;

    private String isHeco;

    private String isDot;

    private String isCoinbase;

    private String mainNetwork;

    private String contact;

    private String nftContact;

    private String contractCode;

    private Integer coinDecimal;

    private Integer coinVersion;

    private Float score;

    private String drawTips;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private String isSupportFio;

    private String depositMin;

    private String isRedPacket;

    private String isPay;

    private String chainId;

    private String addressSeries;

    public String getIsNft() {
        return isNft == null ? "" : isNft;
    }
}