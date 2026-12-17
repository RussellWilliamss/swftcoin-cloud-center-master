package com.swftcoin.swap.infrastructure.client.path.resp;

import com.alibaba.fastjson.JSONArray;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class MultiQuoteResp implements Serializable {
    private String fromTokenAmount;
    private Integer fromTokenDecimal;
    private String toTokenAmount;
    private Integer toTokenDecimal;
    private String dex;
    private JSONArray path;
    private String fee;
    private String feeToken;
    private String contractAddress;
    private String amountOutMin;
    private String logoUrl;
    private String dexStatus;
    private Integer estimatedTime;
    private String depositMin;
    private String depositMax;
    private String chainFee;
    private String fromAmountOutMin;
    private String receiveTokenAmount;
    //冗余字段
    private String userAmt;
    private String slippageFee;
    private String slippage;
}
