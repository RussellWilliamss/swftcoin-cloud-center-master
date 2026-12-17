package com.swftcoin.swap.api.service;

public interface CheckIsKycDubboService {

    public  Boolean checkIsKYC(String equipmentNo,
                               String destinationAddr,
                               String code,
                               String sourceFlag,
                               String refundAddr,
                               String depositCoinCode,
                               String depositCoinAmt,
                               String receiveCoinCode);

}
