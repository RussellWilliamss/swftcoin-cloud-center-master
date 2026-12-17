package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.nacos.common.utils.UuidUtils;
import com.swftcoin.db.dao.baseWallet.BaseWalletMapper;
import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletMapper;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletPO;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoMapper;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfo2VO;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfoVO;
import com.swftcoin.swap.api.vo.swap.QuoteVO;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.MarketInfoDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.infrastructure.client.aggr.AggrClient;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrQuoteReq;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrQuoteResp;
import com.swftcoin.swap.infrastructure.client.dex.DexClient;
import com.swftcoin.swap.infrastructure.client.dex.req.EstimateGasTransferReq;
import com.swftcoin.swap.infrastructure.client.dex.resp.EstimateGasTransferResp;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.CommonSwapReq;
import com.swftcoin.swap.infrastructure.client.path.req.MultiQuoteReq;
import com.swftcoin.swap.infrastructure.client.path.resp.CommonSwapResp;
import com.swftcoin.swap.infrastructure.client.path.resp.MultiQuoteResp;
import com.swftcoin.swap.infrastructure.client.path.resp.PathQuoteResp;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.*;

@Slf4j
@Service
public class MarketInfoDomainService {

    @Autowired
    private RedisUtil redisUtil;


    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private PathClient pathClient;


    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private NftBaseWalletMapper nftBaseWalletMapper;

    @Autowired
    private ApplicationUtils applicationUtils;


    @Autowired
    private BaseWalletMapper baseWalletMapper;

    @Autowired
    private UserAssetsInfoMapper userAssetsInfoMapper;

    @Autowired
    private DexClient dexClient;

    @Autowired
    private AggrClient aggrClient;



    public QueryBaseInfoVO buildMarketInfo(MarketInfoDO marketInfoDO, OrderDO orderDO, String walletAddress, String origin) {
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(marketInfoDO), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        CoinListPO depositCoinListPO = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        CoinListPO receiveCoinListPO = coinListMapper.selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());


        QueryBaseInfoVO vo = new QueryBaseInfoVO();
        vo.setInstantRate(marketInfoDO.getInstantRate());
        vo.setDepositMin(marketInfoDO.getDepositMin());
        vo.setDepositMax(marketInfoDO.getDepositMax());
        vo.setMinerFee(marketInfoDO.getMinerFee());
        vo.setReceiveCoinFee(marketInfoDO.getReceiveCoinFee());
        vo.setChainFee(marketInfoDO.getChainFee());
        vo.setDepositCoinFeeRate(marketInfoDO.getDepositCoinFeeRate());
        CoinDO coinDO = orderDO.getReceiveCoinCode();
        String configCode = Constants.BURN_COIN_RATE + coinDO.getCoinCode();
        String configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (!orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)
                && !StringUtils.isEmpty(configVal)) {
            vo.setBurnRate(configVal);
        }
        //手续费减半
        if(!orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)
                && new AddressDO(walletAddress).hasEnoughSwftcCoin(origin)){
            vo.setDepositCoinFeeRate(NumberValidationUtils.divide(vo.getDepositCoinFeeRate(), "2", Constants.NUMBER_6));
            vo.setIsDiscount(Constants.FLAG_Y);
        }

        vo.setEstimatedTime("3");
        if(!ObjectUtil.isEmpty(orderDO.getDepositCoinAmt())){
            if (NumberValidationUtils.compare(orderDO.getDepositCoinAmt(),"10000") <= 0){
                vo.setEstimatedTime("1");
            } else if (NumberValidationUtils.compare(orderDO.getDepositCoinAmt(), "50000") <= 0){
                vo.setEstimatedTime("2");
            }
        }
        if (!StringUtils.isEmpty(orderDO.getReceiveCoinCode().getTransferCoinCode())) {
            String arbitrageCoins = redisUtil.get(RedisKeyContants.arbitrage_support_coins);
            List<String> arbitrageCoinList = new ArrayList<>(Arrays.asList(arbitrageCoins.split(",")));
            if (arbitrageCoinList.contains(orderDO.getReceiveCoinCode().getTransferCoinCode().toLowerCase())) {
                vo.setIsDex("Y");
            }
        }


        //是否开启frontCallData模式
        String enableFrontCallData = DataUtils.getConfig(Constants.ENABLE_FRONT_CALL_DATA);
        String v3Coins = redisUtil.get("v3_coins") == null ? "": redisUtil.get("v3_coins");
        List<String> coins = new ArrayList<>(Arrays.asList(v3Coins.split(",")));
        if(!ObjectUtil.isEmpty(enableFrontCallData)
                && enableFrontCallData.equalsIgnoreCase(Constants.FLAG_Y)
                && coins.contains(ExchangeUtils.transferCoinCode(orderDO.getDepositCoinCode().getCoinCode()).toLowerCase())){

            String depositCoinAmt = orderDO.getDepositCoinAmt();
            if(!ObjectUtil.isEmpty(depositCoinAmt)){
//                String depositMin = redisUtil.hget("coinRange" + orderDO.getDepositCoinCode().getCoinCode(), "depositMin");
//                depositCoinAmt = depositMin == null ? "10" : depositMin;
                String decimal = NumberValidationUtils.pow(10, depositCoinListPO.getCoinDecimal());
                String fromTokenAmount = NumberValidationUtils.multiply(depositCoinAmt, decimal, Constants.NUMBER_6);

                CoinListPO usdtListPO = coinListMapper.selectByCoinCode(Constants.COIN_CODE_USDT_BSC);
                String toTokenAddress = usdtListPO.getNftContact();
                String toTokenChain = usdtListPO.getMainNetwork();
                if(depositCoinListPO.getMainNetwork().equalsIgnoreCase(usdtListPO.getMainNetwork())){
                    usdtListPO = coinListMapper.selectByCoinCode(Constants.COIN_CODE_USDT_MATIC);
                    toTokenAddress = usdtListPO.getNftContact();
                    toTokenChain = usdtListPO.getMainNetwork();
                }
                AggrQuoteResp quote = aggrClient.quote(AggrQuoteReq.builder()
                        .equipmentNo(orderDO.getUserDO().getEquipmentNo())
                        .sourceFlag(orderDO.getSourceFlag())
                        .fromTokenAddress(depositCoinListPO.getNftContact())
                        .fromTokenChain(depositCoinListPO.getMainNetwork())
                        .toTokenAddress(toTokenAddress)
                        .toTokenChain(toTokenChain)
                        .fromTokenAmount(fromTokenAmount)
                        .build()
                );

                if(!ObjectUtil.isEmpty(quote) && !ObjectUtil.isEmpty(quote.getAmountOutMin())){
                    vo.setSupportFrontCallData(true);
                }
            }
        }

        //是否开启免 gas 兑换
        String enable = DataUtils.getConfig(Constants.ENABLE_NO_GAS);
        vo.setIsSupport(!"N".equals(depositCoinListPO.getIsSupportAdvanced()) && !"N".equals(receiveCoinListPO.getIsSupportAdvanced()));

        String notBeSource = DataUtils.getConfig(Constants.NOT_BE_SOURCE_COIN);
        List notBeSourceList = Arrays.asList(notBeSource.split(","));

        if (notBeSourceList.contains(depositCoinListPO.getCoinCode())){
            vo.setIsSupport(false);
        }

        if (Constants.COIN_CODE_BTC.equals(orderDO.getDepositCoinCode().getCoinCode())) {
            boolean flag = false;
            String memoFlag = DataUtils.getConfig(Constants.BTC_MEMO_FLAG);
            if (!StringUtils.isEmpty(memoFlag) && memoFlag.equals("Y")) {
                List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.BTC_SOURCE_FLAG).split(",")));
                for (String s : domainName) {
                    if ((!StringUtils.isEmpty(origin) && origin.endsWith(s)) || (!StringUtils.isEmpty(orderDO.getSourceFlag()) && s.equals(orderDO.getSourceFlag()))) {
                        flag = true;
                        break;
                    }
                }
            } else {
                flag = true;
            }
            if (!flag) {
                vo.setIsSupport(false);
            }
        }

        List<String> testCode = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.TEST_COIN_CODES).split(",")));
        if (testCode.contains(orderDO.getDepositCoinCode().getCoinCode()) || testCode.contains(orderDO.getReceiveCoinCode().getCoinCode())) {
            if (!"coinTest".equals(orderDO.getSourceFlag())) {
                vo.setIsSupport(false);
            }
        }

        // 计算兑换误差
        if (!StringUtils.isEmpty(orderDO.getDepositCoinAmt())) {
            List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.EXCHANGE_DIFFERENCE_FLAG).split(",")));
            for (String s : domainName) {
                if ((!StringUtils.isEmpty(origin) && origin.endsWith(s)) || (!StringUtils.isEmpty(orderDO.getSourceFlag()) && s.equals(orderDO.getSourceFlag()))) {
                    OrderDO orderDO1 = new OrderDO();
                    BeanUtils.copyProperties(orderDO, orderDO1);
                    orderDO1.setDepositCoinCode(orderDO.getReceiveCoinCode());
                    orderDO1.setReceiveCoinCode(orderDO.getDepositCoinCode());
                    orderDO1.setDepositCoinAmt(
                            NumberValidationUtils.subtract(
                                    NumberValidationUtils.multiply(marketInfoDO.getInstantRateOriginal(), orderDO.getDepositCoinAmt(), 8),
                                    DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + orderDO.getReceiveCoinCode().getCoinCode()), 8));

                    MarketInfoDO marketInfo = new MarketInfoDO(orderDO1, "");
                    String multiply = NumberValidationUtils.subtract(
                            NumberValidationUtils.multiply(marketInfo.getInstantRateOriginal(), orderDO1.getDepositCoinAmt(), 8),
                            DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + orderDO1.getReceiveCoinCode().getCoinCode()), 8);

                    String divide = NumberValidationUtils.divide(NumberValidationUtils.subtract(orderDO.getDepositCoinAmt(), multiply, 8), orderDO.getDepositCoinAmt(), 8);
                    vo.setDifference(divide);
                    break;
                }
            }
        }


        vo.setInstantRateOriginal(marketInfoDO.getInstantRateOriginal());
        List<String> noGasMainNetList = Arrays.asList(applicationUtils.getNoGasMainNet().split(","));
        if(!ObjectUtil.isEmpty(enable)
                && enable.equalsIgnoreCase(Constants.FLAG_Y)
                && !ObjectUtil.isEmpty(depositCoinListPO)
                && !ObjectUtil.isEmpty(depositCoinListPO.getNftContact())
                && !depositCoinListPO.getNftContact().equalsIgnoreCase("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee")
                && noGasMainNetList.contains(depositCoinListPO.getMainNetwork())){

            vo.setSupportNoGas(true);
            try {
                if(!ObjectUtil.isEmpty(orderDO.getDepositCoinAmt())){
                    CoinListExtPO params = new CoinListExtPO();
                    params.setMainNetwork(depositCoinListPO.getMainNetwork());
                    params.setNftContact("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
                    List<CoinListPO> mainCoinCode = coinListMapper.selectByParams(params);
                    if(!CollectionUtils.isEmpty(mainCoinCode) && mainCoinCode.size() == 1){
                        //兼容
                        BaseWalletPO baseWalletPO = baseWalletMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                        orderDO.setRefundAddr(new AddressDO(baseWalletPO.getAddress()));
                        orderDO.setPlatformAddr(new AddressDO(baseWalletPO.getAddress()));
                        //存币数量 - (gas转换成原币 * 10)  >  存币的最少范围
                        EstimateGasTransferResp estimateGasTransferResp = estimateGasByData(orderDO, mainCoinCode.get(0), depositCoinListPO);
                        String gas = estimateGasTransferResp.getGas();
                        String newRate = RateUtils.getNewRate(
                                new CoinDO(mainCoinCode.get(0).getCoinCode()).getTransferCoinCode(),
                                new CoinDO(orderDO.getDepositCoinCode().getCoinCode()).getTransferCoinCode()
                        );
                        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(newRate),  ResponseErrorCodeEnum.CODE50015);
                        JSONObject swftcDepth = JSON.parseObject(newRate).getJSONObject("depth");
                        String mainCoinRate = swftcDepth.getJSONArray("5").getString(1);
                        String gasAmt = NumberValidationUtils.multiply(gas, mainCoinRate, Constants.SYS_DECIMAL_NUMBER_12);
                        String depositGasFeeAmt = NumberValidationUtils.multiply(gasAmt, applicationUtils.getNoGasMultiple(), Constants.NUMBER_6);
                        String min = NumberValidationUtils.multiply(NumberValidationUtils.add(depositGasFeeAmt, marketInfoDO.getDepositMin(), Constants.NUMBER_6), Constants.noGasMinAndMaxRange, Constants.SYS_DECIMAL_NUMBER_4);

                        vo.setNoGasDepositMax(marketInfoDO.getDepositMax());
                        vo.setNoGasDepositMin(min);
                    }
                }
            } catch (Exception e) {
                log.error("MarketInfoDomainService.buildMarketInfo has error ", e);

            }

        }
//        try {
//            String depositCoinCode = orderDO.getDepositCoinCode().getTransferCoinCode();
//            String receiveCoinCode = orderDO.getReceiveCoinCode().getTransferCoinCode();
//            String depositCoinAmt = orderDO.getDepositCoinAmt();
//            String instantRate = marketInfoDO.getInstantRate();
//            String depositCoinFeeRate = marketInfoDO.getDepositCoinFeeRate();
//            String chainFee = marketInfoDO.getChainFee();
//
//            if (!StringUtils.isEmpty(depositCoinAmt) && !StringUtils.isEmpty(instantRate) && !StringUtils.isEmpty(depositCoinFeeRate) && !StringUtils.isEmpty(chainFee) && !StringUtils.isEmpty(depositCoinCode) && !StringUtils.isEmpty(receiveCoinCode)) {
//                Map<String, String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
//                String depositUsdtAmt = CoinBalanceUtils.transferCoinBalance(priceMap, depositCoinCode, Constants.COIN_CODE_USDT, depositCoinAmt);
//                //this.fromNumber * info.instantRate * (1 - info.depositCoinFeeRate) - info.chainFee
//                String receiveCodeAmt = NumberValidationUtils.subtract(
//                        NumberValidationUtils.multiply(
//                                depositCoinAmt,
//                                NumberValidationUtils.multiply(
//                                        instantRate,
//                                        NumberValidationUtils.subtract("1", depositCoinFeeRate, Constants.SYS_DECIMAL_NUMBER_6),
//                                        Constants.SYS_DECIMAL_NUMBER_6
//                                ),
//                                Constants.SYS_DECIMAL_NUMBER_6
//                        ),
//                        chainFee,
//                        Constants.SYS_DECIMAL_NUMBER_6
//                );
//                String receiveUsdtAmt = CoinBalanceUtils.transferCoinBalance(priceMap, receiveCoinCode, Constants.COIN_CODE_USDT, receiveCodeAmt);
//                vo.setDepositUsdtAmt(depositUsdtAmt);
//                vo.setReceiveUsdtAmt(receiveUsdtAmt);
//            }
//        } catch (Exception e) {
//            vo.setDepositUsdtAmt("0");
//            vo.setReceiveUsdtAmt("0");
//        }
        return vo;
    }


    public EstimateGasTransferResp estimateGasByData(OrderDO orderDO,  CoinListPO coinListPO, CoinListPO depositCoinCode) {

        EstimateGasTransferResp estimateGasTransferResp;
        if(depositCoinCode.getMainNetwork().equalsIgnoreCase("TRX")){
            estimateGasTransferResp = EstimateGasTransferResp.builder()
                    .gas("30")
                    .gasPrice("0")
                    .gasLimit("30000000")
                    .build();
        }else {
            estimateGasTransferResp = dexClient.estimateGasTransfer(EstimateGasTransferReq.builder()
                    .from(orderDO.getRefundAddr().getAddr())
                    .to(orderDO.getPlatformAddr().getAddr())
                    .chain(coinListPO.getMainNetwork())
                    .contract(depositCoinCode.getNftContact())
                    .value(orderDO.getDepositCoinAmt())
                    .decimail(depositCoinCode.getCoinDecimal())
                    .build());

            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(estimateGasTransferResp), ResponseErrorCodeEnum.CODE50015);

            //上浮
            String increaseScale = NumberValidationUtils.add("1", applicationUtils.getNoGasUserIncrease(), Constants.NUMBER_6);
            estimateGasTransferResp.setGasLimit(NumberValidationUtils.multiply(estimateGasTransferResp.getGasLimit(), increaseScale, Constants.NUMBER_0));
            estimateGasTransferResp.setGasPrice(NumberValidationUtils.multiply(estimateGasTransferResp.getGasPrice(), increaseScale, Constants.NUMBER_0));

            String gas = NumberValidationUtils.divide(
                    NumberValidationUtils.multiply(estimateGasTransferResp.getGasPrice(), estimateGasTransferResp.getGasLimit(), Constants.SYS_DECIMAL_NUMBER_12),
                    NumberValidationUtils.pow("10", 18),
                    Constants.SYS_DECIMAL_NUMBER_12
            );
            estimateGasTransferResp.setGas(gas);
        }


        //上浮
        return estimateGasTransferResp;
    }

    public QuoteVO buildQuoteVO(MarketInfoDO marketInfoDO, OrderDO orderDO, String walletAddress, String origin) {
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(marketInfoDO), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        QuoteVO vo = new QuoteVO();
        vo.setInstantRate(marketInfoDO.getInstantRate());
        vo.setDepositMin(marketInfoDO.getDepositMin());
        vo.setDepositMax(marketInfoDO.getDepositMax());
        vo.setMinerFee(marketInfoDO.getMinerFee());
        vo.setReceiveCoinFee(marketInfoDO.getReceiveCoinFee());
        vo.setChainFee(marketInfoDO.getChainFee());
        vo.setDepositCoinFeeRate(marketInfoDO.getDepositCoinFeeRate());
        vo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        CoinDO coinDO = orderDO.getReceiveCoinCode();
        String configCode = Constants.BURN_COIN_RATE + coinDO.getCoinCode();
        String configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (!orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)
                && !StringUtils.isEmpty(configVal)) {
            vo.setBurnRate(configVal);
        }
        //手续费减半
        if(!orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)
                && new AddressDO(walletAddress).hasEnoughSwftcCoin(origin)){
            vo.setDepositCoinFeeRate(NumberValidationUtils.divide(vo.getDepositCoinFeeRate(), "2", Constants.NUMBER_6));
            vo.setIsDiscount(Constants.FLAG_Y);
        }
        return vo;
    }

    /**
     * 转换 A 币到基本币的汇率
     * @param quote
     */
    public void convertRate(PathQuoteResp quote, String orderSide, String coinCode, boolean isCheckAmt, boolean isSwap, NftOrderDO nftOrderDO) {
        //需要的基本币数量
        String amt = null;

        //买
        if(orderSide.equals("1")){
            String decimal = NumberValidationUtils.pow(10, Integer.parseInt(quote.getFromTokenDecimal()));
            amt = NumberValidationUtils.divide(quote.getFromTokenAmount(), decimal, Constants.NUMBER_6);
        }else {
            //卖
            amt = quote.getToTokenAmount();
        }

        //用户自定义币种=基本币
        if(quote.getBaseCoinCode().equals(coinCode)){
            //计算上浮
            quote.setUserCoinAmt(calculateRate(quote, amt, orderSide, coinCode));
            quote.setBaseCoinAmt(amt);
            return;
        }


//        CoinListPO coinListPO = coinListMapper.selectByCoinCode(coinCode);
        //判断是否为 bridgers 支持的链, 不考虑卖 nft
//        List<String> supportChainList = Arrays.asList(swapApplicationUtils.getSupportChain().split(","));
//        if(supportChainList.contains(coinListPO.getMainNetwork())
//                && supportChainList.contains(quote.getBaseCoinChain())
//                && orderSide.equals("1")){
//            userAmt = calculateUserAmtByAggr(quote, coinCode, amt, coinListPO);
//        }

        MultiQuoteResp multiQuoteResp = calculateUserAmt(quote, coinCode, amt, orderSide, isCheckAmt);

        //计算上浮
        String userAmt = calculateRate(quote, multiQuoteResp.getUserAmt(), orderSide, coinCode);
        quote.setUserCoinAmt(userAmt);
        quote.setBaseCoinAmt(amt);
//        quote.setSlippageFee(multiQuoteResp.getSlippageFee());
        quote.setSlippage(multiQuoteResp.getSlippage());

        //需要返回 call_data
        if(isSwap
                && !ObjectUtil.isEmpty(nftOrderDO)
                && !ObjectUtil.isEmpty(multiQuoteResp)
                && (multiQuoteResp.getDex().equals("Bridgers") || multiQuoteResp.getDex().equals("SWFT")) || multiQuoteResp.getDex().equals("Aggregator")){

            CoinListPO fromCoinCode = coinListMapper.selectByCoinCode(coinCode);
            CoinListPO toCoinCode = coinListMapper.selectByCoinCode(nftOrderDO.getBaseCoinCode().getCoinCode());
            NftBaseWalletPO toCoinCodeBaseWallet = nftBaseWalletMapper.selectByCoinCode(nftOrderDO.getBaseCoinCode().getCoinCode());

            String decimal = NumberValidationUtils.pow(10, fromCoinCode.getCoinDecimal());
            CommonSwapReq req = new CommonSwapReq();
            req.setEquipmentNo(nftOrderDO.getUserDO().getEquipmentNo());
            req.setSource("anyCoinNft");
            req.setFromTokenAddress(fromCoinCode.getNftContact());
            req.setToTokenAddress(toCoinCode.getNftContact());
            req.setFromAddress(nftOrderDO.getRefundAddr());
            req.setToAddress(toCoinCodeBaseWallet.getAddress());
            req.setAmountOutMin(multiQuoteResp.getAmountOutMin());
            req.setDex(multiQuoteResp.getDex());
            req.setFromTokenChain(fromCoinCode.getMainNetwork());
            req.setToTokenChain(toCoinCode.getMainNetwork());
            req.setFromTokenAmount(NumberValidationUtils.multiply(userAmt, decimal, Constants.NUMBER_6));
            CommonSwapResp commonSwapResp = pathClient.commonSwap(req);

            nftOrderDO.setCommonSwapResp(commonSwapResp);
            nftOrderDO.setDex(multiQuoteResp.getDex());
            if(multiQuoteResp.getDex().equals("SWFT")){
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(commonSwapResp.getOrderId()), ResponseErrorCodeEnum.CODE50010);
                nftOrderDO.setRelationOrderId(commonSwapResp.getOrderId());
            }
        }
        //计算精度
        checkDecimal(quote, coinCode);
    }


    /**
     * aggr 渠道询价
     * @param quote
     * @param coinCode
     * @param amt
     * @return
     */
    private String calculateUserAmtByAggr(PathQuoteResp quote, String coinCode, String amt, CoinListPO coinListPO) {
        try {
            String bridgers3Url = swapApplicationUtils.getBridgers3Url();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("equipmentNo", "swft");
            jsonObject.put("sourceFlag", "swft");
            jsonObject.put("fromTokenAddress", coinListPO.getNftContact());
            jsonObject.put("fromTokenChain", coinListPO.getMainNetwork());
            jsonObject.put("toTokenAddress", quote.getBaseCoinCodeAddress());
            jsonObject.put("toTokenChain", quote.getBaseCoinChain());
            jsonObject.put("toTokenAmount", quote.getFromTokenAmount());

            log.info("aggr.quoteByOut request url is {}, params is {}", bridgers3Url + "/api/v2/quoteByOut", jsonObject.toJSONString());
            String result = HttpUtil.post(bridgers3Url + "/api/v2/quoteByOut", jsonObject.toJSONString());
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(result), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);


            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getString("resMsg").equals("Success"))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> x.getJSONArray("txData"))
                    .filter(x -> !CollectionUtils.isEmpty(x))
                    .map(x -> x.getJSONObject(0))
                    .map(x -> {

                        String decimal = NumberValidationUtils.pow(10, x.getInteger("fromTokenDecimal"));
                        String fromTokenAmount = NumberValidationUtils.divide(x.getString("fromTokenAmount"), decimal, Constants.NUMBER_6);
                        return fromTokenAmount;
                    })
                    .orElse(null);
        } catch (Exception exception) {
            log.error("calculateUserAmtByAggr hash error ", exception);
            return null;
        }
    }


    /**
     * 1. x数量的中间币能换y的源币；
     * 2. y数量的源币能换z的中间币，求的数量=xy/z;
     * @param quote
     * @param coinCode
     * @param amt
     * @return
     */
    private MultiQuoteResp calculateUserAmt(PathQuoteResp quote, String coinCode, String amt, String orderSide, Boolean isCheckAmt) {

        //基本币对用户币种的汇率
        String baseedisVal = RateUtils.getNewRate(
                new CoinDO(quote.getBaseCoinCode()).getTransferCoinCode(),
                new CoinDO(coinCode).getTransferCoinCode()
        );

        //兼容 eth to eth(bsc)这种情况
        if(new CoinDO(quote.getBaseCoinCode()).getTransferCoinCode().equalsIgnoreCase(new CoinDO(coinCode).getTransferCoinCode())){
            baseedisVal = "{\"depth\":{\"1\":[\"100000000\",\"1\"],\"3\":[\"100000000\",\"1\"],\"5\":[\"100000000\",\"1\"],\"20\":[\"100000000\",\"1\"],\"10\":[\"100000000\",\"1\"]},\"depositCoinCode\":\"ETH\",\"receiveCoinCode\":\"ETH\"}";
        }
        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(baseedisVal),
                        ResponseErrorCodeEnum.CODE50007.getCode(),
                        ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", quote.getBaseCoinCode())
                );
        JSONObject swftcDepth = JSON.parseObject(baseedisVal).getJSONObject("depth");
        BusinessException.thorwExceptionIfTrue(
                ObjectUtil.isEmpty(swftcDepth) || CollectionUtils.isEmpty(swftcDepth.getJSONArray("5")),
                ResponseErrorCodeEnum.CODE50007.getCode(),
                ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", quote.getBaseCoinCode())
        );
        String baseCoinRate = swftcDepth.getJSONArray("5").getString(1);
        String depositAmt = NumberValidationUtils.multiply(amt, baseCoinRate, Constants.NUMBER_6);
//        //卖
//        if(!orderSide.equals("1")){
//            return depositAmt;
//        }


        CoinListPO coinListPO = coinListMapper.selectByCoinCode(coinCode);
        //用户对基本币币种的汇率
        String baseedisValRevers = RateUtils.getNewRate(
                new CoinDO(coinCode).getTransferCoinCode(),
                new CoinDO(quote.getBaseCoinCode()).getTransferCoinCode()
        );
        //兼容 eth to eth(bsc)这种情况
        if(new CoinDO(quote.getBaseCoinCode()).getTransferCoinCode().equalsIgnoreCase(new CoinDO(coinCode).getTransferCoinCode())){
            baseedisValRevers = "{\"depth\":{\"1\":[\"100000000\",\"1\"],\"3\":[\"100000000\",\"1\"],\"5\":[\"100000000\",\"1\"],\"20\":[\"100000000\",\"1\"],\"10\":[\"100000000\",\"1\"]},\"depositCoinCode\":\"ETH\",\"receiveCoinCode\":\"ETH\"}";
        }
        BusinessException.thorwExceptionIfTrue
                (
                    ObjectUtil.isEmpty(baseedisValRevers),
                    ResponseErrorCodeEnum.CODE50007.getCode(),
                    ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", quote.getBaseCoinCode())
                );
        JSONObject swftcDepthRevers = JSON.parseObject(baseedisValRevers).getJSONObject("depth");
        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(swftcDepthRevers) || CollectionUtils.isEmpty(swftcDepthRevers.getJSONArray("5")),
                        ResponseErrorCodeEnum.CODE50007.getCode(),
                        ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", quote.getBaseCoinCode())
                );
        String baseCoinRateRevers = swftcDepthRevers.getJSONArray("5").getString(1);
        String baseCoinAmtRevers = NumberValidationUtils.multiply(depositAmt, baseCoinRateRevers, Constants.NUMBER_6);

        String multiply = NumberValidationUtils.multiply(amt, depositAmt, Constants.NUMBER_6);
        String divide = NumberValidationUtils.divide(multiply, baseCoinAmtRevers, Constants.NUMBER_6);
        return calculateSlippage(divide, quote, coinListPO, orderSide, amt, isCheckAmt);
    }

    /**
     * 计算滑点
     * @param userTokenAmount
     * @param quote
     * @param coinListPO
     * @return
     */
    private MultiQuoteResp calculateSlippage(String userTokenAmount,
                                     PathQuoteResp quote,
                                     CoinListPO coinListPO,
                                     String orderSide,
                                     String baseAmt,
                                     boolean isCheckAmt) {



        List<String> slippageList = Arrays.asList(swapApplicationUtils.getNftSlippage().split(","));
        for (String slippage : slippageList) {
            String slippageNum = NumberValidationUtils.add("1", slippage, Constants.NUMBER_6);
            String multiply = NumberValidationUtils.multiply(userTokenAmount, slippageNum, Constants.NUMBER_6);

            //改用 path 兑换渠道
            MultiQuoteReq req = new MultiQuoteReq();
            req.setFromTokenAddress(coinListPO.getNftContact());
            String decimal = NumberValidationUtils.pow(10, coinListPO.getCoinDecimal());
            req.setFromTokenAmount(NumberValidationUtils.multiply(multiply, decimal,  Constants.NUMBER_6));
            req.setFromTokenChain(coinListPO.getMainNetwork());
            req.setToTokenAddress(quote.getBaseCoinCodeAddress());
            req.setToTokenChain(quote.getBaseCoinChain());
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
                    if(!isCheckAmt){
                        resp = multiQuoteResp;
                        break;
                    }
                    if(NumberValidationUtils.compare(multiply, multiQuoteResp.getDepositMin()) >= 0
                            && NumberValidationUtils.compare(multiply, multiQuoteResp.getDepositMax()) <= 0){
                        resp = multiQuoteResp;
                        break;
                    }
                }
            }

            if(!ObjectUtil.isEmpty(resp)
                    && !ObjectUtil.isEmpty(resp.getToTokenAmount())
                    && NumberValidationUtils.compare(resp.getToTokenAmount(), baseAmt) >= 0){
                resp.setUserAmt(multiply);
                resp.setSlippageFee(NumberValidationUtils.subtract(multiply, userTokenAmount, Constants.NUMBER_6));
                resp.setSlippage(slippage);
                return resp;
            }
        }

        throw new BusinessException(
                ResponseErrorCodeEnum.CODE50009.getCode(),
                ResponseErrorCodeEnum.CODE50009.getMsg()
                        .replace("${baseCoinCode}", quote.getBaseCoinCode())
                        .replace("${chain}", quote.getBaseCoinChain())

        );
    }


    private void checkDecimal(PathQuoteResp quote, String coinCode) {
        String userCoinAmt = quote.getUserCoinAmt();
        String nftCoinDecimal = managerUtils.getSwapApplicationUtils().getNftCoinDecimal();
        JSONObject jsonObject = JSON.parseObject(nftCoinDecimal);
        if(!ObjectUtil.isEmpty(jsonObject) && jsonObject.containsKey(coinCode)){
            String decimal = jsonObject.getString(coinCode);
            quote.setUserCoinAmt(NumberValidationUtils.cutByPoint(userCoinAmt, Integer.parseInt(decimal)));
        }
    }

    /**
     * 用户自定义币种不等于基本币,需要走兑换逻辑,则必须校验最小存币数量,或者最小接收数量
     * @param quote
     * @param orderSide
     * @param userCoinCode
     */
    private void checkMinOrMax(PathQuoteResp quote, String orderSide, String userCoinCode) {
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        //买
        if(orderSide.equals("1")){

            //原币最小存储额
            CoinDO depositCoinCode = new CoinDO(userCoinCode);
            String depositMin = swapCoinRange(depositCoinCode, "min");

            //目标币最小存储额
            CoinDO receiveCoinCode = new CoinDO(quote.getBaseCoinCode());
            String receiveCoinMin = swapCoinRange(receiveCoinCode, "min");

            //目标币转为原币
            String receiveMin = CoinBalanceUtils.transferCoinBalance(priceMap, receiveCoinCode.getTransferCoinCode(), depositCoinCode.getTransferCoinCode(), receiveCoinMin);

            //选取两个最小额中的最大值
            if (NumberValidationUtils.compare(receiveMin, depositMin) > 0) {
                depositMin = receiveMin;
            }

            String userCoinAmt = quote.getUserCoinAmt();
            if(NumberValidationUtils.compare(userCoinAmt, depositMin) < 0){
                quote.setUserCoinAmt(depositMin);
            }

        }else {
            //卖

            //原币最小存储额
            CoinDO depositCoinCode = new CoinDO(quote.getBaseCoinCode());
            String depositMin = swapCoinRange(depositCoinCode, "min");

            //目标币最小存储额
            CoinDO receiveCoinCode = new CoinDO(userCoinCode);
            String receiveCoinMin = swapCoinRange(receiveCoinCode, "min");

            //目标币转为原币
            String receiveMin = CoinBalanceUtils.transferCoinBalance(priceMap, receiveCoinCode.getTransferCoinCode(), depositCoinCode.getTransferCoinCode(), receiveCoinMin);

            //选取两个最小额中的最大值
            if (NumberValidationUtils.compare(receiveMin, depositMin) > 0) {
                depositMin = receiveMin;
            }

            String baseCoinAmt = quote.getBaseCoinAmt();
            BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(baseCoinAmt, depositMin) < 0, ResponseErrorCodeEnum.NFT_FEE_NOT_ENOUGH);
        }

    }


    /**
     * 查询兑换范围
     * @param coinCodeDO
     * @param rangeField
     * @return
     */
    private String swapCoinRange(CoinDO coinCodeDO, String rangeField) {
        String coinCodeTransfer = coinCodeDO.getTransferCoinCode();
        String coinRange = Constants.COIN_RANGE;
        ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();
        String depositRange = "";

        if (StringUtils.isEmpty(depositRange)) {
            if (rangeField.equals("min")) {
                depositRange = managerUtils.getRedisUtil().hget(coinRange + coinCodeDO.getCoinCode(), Constants.depositMin);
                if (StringUtils.isEmpty(depositRange)) {
                    depositRange = managerUtils.getRedisUtil().hget(coinRange + coinCodeTransfer, Constants.depositMin);
                }
            } else {
                depositRange = managerUtils.getRedisUtil().hget(coinRange + coinCodeDO.getCoinCode(), Constants.depositMax);
                if (StringUtils.isEmpty(depositRange)) {
                    depositRange = managerUtils.getRedisUtil().hget(coinRange + coinCodeTransfer, Constants.depositMax);
                }
            }
        }
        return depositRange;
    }

    /**
     * 计算上浮
     * @param quote
     * @param amt
     * @param orderSide
     * @param userCoinCode
     */
    private String calculateRate(PathQuoteResp quote, String amt, String orderSide, String userCoinCode) {

        //计算 nft链上矿工费:  GAS_Price * limit / (10^18) = 矿工费的数量
        String gasPrice = redisUtil.get(quote.getBaseCoinChain() + "_GAS_PRICE");
        String gasLimit = redisUtil.get(quote.getBaseCoinChain() + "_721_GAS_LIMIT");
        //获取链对应的主币
        String nftChainMainCoin = swapApplicationUtils.getNftChainMainCoin();
        JSONObject jsonObject = JSON.parseObject(nftChainMainCoin);
        String mainCoin = jsonObject.getString(quote.getBaseCoinChain());

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(gasPrice) || ObjectUtil.isEmpty(gasLimit) || ObjectUtil.isEmpty(mainCoin)
                , ResponseErrorCodeEnum.CODE50008
        );

        //需要我们给用户发 nft, 所以得额外上浮gas
        if(!ObjectUtil.isEmpty(quote.getSupportAnyV2()) && Boolean.FALSE.equals(quote.getSupportAnyV2())){
            String extraGasLimit = redisUtil.get(quote.getBaseCoinChain() + "EXTRA_721_GAS_LIMIT");
            if(ObjectUtil.isEmpty(extraGasLimit)){
                extraGasLimit = "100000";
            }
            gasLimit = NumberValidationUtils.add(gasLimit, extraGasLimit, Constants.NUMBER_6);
        }

        String chanFee = NumberValidationUtils.divide(
                NumberValidationUtils.multiply(gasPrice, gasLimit, Constants.SYS_DECIMAL_NUMBER_12),
                NumberValidationUtils.pow("10", 18),
                Constants.SYS_DECIMAL_NUMBER_12
        );

        //计算手续费
        String nftFeeRate = swapApplicationUtils.getNftFeeRate();
        String feeAmt = NumberValidationUtils.multiply(amt, nftFeeRate, Constants.NUMBER_6);
        BusinessException.thorwExceptionIfTrue
                (
                        feeAmt.equals("0"),
                        ResponseErrorCodeEnum.CODE50009.getCode(),
                        ResponseErrorCodeEnum.CODE50009.getMsg()
                                .replace("${baseCoinCode}", quote.getBaseCoinCode())
                                .replace("${chain}", quote.getBaseCoinChain())
                );

        //买:用户存币需要上浮
        if(orderSide.equals("1")){

            //计算手续费, nft兑换手续费 + nft链上矿工费 + 兑换提币手续费(数据库))
            //如果用户自定义币种和主网币相等
            if(userCoinCode.equals(mainCoin)){
                amt = NumberValidationUtils.add(
                        NumberValidationUtils.add(feeAmt, chanFee, Constants.SYS_DECIMAL_NUMBER_12),
                        amt,
                        Constants.NUMBER_6
                );

//                amt = NumberValidationUtils.add(amt, config, Constants.NUMBER_6);
                quote.setFeeRate(nftFeeRate);
                quote.setFeeAmt(feeAmt);
                quote.setChainFeeAmt(chanFee);
                quote.setMainCoinCode(mainCoin);

                BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(amt, "0") <= 0, ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                return amt;
            }

            //主网币对用户币种的汇率
            String baseedisVal = redisUtil.get(new CoinDO(mainCoin).getTransferCoinCode()
                    + "to"
                    + new CoinDO(userCoinCode).getTransferCoinCode());

            //兼容 eth to eth(bsc)这种情况
            if(new CoinDO(mainCoin).getTransferCoinCode().equalsIgnoreCase(new CoinDO(userCoinCode).getTransferCoinCode())){
                baseedisVal = "{\"depth\":{\"1\":[\"100000000\",\"1\"],\"3\":[\"100000000\",\"1\"],\"5\":[\"100000000\",\"1\"],\"20\":[\"100000000\",\"1\"],\"10\":[\"100000000\",\"1\"]},\"depositCoinCode\":\"ETH\",\"receiveCoinCode\":\"ETH\"}";
            }
            String newRate = RateUtils.getNewRate(
                    new CoinDO(mainCoin).getTransferCoinCode(),
                    new CoinDO(userCoinCode).getTransferCoinCode()
            );
            if(RateUtils.checkRate(baseedisVal, newRate, "0.05", new CoinDO(mainCoin).getTransferCoinCode(), new CoinDO(userCoinCode).getTransferCoinCode())){
                baseedisVal = newRate;
            }
            BusinessException.thorwExceptionIfTrue(
                    ObjectUtil.isEmpty(baseedisVal),
                    ResponseErrorCodeEnum.CODE50007.getCode(),
                    ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", quote.getBaseCoinCode())
            );

            JSONObject swftcDepth = JSON.parseObject(baseedisVal).getJSONObject("depth");
            BusinessException.thorwExceptionIfTrue(
                    ObjectUtil.isEmpty(swftcDepth) || CollectionUtils.isEmpty(swftcDepth.getJSONArray("5")),
                    ResponseErrorCodeEnum.CODE50007.getCode(),
                    ResponseErrorCodeEnum.CODE50007.getMsg().replace("${baseCoinCode}", quote.getBaseCoinCode())
            );
            String mainCoinRate = swftcDepth.getJSONArray("5").getString(1);
            String userCoinChanFeeAmt = NumberValidationUtils.multiply(chanFee, mainCoinRate, Constants.SYS_DECIMAL_NUMBER_12);
            quote.setFeeRate(nftFeeRate);
            quote.setFeeAmt(feeAmt);
            quote.setChainFeeAmt(userCoinChanFeeAmt);
            quote.setMainCoinCode(mainCoin);
            amt = NumberValidationUtils.add(
                    NumberValidationUtils.add(feeAmt, userCoinChanFeeAmt, Constants.SYS_DECIMAL_NUMBER_12),
                    amt,
                    Constants.NUMBER_6
            );
//            amt = NumberValidationUtils.add(amt, config, Constants.NUMBER_6);

            BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(amt, "0") <= 0, ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            return amt;

        }else {
            //卖:用户接收数量需要下降

            //如果用户自定义币种和主币币相等
            if(userCoinCode.equals(mainCoin)){

                //计算手续费, 用户兑换数量 - (nft手续费(0.002) + nft链上矿工费(实时计算)  + 兑换提币手续费(数据库))
                String num =  NumberValidationUtils.add(feeAmt, chanFee, Constants.SYS_DECIMAL_NUMBER_12);

//                num =  NumberValidationUtils.add(num, config, Constants.SYS_DECIMAL_NUMBER_12);

                amt = NumberValidationUtils.subtract(amt, num, Constants.NUMBER_6);

                BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(amt, "0") <= 0, ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

                quote.setFeeRate(nftFeeRate);
                quote.setFeeAmt(feeAmt);
                quote.setChainFeeAmt(chanFee);
                quote.setMainCoinCode(mainCoin);
                BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(amt, "0") <= 0, ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                return amt;
            }


            //主网币对用户币种的汇率
            String baseedisVal = redisUtil.get(new CoinDO(mainCoin).getTransferCoinCode()
                    + "to"
                    + new CoinDO(userCoinCode).getTransferCoinCode());

            if(new CoinDO(mainCoin).getTransferCoinCode().equalsIgnoreCase(new CoinDO(userCoinCode).getTransferCoinCode())){
                baseedisVal = "{\"depth\":{\"1\":[\"100000000\",\"1\"],\"3\":[\"100000000\",\"1\"],\"5\":[\"100000000\",\"1\"],\"20\":[\"100000000\",\"1\"],\"10\":[\"100000000\",\"1\"]},\"depositCoinCode\":\"ETH\",\"receiveCoinCode\":\"ETH\"}";
            }
            String newRate = RateUtils.getNewRate(
                    new CoinDO(mainCoin).getTransferCoinCode(),
                    new CoinDO(userCoinCode).getTransferCoinCode()
            );
            if(RateUtils.checkRate(baseedisVal, newRate, "0.05", new CoinDO(mainCoin).getTransferCoinCode(), new CoinDO(userCoinCode).getTransferCoinCode())){
                baseedisVal = newRate;
            }
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(baseedisVal), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

            JSONObject swftcDepth = JSON.parseObject(baseedisVal).getJSONObject("depth");
            BusinessException.thorwExceptionIfTrue(
                    ObjectUtil.isEmpty(swftcDepth) || CollectionUtils.isEmpty(swftcDepth.getJSONArray("5"))
                    , ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP
            );
            String mainCoinRate = swftcDepth.getJSONArray("5").getString(1);
            String userCoinChanFeeAmt = NumberValidationUtils.multiply(chanFee, mainCoinRate, Constants.SYS_DECIMAL_NUMBER_12);
            quote.setFeeRate(nftFeeRate);
            quote.setFeeAmt(feeAmt);
            quote.setChainFeeAmt(userCoinChanFeeAmt);
            quote.setMainCoinCode(mainCoin);

            //计算手续费, 用户兑换数量 - (nft手续费(0.002) + nft链上矿工费(实时计算)  + 兑换提币手续费(数据库))
            String num =  NumberValidationUtils.add(feeAmt, userCoinChanFeeAmt, Constants.SYS_DECIMAL_NUMBER_12);

//            num =  NumberValidationUtils.add(num, config, Constants.SYS_DECIMAL_NUMBER_12);

            amt = NumberValidationUtils.subtract(amt, num, Constants.NUMBER_6);

            BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(amt, "0") <= 0, ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            return amt;
        }
    }

    public QueryBaseInfo2VO buildMarketInfo2(MarketInfoDO respData, OrderDO orderDO, UserLoginDO userLoginDO, String origin) {
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(respData), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
        CoinListPO depositCoinListPO = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        CoinListPO receiveCoinListPO = coinListMapper.selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());


        QueryBaseInfo2VO resp = new QueryBaseInfo2VO();
        BeanUtils.copyProperties(respData, resp);
        //判断是否是uniswapFlag币
        String fromCode =orderDO.getDepositCoinCode().getCoinCode();
        String toCode = orderDO.getReceiveCoinCode().getCoinCode();
        String changeType = orderDO.getChangeType().getCode();
        String depositCoinAmt = orderDO.getDepositCoinAmt();
        String chainFeeRate = "";
        String chainFeeRateSwftc = "";
        if (changeType.equals("limited")) {
            chainFeeRate = DataUtils.getConfig(Constants.LIMIT_DEPOSIT_COIN_FEE_RATE);
            chainFeeRateSwftc = redisUtil.get(Constants.SWFT_COIN_LIMIT_FEE_RATE);
            resp.setSwftcFeeRate(chainFeeRateSwftc);
            resp.setDepositCoinFeeRate(chainFeeRate);
        } else if (changeType.equals("simple")) {
            chainFeeRate = DataUtils.getConfig(Constants.SIMPLE_DEPOSIT_COIN_FEE_RATE);
            chainFeeRateSwftc = redisUtil.get(Constants.SWFT_COIN_FEE_RATE);
            resp.setSwftcFeeRate(chainFeeRateSwftc);
            resp.setDepositCoinFeeRate(chainFeeRate);
        }

        if (!StringUtils.isEmpty(depositCoinAmt) && !ObjectUtil.isEmpty(userLoginDO) && userLoginDO.isLogin() && ("limited".equals(changeType) || "simple".equals(changeType))) {
            Map<String, String> map = new HashMap<>();
            String userNo = userLoginDO.getUserNo();
            List<String> exSameCoin = ExchangeUtils.getExSameCoin(Constants.COIN_CODE_SWFTC);


            for (String sameCoin : exSameCoin) {
                CoinListPO coinListPO = coinListMapper.selectByCoinCode(sameCoin);
                if (ObjectUtils.isEmpty(coinListPO) || ("N").equals(coinListPO.getIsAvailable())) {
                    continue;
                }
                UserAssetsInfoPO userAssetsInfo = userAssetsInfoMapper.selectByUserNoAndCoin(userNo, sameCoin);


                if (!ObjectUtils.isEmpty(userAssetsInfo) && !StringUtils.isEmpty(userAssetsInfo.getAvailableAmount())) {
                    String depositAmtSwftc = CoinBalanceUtils.transferCoinBalance(fromCode, sameCoin, depositCoinAmt);
                    String chainFeeAmtSwftc = NumberValidationUtils.multiply(depositAmtSwftc, chainFeeRateSwftc, 8);
                    String availableAmount = userAssetsInfo.getAvailableAmount();
                    // 原币如果是速币类的额外处理
//                    if (exSameCoin.contains(fromCode)) {
//                        UserAssetsInfoPO userAssetsInfoSwftc = userAssetsInfoMapper.selectByUserNoAndCoin(userNo, fromCode);
//                        String fromAmt = NumberValidationUtils.add(NumberValidationUtils.multiply(chainFeeRate, depositCoinAmt, 8), depositCoinAmt, 8);
//                        if (NumberValidationUtils.compare(fromAmt, userAssetsInfoSwftc.getAvailableAmount()) <= 0) {
//                            map.put("coinCode", sameCoin);
//                            map.put("coinFeeRate", chainFeeAmtSwftc);
//                            break;
//                        }
//                    }

                    if (sameCoin.equals(fromCode)) {
                        availableAmount = NumberValidationUtils.subtract(availableAmount, depositCoinAmt, 8);
                        chainFeeAmtSwftc = NumberValidationUtils.multiply(chainFeeRate, depositCoinAmt, 8);
                    }

                    if (NumberValidationUtils.compare(chainFeeAmtSwftc, availableAmount) <= 0) {
                        map.put("coinCode", sameCoin);
                        map.put("coinFeeRate", NumberValidationUtils.multiply(depositAmtSwftc, chainFeeRateSwftc, 8));
                        break;
                    }
                }
            }

            if (map.isEmpty()) {
                String chainFeeAmt = NumberValidationUtils.multiply(depositCoinAmt, chainFeeRate, 8);
                map.put("coinCode", fromCode);
                map.put("coinFeeRate", chainFeeAmt);
            }

            resp.setCoinFeeRate(map);
        }

        // 计算兑换误差
        if (!StringUtils.isEmpty(orderDO.getDepositCoinAmt())) {

            List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.EXCHANGE_DIFFERENCE_FLAG).split(",")));
            for (String s : domainName) {
                if ((!StringUtils.isEmpty(origin) && origin.endsWith(s)) || (!StringUtils.isEmpty(orderDO.getSourceFlag()) && s.equals(orderDO.getSourceFlag()))) {
                    OrderDO orderDO1 = new OrderDO();
                    BeanUtils.copyProperties(orderDO, orderDO1);
                    orderDO1.setDepositCoinCode(orderDO.getReceiveCoinCode());
                    orderDO1.setReceiveCoinCode(orderDO.getDepositCoinCode());
                    orderDO1.setDepositCoinAmt(NumberValidationUtils.subtract(
                            NumberValidationUtils.multiply(respData.getInstantRateOriginal(), orderDO.getDepositCoinAmt(), 8),
                            DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + orderDO.getReceiveCoinCode().getCoinCode()), 8));

                    MarketInfoDO marketInfo = new MarketInfoDO(orderDO1, "");
                    String multiply = NumberValidationUtils.subtract(
                            NumberValidationUtils.multiply(marketInfo.getInstantRateOriginal(), orderDO1.getDepositCoinAmt(), 8),
                            DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + orderDO1.getReceiveCoinCode().getCoinCode()), 8);
                    String divide = NumberValidationUtils.divide(NumberValidationUtils.subtract(orderDO.getDepositCoinAmt(), multiply, 8), orderDO.getDepositCoinAmt(), 8);
                    resp.setDifference(divide);
                    break;
                }
            }
        }

        String uniswapFromCoin = fromCode.toLowerCase();
        String uniswapToCoin = toCode.toLowerCase();
        String uniswapFromFlag ="N";
        String arbitrageCoins = redisUtil.get(RedisKeyContants.arbitrage_support_coins_uniswap);
        List<String> arbitrageCoinList = Arrays.asList(arbitrageCoins.split(","));
        if(arbitrageCoinList.contains(uniswapFromCoin)){
            uniswapFromFlag = "Y";
        }
        String uniswapToFlag ="N";
        if(arbitrageCoinList.contains(uniswapToCoin)){
            uniswapToFlag = "Y";
        }

        resp.setUniswapFromCoin(uniswapFromFlag);
        resp.setUniswapToCoin(uniswapToFlag);

        // 添加价格
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        String priceUsdt = priceMap.get(ExchangeUtils.transferCoinCode(Constants.COIN_CODE_USDT_ERC20));
        // 原币价格
        String fromPriceRmb = priceMap.get(ExchangeUtils.transferCoinCode(fromCode));
        fromPriceRmb = StringUtils.isEmpty(fromPriceRmb) ? "0" : fromPriceRmb;
        resp.setFromPriceRmb(NumberValidationUtils.cutByPoint(fromPriceRmb, Constants.SYS_DECIMAL_NUMBER_6));
        // 目标币价格
        String toPriceRmb = priceMap.get( ExchangeUtils.transferCoinCode(toCode));
        toPriceRmb = StringUtils.isEmpty(toPriceRmb) ? "0" : toPriceRmb;
        resp.setToPriceRmb(NumberValidationUtils.cutByPoint(toPriceRmb, Constants.SYS_DECIMAL_NUMBER_6));
        // 等价RMB
        resp.setFromPriceUsd(NumberValidationUtils.divide(resp.getFromPriceRmb(), priceUsdt, Constants.SYS_DECIMAL_NUMBER_6));
        resp.setToPriceUsd(NumberValidationUtils.divide(resp.getToPriceRmb(), priceUsdt, Constants.SYS_DECIMAL_NUMBER_6));
        // 涨跌幅
        String fromPercentage = redisUtil.hget(RedisKeyContants.priceChangePercent, ExchangeUtils.transferCoinCode(fromCode));
        resp.setFromPercentage(StringUtils.isEmpty(fromPercentage) ? "0.00%" :fromPercentage);
        String toPercentage = redisUtil.hget(RedisKeyContants.priceChangePercent, ExchangeUtils.transferCoinCode(toCode));
        resp.setToPercentage(StringUtils.isEmpty(toPercentage) ? "0.00%" :toPercentage);

        CoinDO coinDO = orderDO.getReceiveCoinCode();
        String configCode = Constants.BURN_COIN_RATE + coinDO.getCoinCode();
        String configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (!StringUtils.isEmpty(configVal)) {
            resp.setBurnRate(configVal);
        }


        //是否开启frontCallData模式
        String enableFrontCallData = DataUtils.getConfig(Constants.ENABLE_FRONT_CALL_DATA);
        String v3Coins = redisUtil.get("v3_coins") == null ? "": redisUtil.get("v3_coins");
        List<String> coins = new ArrayList<>(Arrays.asList(v3Coins.split(",")));
        if(!ObjectUtil.isEmpty(enableFrontCallData)
                && enableFrontCallData.equalsIgnoreCase(Constants.FLAG_Y)
                && coins.contains(orderDO.getDepositCoinCode().getCoinCode().toLowerCase())){

//            String depositCoinAmt = orderDO.getDepositCoinAmt();
            if(!ObjectUtil.isEmpty(depositCoinAmt)){
//                String depositMin = redisUtil.hget("coinRange" + orderDO.getDepositCoinCode().getCoinCode(), "depositMin");
//                depositCoinAmt = depositMin == null ? "10" : depositMin;

                String decimal = NumberValidationUtils.pow(10, depositCoinListPO.getCoinDecimal());
                String fromTokenAmount = NumberValidationUtils.multiply(depositCoinAmt, decimal, Constants.NUMBER_6);

                CoinListPO usdtListPO = coinListMapper.selectByCoinCode(Constants.COIN_CODE_USDT_BSC);
                String toTokenAddress = usdtListPO.getNftContact();
                String toTokenChain = usdtListPO.getMainNetwork();
                if(depositCoinListPO.getMainNetwork().equalsIgnoreCase(usdtListPO.getMainNetwork())){
                    usdtListPO = coinListMapper.selectByCoinCode(Constants.COIN_CODE_USDT_MATIC);
                    toTokenAddress = usdtListPO.getNftContact();
                    toTokenChain = usdtListPO.getMainNetwork();
                }
                AggrQuoteResp quote = aggrClient.quote(AggrQuoteReq.builder()
                        .equipmentNo(orderDO.getUserDO().getEquipmentNo())
                        .sourceFlag(orderDO.getSourceFlag())
                        .fromTokenAddress(depositCoinListPO.getNftContact())
                        .fromTokenChain(depositCoinListPO.getMainNetwork())
                        .toTokenAddress(toTokenAddress)
                        .toTokenChain(toTokenChain)
                        .fromTokenAmount(fromTokenAmount)
                        .build()
                );

                if(!ObjectUtil.isEmpty(quote) && !ObjectUtil.isEmpty(quote.getAmountOutMin())){
                    resp.setSupportFrontCallData(true);
                }
            }
        }

        //是否开启免 gas 兑换
        String enable = DataUtils.getConfig(Constants.ENABLE_NO_GAS);
        resp.setIsSupport(!"N".equals(depositCoinListPO.getIsSupportAdvanced()) && !"N".equals(receiveCoinListPO.getIsSupportAdvanced()));
        List<String> noGasMainNetList = Arrays.asList(applicationUtils.getNoGasMainNet().split(","));
        if(!ObjectUtil.isEmpty(enable)
                && enable.equalsIgnoreCase(Constants.FLAG_Y)
                && !ObjectUtil.isEmpty(depositCoinListPO)
                && !ObjectUtil.isEmpty(depositCoinListPO.getNftContact())
                && !depositCoinListPO.getNftContact().equalsIgnoreCase("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee")
                && noGasMainNetList.contains(depositCoinListPO.getMainNetwork())){

            resp.setSupportNoGas(true);
        }
        return resp;
    }
}
