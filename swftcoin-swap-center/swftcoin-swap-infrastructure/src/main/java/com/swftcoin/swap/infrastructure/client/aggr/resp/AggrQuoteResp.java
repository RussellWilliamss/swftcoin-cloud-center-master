package com.swftcoin.swap.infrastructure.client.aggr.resp;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.io.Serializable;

@Data
public class AggrQuoteResp implements Serializable {
    private String fromTokenAmount;
    private Integer fromTokenDecimal;
    private String toTokenAmount;
    private Integer toTokenDecimal;
    private String dex;
    private String fee;
    private String feeToken;
    private String contractAddress;
    private String amountOutMin;
    private String logoUrl;
    private String dexStatus;
    private String depositMin;
    private String depositMax;
    private String chainFee;
    private String fromAmount;
    private String toAmount;
    private JSONObject crossDetails;


}
