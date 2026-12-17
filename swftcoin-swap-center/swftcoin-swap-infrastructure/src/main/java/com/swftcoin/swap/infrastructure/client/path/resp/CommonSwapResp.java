package com.swftcoin.swap.infrastructure.client.path.resp;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class CommonSwapResp implements Serializable {
    private String from;
    private String to;
    private String value;
    private String gas;
    private String gasPrice;
    private String data;
    private TransferData transferData;
    //针对 swft 渠道
    private String orderId;


    @Data
    @Builder
    public static class TransferData{
        private String fromAddress;
        private String fromTokenAddress;
        private String fromTokenAmount;
        private Long fromChainId;
        private Long toChainId;
        private Long timestamp;

    }


}
