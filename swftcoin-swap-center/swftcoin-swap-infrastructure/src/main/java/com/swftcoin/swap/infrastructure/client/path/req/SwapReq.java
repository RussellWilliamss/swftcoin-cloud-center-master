package com.swftcoin.swap.infrastructure.client.path.req;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletPO;
import lombok.Data;

import java.io.Serializable;

@Data
public class SwapReq implements Serializable {

    private String equipmentNo;
    private String nftId;
    private String orderSide;
    private String platformId;
    private String userAddr;
    private JSONObject txInfo;

}
