package com.swftcoin.db.dao.tronRent;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
public class TronRentPO implements Serializable {
    private Long id;

    private String orderId;

    private String fromAddress;

    private String pledgeAddress;

    private String pledgeDay;

    private String pledgeHour;

    private String pledgeMinute;

    private String source;

    private String orderType;

    private String orderPrice;

    private Integer pledgeNum;

    private Integer pledgeBandwidthNum;

    private String bandwidthTrxNum;

    private String pledgeTrxNum;

    private String coinCode;

    private String coinAmt;

    private String extraTrxNum;

    private String transferCostTrx;

    private String transferFirstHash;

    private String trnasferSecondHash;

    private String feeAmt;

    private String feeRate;

    private String platformAddr;

    private String fromHash;

    private String status;

    private Date beginPledgeTime;

    private Date createTime;

    private Date updateTime;

    private Integer salePledgeNum;

    private Integer freezePledgeNum;

    private Integer refundNum;

    private String refundTrxNum;

    private String refundHash;

    private String refundRate;

    private String tradeType;

    private String invitationCode;

    private String ipAddress;

    private String port;

    private String region;

    private String remark;

    private String equipmentNo;

    private String checkHashStatus;

    private String pledgeInfo;

    private Boolean isDapp;

    private Integer fluctuation;

    private String botSource;

    private String signData;

}