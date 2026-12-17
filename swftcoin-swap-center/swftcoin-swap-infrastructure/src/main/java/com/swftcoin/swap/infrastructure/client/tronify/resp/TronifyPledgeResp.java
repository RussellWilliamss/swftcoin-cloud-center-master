package com.swftcoin.swap.infrastructure.client.tronify.resp;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.io.Serializable;

@Data
public class TronifyPledgeResp implements Serializable {

    private String tronRouterAddress;
    private String functionName;
    private JSONObject options;
    private JSONArray parameter;
    private String fromAddress;
    private String to;

}
