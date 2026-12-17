package com.swftcoin.swap.infrastructure.client.path.resp;


import lombok.Data;

@Data
public class BlurPreInfoResp {



    private String message;
    private String walletAddress;
    private String expiresOn;
    private String hmac;

}
