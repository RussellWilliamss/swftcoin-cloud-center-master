package com.swftcoin.swap.infrastructure.client.aggr.req;

import com.alibaba.fastjson.JSONObject;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class AggrSwapReq implements Serializable {


    private String equipmentNo;
    private String sourceFlag;
    private String fromTokenAddress;
    private String fromTokenChain;
    private String toTokenAddress;
    private String toTokenChain;
    private String fromTokenAmount;
    private String fromAddress;
    private String toAddress;
    private String amountOutMin;
    private String slippage;
    private String dex;
    private String relateOrderId;
    private JSONObject crossDetails;


}
