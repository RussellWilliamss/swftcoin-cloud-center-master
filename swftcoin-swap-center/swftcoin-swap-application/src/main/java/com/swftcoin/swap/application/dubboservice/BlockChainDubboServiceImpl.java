package com.swftcoin.swap.application.dubboservice;

import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.service.BlockChainDubboService;
import com.swftcoin.swap.infrastructure.utils.AccountUtils;
import com.swftcoin.swap.infrastructure.utils.BlockChainUtils;
import com.swftcoin.swap.infrastructure.utils.CopyData;
import com.swftcoin.swap.infrastructure.utils.VerifyUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@DubboService(timeout = 30000, version = "1.0.0", retries = 0, interfaceClass = BlockChainDubboService.class)
public class BlockChainDubboServiceImpl implements BlockChainDubboService {


    @Override
    public String getCoinCodeBalance(String coinCode, String addr) throws InterruptedException {
        BusinessException.thorwExceptionIfEmpty(coinCode, addr);
        return BlockChainUtils.getCoinCodeBalance(coinCode, addr);
    }
    @Override
    public String getTransaction(String coinCode, String trxId) throws InterruptedException {
        BusinessException.thorwExceptionIfEmpty(coinCode, trxId);
        return BlockChainUtils.getTransaction(coinCode, trxId);
    }

    @Override
    public String getTransactionReceipt(String coinCode, String trxId) throws InterruptedException {
        BusinessException.thorwExceptionIfEmpty(coinCode, trxId);
        return BlockChainUtils.getTransactionReceipt(coinCode, trxId);
    }

    @Override
    public String getBlockByHeight(String coinCode, String height) throws InterruptedException {
        BusinessException.thorwExceptionIfEmpty(coinCode, height);
        return BlockChainUtils.getBlockByHeight(coinCode, height);
    }

    @Override
    public String formatBaseAccountMethodName(String coinName) {
        BusinessException.thorwExceptionIfEmpty(coinName);
        return BlockChainUtils.formatBaseAccountMethodName(coinName);
    }

    @Override
    public String getExplore(String coinName) {
        return CopyData.getExplore(coinName);
    }

    @Override
    public String sendCoinByAddress(String coinCode, String addressOrAcctId, String label, String targetAddr, String amount, String isAllTransfer) throws Exception {
        BusinessException.thorwExceptionIfEmpty(coinCode, addressOrAcctId, label, targetAddr, amount);

        return BlockChainUtils.sendCoinByAddress(coinCode, addressOrAcctId, label, targetAddr, amount, isAllTransfer);
    }

    @Override
    public int getCoinCodeConfirmNum(String coinCode, String txId) {
        BusinessException.thorwExceptionIfEmpty(coinCode, txId);
        return BlockChainUtils.getCoinCodeConfirmNum(coinCode, txId);
    }

    @Override
    public Map<String, String> getDrawBaseAddr(String coinCode) {
        BusinessException.thorwExceptionIfEmpty(coinCode);

        return AccountUtils.getDrawBaseAddr(coinCode);
    }

    @Override
    public boolean verifyAddressByCode(String address, String coinCode) throws Exception {
        return VerifyUtils.verifyAddressByCode(address, coinCode);
    }

    @Override
    public String getHashByOrderId(String orderId) throws Exception {
        return BlockChainUtils.getHashByOrderId(orderId);
    }

    @Override
    public String getAddressCode(String coinCode, String address) throws Exception {
        return BlockChainUtils.getHashByOrderId(address);
    }

    @Override
    public String getTransactionInfo(String coinCode, String txId){
        BusinessException.thorwExceptionIfEmpty(coinCode, txId);
        return BlockChainUtils.getTransactionInfo(coinCode, txId);
    }


}
