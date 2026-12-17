package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.nacos.common.utils.UuidUtils;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.api.request.nft.QuoteReq;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.nft.NftCoinQuoteDO;
import com.swftcoin.swap.domain.model.nft.NftEthQuoteDO;
import com.swftcoin.swap.domain.model.nft.NftSlippageQuoteDO;
import com.swftcoin.swap.domain.repository.ScatterOrderRepository;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.MultiQuoteReq;
import com.swftcoin.swap.infrastructure.client.path.resp.MultiQuoteResp;
import com.swftcoin.swap.infrastructure.client.path.resp.OrderDetailResp;
import com.swftcoin.swap.infrastructure.utils.CoinBalanceUtils;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.List;

@Service
public class NftDomainService {


    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private CoinListMapper coinListMapper;
    @Autowired
    private PathClient pathClient;



    public NftCoinQuoteDO converDepositAmt(String depositCoinCode, NftEthQuoteDO nftEthQuoteDO) {
        //根据汇率计算预计的存币数量
        String expecUserTokenAmt = calculateUserAmt(nftEthQuoteDO.getBaseCoinCode(), nftEthQuoteDO.getOriginalPrice(), depositCoinCode);

        //根据path询价接口再次计算存币数量
        NftSlippageQuoteDO nftSlippageQuoteDO = calculateSlippage(depositCoinCode, expecUserTokenAmt, nftEthQuoteDO.getBaseCoinCode(), nftEthQuoteDO.getOriginalPrice());

        //根据价格计算折合旷工费的数量
        String userTokenGasAmt = CoinBalanceUtils.transferCoinBalance(nftEthQuoteDO.getBaseCoinCode(), depositCoinCode, nftEthQuoteDO.getGaseFee());

        //交易手续费
        String transactionFee = getTransactionFee(nftSlippageQuoteDO.getAmt());
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(transactionFee), ResponseErrorCodeEnum.SYSTEM_PROCESSING_EXCEPTION);

        return NftCoinQuoteDO.build(
                userTokenGasAmt,
                transactionFee,
                nftSlippageQuoteDO.getAmt(),
                depositCoinCode,
                nftEthQuoteDO.getBaseCoinCode(),
                nftEthQuoteDO.getOriginalPrice()
                );
    }

    private NftSlippageQuoteDO calculateSlippage(String depositCoinCode, String expecUserTokenAmt, String baseCoinCode, String baseAmt) {
        String[] slippageList = swapApplicationUtils.getNftSlippage().split(",");

        CoinListPO userCoinCodeListPO = coinListMapper.selectByCoinCode(depositCoinCode);
        CoinListPO baseCoinCodeListPO = coinListMapper.selectByCoinCode(baseCoinCode);

        for (String slippage : slippageList) {
            String slippageNum = NumberValidationUtils.add("1", slippage, Constants.NUMBER_6);
            String userTokenAmt = NumberValidationUtils.multiply(expecUserTokenAmt, slippageNum, Constants.NUMBER_6);

            //改用 path 兑换渠道
            MultiQuoteReq req = new MultiQuoteReq();
            req.setFromTokenAddress(userCoinCodeListPO.getNftContact());
            String decimal = NumberValidationUtils.pow(10, userCoinCodeListPO.getCoinDecimal());
            req.setFromTokenAmount(NumberValidationUtils.multiply(userTokenAmt, decimal,  Constants.NUMBER_6));
            req.setFromTokenChain(this.convertSupportChain(userCoinCodeListPO.getMainNetwork()));
            req.setToTokenAddress(baseCoinCodeListPO.getNftContact());
            req.setToTokenChain(this.convertSupportChain(baseCoinCodeListPO.getMainNetwork()));
            req.setEquipmentNo(UuidUtils.generateUuid());
            req.setSource("anyCoinNft");
            List<MultiQuoteResp> multiQuoteResps = pathClient.multiQuote(req);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(multiQuoteResps), ResponseErrorCodeEnum.CODE50010);

            MultiQuoteResp resp = null;
            for (MultiQuoteResp multiQuoteResp : multiQuoteResps) {
//                if(multiQuoteResp.getDex().equals("Aggregator") && !swapApplicationUtils.getNftOpenAggr()){
//                    continue;
//                }
                if(!multiQuoteResp.getDex().equals("Bridgers") && !multiQuoteResp.getDex().equals("SWFT")){
                    continue;
                }

                if(ObjectUtil.isEmpty(multiQuoteResp.getDepositMin())
                        && ObjectUtil.isEmpty(multiQuoteResp.getDepositMax())){
                    resp = multiQuoteResp;
                    break;
                }else {
//                    if(!isCheckAmt){
//                        resp = multiQuoteResp;
//                        break;
//                    }
                    if(NumberValidationUtils.compare(userTokenAmt, multiQuoteResp.getDepositMin()) >= 0
                            && NumberValidationUtils.compare(userTokenAmt, multiQuoteResp.getDepositMax()) <= 0){
                        resp = multiQuoteResp;
                        break;
                    }
                }
            }

            if(!ObjectUtil.isEmpty(resp)
                    && !ObjectUtil.isEmpty(resp.getToTokenAmount())
                    && NumberValidationUtils.compare(resp.getToTokenAmount(), baseAmt) >= 0){

                return NftSlippageQuoteDO.build(
                        userTokenAmt,
                        slippage,
                        expecUserTokenAmt,
                        baseCoinCode,
                        baseAmt
                );
            }
        }

        throw new BusinessException(
                ResponseErrorCodeEnum.CODE50009.getCode(),
                ResponseErrorCodeEnum.CODE50009.getMsg()
                        .replace("${baseCoinCode}", baseCoinCode)
                        .replace("${chain}", baseCoinCodeListPO.getMainNetwork())

        );
    }

    private String convertSupportChain(String mainNetwork) {
        if(mainNetwork.equals("TRX")){
            mainNetwork = "TRON";
        }
        return mainNetwork;
    }

    private String calculateUserAmt(String baseCoinCode, String baseAmt, String depositCoinCode) {
        //基本币对用户币种的汇率
        String baseedisVal = RateUtils.getNewRate(
                new CoinDO(baseCoinCode).getTransferCoinCode(),
                new CoinDO(depositCoinCode).getTransferCoinCode()
        );
        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(baseedisVal),
                        ResponseErrorCodeEnum.CODE50007.getCode(),
                        ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", baseCoinCode)
                );
        JSONObject swftcDepth = JSON.parseObject(baseedisVal).getJSONObject("depth");
        BusinessException.thorwExceptionIfTrue(
                ObjectUtil.isEmpty(swftcDepth) || CollectionUtils.isEmpty(swftcDepth.getJSONArray("5")),
                ResponseErrorCodeEnum.CODE50007.getCode(),
                ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", baseCoinCode)
        );
        String baseCoinRate = swftcDepth.getJSONArray("5").getString(1);
        String depositAmt = NumberValidationUtils.multiply(baseAmt, baseCoinRate, Constants.NUMBER_6);


        //用户对基本币币种的汇率
        String baseedisValRevers = RateUtils.getNewRate(
                new CoinDO(depositCoinCode).getTransferCoinCode(),
                new CoinDO(baseCoinCode).getTransferCoinCode()
        );

        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(baseedisValRevers),
                        ResponseErrorCodeEnum.CODE50007.getCode(),
                        ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", baseCoinCode)
                );
        JSONObject swftcDepthRevers = JSON.parseObject(baseedisValRevers).getJSONObject("depth");
        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(swftcDepthRevers) || CollectionUtils.isEmpty(swftcDepthRevers.getJSONArray("5")),
                        ResponseErrorCodeEnum.CODE50007.getCode(),
                        ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", baseCoinCode)
                );
        String baseCoinRateRevers = swftcDepthRevers.getJSONArray("5").getString(1);
        String baseCoinAmtRevers = NumberValidationUtils.multiply(depositAmt, baseCoinRateRevers, Constants.NUMBER_6);

        String multiply = NumberValidationUtils.multiply(baseAmt, depositAmt, Constants.NUMBER_6);
        String expecUserTokenAmt = NumberValidationUtils.divide(multiply, baseCoinAmtRevers, Constants.NUMBER_6);
        return expecUserTokenAmt;
    }

    public NftEthQuoteDO converEthAmt(OrderDetailResp orderDetailResp) {


        //获取兑换nft的 GasLimit
        String swapGasLimit = this.getGasLimit(orderDetailResp.getBaseCoinCode());
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(swapGasLimit), ResponseErrorCodeEnum.SYSTEM_PROCESSING_EXCEPTION);

        //需要我们给用户发 nft, 所以得额外上浮gas
        String sendNftGasLimit = this.getExtraGasLimit(orderDetailResp.getBaseCoinCode());

        //计算gas fee
        String gaseFee = getChainFee(orderDetailResp.getBaseCoinCode(),
                NumberValidationUtils.add(swapGasLimit, sendNftGasLimit, Constants.SYS_DECIMAL_NUMBER_18));
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(gaseFee), ResponseErrorCodeEnum.SYSTEM_PROCESSING_EXCEPTION);

        //交易手续费
        String transactionFee = getTransactionFee(orderDetailResp.getPriceInfo().getConvertPrice());
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(transactionFee), ResponseErrorCodeEnum.SYSTEM_PROCESSING_EXCEPTION);

        return NftEthQuoteDO.build(
                swapGasLimit,
                sendNftGasLimit,
                gaseFee,
                orderDetailResp.getBaseCoinCode(),
                orderDetailResp.getPriceInfo().getConvertPrice(),
                transactionFee);
    }

    private String getTransactionFee(String amt) {
        String nftFeeRate = swapApplicationUtils.getNftFeeRate();

        return NumberValidationUtils.multiply(nftFeeRate, amt, Constants.SYS_DECIMAL_NUMBER_6);
    }

    private String getChainFee(String baseCoinCode, String gasLimit) {
        String gasPrice = getGasPrice(baseCoinCode);
        String chanFee = NumberValidationUtils.divide(
                NumberValidationUtils.multiply(gasPrice, gasLimit, Constants.SYS_DECIMAL_NUMBER_12),
                NumberValidationUtils.pow("10", 18),
                Constants.SYS_DECIMAL_NUMBER_12
        );
        return chanFee;
    }

    private String getGasPrice(String baseCoinCode) {
        return  redisUtil.get(baseCoinCode + "_GAS_PRICE");
    }

    private String getExtraGasLimit(String baseCoinCode) {
        String extraGasLimit = redisUtil.get(baseCoinCode + "_EXTRA_721_GAS_LIMIT");
        if(ObjectUtil.isEmpty(extraGasLimit)){
            extraGasLimit = "100000";
        }
        return extraGasLimit;
    }

    private String getGasLimit(String baseCoinCode) {
        return redisUtil.get(baseCoinCode + "_721_GAS_LIMIT");
    }
}
