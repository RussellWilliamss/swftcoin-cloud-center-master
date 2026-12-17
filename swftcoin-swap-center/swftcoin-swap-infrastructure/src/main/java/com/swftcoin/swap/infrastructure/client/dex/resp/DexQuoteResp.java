package com.swftcoin.swap.infrastructure.client.dex.resp;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.io.Serializable;

@Data
public class DexQuoteResp implements Serializable {
    private String fromTokenAmount;
    private Integer fromTokenDecimal;
    private String toTokenAmount;
    private Integer toTokenDecimal;
    private String dex;
    private String fee;
    private String feeToken;
    private String contractAddress;
    private String fromAmount;


}
