package com.swftcoin.swap.infrastructure.client.tronify.resp;

import lombok.Data;

import java.io.Serializable;

@Data
//@Builder
public class NulsTransactionResp implements Serializable {

    private String from;
    private String to;
    private String transferFrom;
    private String transferTo;
    private String baseGas;
    private String decimals;
    private String baseFree;

    public NulsTransactionResp() {
    }

    public NulsTransactionResp(String from, String to, String transferFrom, String transferTo, String baseGas, String decimals, String baseFree) {
        this.from = from;
        this.to = to;
        this.transferFrom = transferFrom;
        this.transferTo = transferTo;
        this.baseGas = baseGas;
        this.decimals = decimals;
        this.baseFree = baseFree;
    }
}
