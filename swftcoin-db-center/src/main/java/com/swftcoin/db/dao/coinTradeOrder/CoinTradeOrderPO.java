package com.swftcoin.db.dao.coinTradeOrder;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
public class CoinTradeOrderPO implements Serializable {
    private Long id;

    private String userNo;

    private String orderId;

    private String type;

    private String tradePair;

    private String price;

    private String totalAmount;

    private String successAmount;

    private String totalTradeAmount;

    private String successTradeAmount;

    private String tradeFee;

    private String tradeDetails;

    private String feeDetails;

    private String status;

    private String ip;

    private Date createTime;

    private Date updateTime;

    public CoinTradeOrderPO(String userNo, String orderId, String type, String tradePair, String price,
            String totalAmount, String successAmount, String totalTradeAmount, String successTradeAmount,
            String tradeFee, String tradeDetails, String feeDetails, String status, String ip, Date createTime,
            Date updateTime) {
        this.userNo = userNo;
        this.orderId = orderId;
        this.type = type;
        this.tradePair = tradePair;
        this.price = price;
        this.totalAmount = totalAmount;
        this.successAmount = successAmount;
        this.totalTradeAmount = totalTradeAmount;
        this.successTradeAmount = successTradeAmount;
        this.tradeFee = tradeFee;
        this.tradeDetails = tradeDetails;
        this.feeDetails = feeDetails;
        this.status = status;
        this.ip = ip;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
}