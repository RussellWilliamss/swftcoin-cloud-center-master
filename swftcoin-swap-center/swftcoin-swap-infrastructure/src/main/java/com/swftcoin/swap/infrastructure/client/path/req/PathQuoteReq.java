package com.swftcoin.swap.infrastructure.client.path.req;

import com.swftcoin.swap.api.request.path.QuoteReq;
import lombok.Data;

@Data
public class PathQuoteReq {


    private String nftId;
    private String platformId;
    private String orderSide;
    private String fromTokenAddress;
    private String fromTokenChain;
    private String fromAddress;
    private String tokenId;
    private String paymentContract;
    private String index;
    private String mainnet;


    public static PathQuoteReq build(QuoteReq req) {
        PathQuoteReq pathQuoteReq = new PathQuoteReq();
        pathQuoteReq.setNftId(req.getNftId());
        pathQuoteReq.setOrderSide(req.getOrderSide());
        pathQuoteReq.setFromAddress(req.getFromAddress());
        pathQuoteReq.setPlatformId(req.getPlatformId());
        pathQuoteReq.setTokenId(req.getTokenId());
        pathQuoteReq.setFromTokenChain(req.getFromTokenChain());
        pathQuoteReq.setFromTokenAddress(req.getFromTokenAddress());
        pathQuoteReq.setPaymentContract(req.getPaymentContract());
        pathQuoteReq.setIndex(req.getNftIndex());
        pathQuoteReq.setMainnet(req.getNftMainnet());
        return pathQuoteReq;
    }

}
