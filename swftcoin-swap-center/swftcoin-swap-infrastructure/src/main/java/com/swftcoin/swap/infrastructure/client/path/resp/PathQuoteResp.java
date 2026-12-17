package com.swftcoin.swap.infrastructure.client.path.resp;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import lombok.Data;

@Data
public class PathQuoteResp {

    private String fromTokenAmount;
    private String fromTokenDecimal;
    private String toTokenAmount;
    private String toTokenDecimal;
    private String dex;
    private JSONArray path;
    private String fee;
    private String feeToken;
    private String logoUrl;
    private String platformId;
    private JSONObject paymentInfo;
    private Boolean buyWithOrigin;
    private JSONObject txInfo;
    private String baseCoinCode;
    private String userCoinAmt;
    private String baseCoinAmt;
    private String baseCoinChain;
    private String feeRate;
    private String feeAmt;
    private String chainFeeAmt;
    private String mainCoinCode;
    private String baseCoinCodeAddress;
    private String amountOutMin;
    private Boolean supportAnyV2;
    private String slippageFee;
    private String slippage;


}
