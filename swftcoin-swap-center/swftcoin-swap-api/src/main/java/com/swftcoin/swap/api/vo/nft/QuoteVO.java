package com.swftcoin.swap.api.vo.nft;

import com.alibaba.fastjson.JSONArray;

public class QuoteVO {

    private String gaseFee;
    private String transactionFee;
    private String depositCoinCode;
    private String depositAmt;

    public static QuoteVO build(String gaseFee,
                                String transactionFee,
                                String baseCoinCode,
                                String price) {

        QuoteVO quoteVO = new QuoteVO();
        quoteVO.setGaseFee(gaseFee);
        quoteVO.setTransactionFee(transactionFee);
        quoteVO.setDepositCoinCode(baseCoinCode);
        quoteVO.setDepositAmt(price);
        return quoteVO;
    }


    public String getGaseFee() {
        return gaseFee;
    }

    public void setGaseFee(String gaseFee) {
        this.gaseFee = gaseFee;
    }

    public String getTransactionFee() {
        return transactionFee;
    }

    public void setTransactionFee(String transactionFee) {
        this.transactionFee = transactionFee;
    }



    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getDepositAmt() {
        return depositAmt;
    }

    public void setDepositAmt(String depositAmt) {
        this.depositAmt = depositAmt;
    }
}
