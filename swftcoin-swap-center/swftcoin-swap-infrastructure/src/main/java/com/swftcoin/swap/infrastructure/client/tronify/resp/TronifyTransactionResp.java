package com.swftcoin.swap.infrastructure.client.tronify.resp;

import lombok.Data;

import java.io.Serializable;

@Data
//@Builder
public class TronifyTransactionResp implements Serializable {

    private String sender;
    private String receiver;
    private String contractAddress;
    private String amount;
    private String nonce;
    private String status;

    public TronifyTransactionResp() {
    }

    public TronifyTransactionResp(String sender, String receiver, String contractAddress, String amount, String nonce, String status) {
        this.sender = sender;
        this.receiver = receiver;
        this.contractAddress = contractAddress;
        this.amount = amount;
        this.nonce = nonce;
        this.status = status;
    }
}
