package com.swftcoin.db.dao.sswapExchangeRecord;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@NoArgsConstructor
public class SswapExchangeRecordPO implements Serializable {
    private Long id;

    private String orderId;

    private String fromAmount;

    private String fromCoinCode;

    private String toAmount;

    private String toCoinCode;

    private String status;

    private String source;

    private String hash;

    private String toHash;

    private String fromAddress;

    private String toAddress;

    private String fromTokenAddress;

    private String toTokenAddress;

    private String fromTokenAmount;


    private String toTokenAmount;


    private Date createTime;


    private Date updateTime;

    private String slippage;

    private String fromChain;

    private String toChain;

    private String dexName;

    private String crosschainInfos;

    private String fromData;

    private String equipmentNo;


    private String refundCoinAmt;


    private String refund_hash;

    private String fromDecimals;

    private String toDecimals;

    private Date finishTime;
    private String rawData;
    private Date pushTime;
    private String expectReceiveCoinAmt;
    private String partialSuccess;
    private String failedReason;
    private String dealReceiveCoinAmt;
    private String swapUsdtAmt;
    private String ipAddress;
    private String port;
    private String depositCoinFeeRate;
    private String feeUsdtAmt;
    private String chainFee;
    private String platformSource;
    private String thirdFeeRate;
    private String statisticsLevel;
    private String feeDetails;


}