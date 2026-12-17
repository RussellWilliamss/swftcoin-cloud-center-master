package com.swftcoin.db.dao.pettyCoinOrder;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
public class PettyCoinOrderPO implements Serializable {
    private Long id;

    private String orderId;

    private String fromAmount;

    private String fromCoinCode;

    private String toAmount;

    private String toCoinCode;

    private String status;

    private String source;

    private String operator;

    private Date createTime;

    private Date updateTime;

    private String fromHash;

    private String toHash;

    private String fromAddress;

    private String toAddress;

    private String refundAddress;

    private String refundCoinAmt;

    private String refundHash;


    private String expectReceiveCoinAmt;
    private String failedReason;

    private String ipAddress;
    private String port;
    private String region;
    private String remark;
    private String chainFee;
    private String refundReason;
    private String model;

    private Date completeTime;

    private Date sendTime;
    private String bridgeFee;
    private String instantRate;
    private String platformSource;

}