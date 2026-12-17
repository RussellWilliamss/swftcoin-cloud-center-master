package com.swftcoin.db.dao.pettyInternalBrigerRecord;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class PettyInternalBrigerRecordPO implements Serializable {
    private Long id;

    private String fromCoin;

    private String toCoin;

    private String amount;

    private String fromChain;

    private String toChain;

    private String fromAddress;

    private String toAddress;

    private String fromHash;

    private String toHash;

    private String status;

    private String remark;

    private Date createTime;

    private Date updateTime;



}