package com.swftcoin.swap.api.service;

import java.util.Map;

public interface BlockChainDubboService {

    public String getCoinCodeBalance(String coinCode, String addr) throws InterruptedException;
    public String getTransaction(String coinCode, String trxId) throws InterruptedException;
    public String getTransactionReceipt(String coinCode, String trxId) throws InterruptedException;
    public String getBlockByHeight(String coinCode, String height) throws InterruptedException;

    public String formatBaseAccountMethodName(String coinName);

    public String getExplore(String coinName);

    public String sendCoinByAddress(String coinCode, String addressOrAcctId, String label, String targetAddr, String amount, String isAllTransfer) throws Exception;

    public int getCoinCodeConfirmNum(String coinCode, String txId);

    public Map<String, String> getDrawBaseAddr(String coinCode);

    public boolean verifyAddressByCode(String address, String coinCode) throws Exception;

    public String getHashByOrderId(String orderId) throws Exception;

    public String getAddressCode(String coinCode, String address) throws Exception;

    public String getTransactionInfo(String coinCode, String txId) throws Exception;

}
