package com.swftcoin.db.dao.defiExchangeRecord;

import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DefiExchangeRecordPO implements Serializable {
    private Long id;

    private String orderId;

    private String fromTokenAddress;

    private String toTokenAddress;

    private String fromTokenAmount;

    private String fromTokenAmountEx;

    private String toTokenAmount;

    private String toTokenAmountWd;

    private String fromAddress;

    private String toAddress;

    private String slippage;

    private String fromChain;

    private String toChain;

    private String hash;

    private String dexName;

    private String crosschainInfos;


    private String status;


    private Date createTime;


    private Date updateTime;

    private String tokenId;

    private int isNft;

    private String source;

    private String orderType;

    private String fromTokenUrl;

    private String toTokenUrl;

    private String fromTokenSymbol;


    private String toTokenSymbol;


    private String ip;

    private String port;

    private String platformSource;

    private String swapUsdtAmt;

    private String isNoGas;


}