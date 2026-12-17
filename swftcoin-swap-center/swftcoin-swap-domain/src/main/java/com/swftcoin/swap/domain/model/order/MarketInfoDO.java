package com.swftcoin.swap.domain.model.order;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.userAccountThird.UserAccountThirdPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.utils.ExceptionUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.infrastructure.client.changenow.ChangenowClient;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.Estimated;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.MinAmount;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.*;


@Data
@Slf4j
public class MarketInfoDO {
    // 即时汇率
    private String instantRate;
    // 最低存储额
    private String depositMin;
    // 最高存储额
    private String depositMax;
    // 手续费
    private String minerFee;
    // 收币的手续费用
    private String receiveCoinFee;
    // 兑换费率
    private String depositCoinFeeRate;
    // 旷工费
    private String chainFee;
    // 原始汇率
    private String instantRateOriginal;
    /**
     * 构造订单基本信息
     * @param orderDO
     */
    public MarketInfoDO(OrderDO orderDO, String walletAddress) {

        CoinDO depositCoinCode = orderDO.getDepositCoinCode();
        CoinDO receiveCoinCode = orderDO.getReceiveCoinCode();
        String depositCode = depositCoinCode.getCoinCode();
        String receiveCode = receiveCoinCode.getCoinCode();
        OrderDO.ChangeTypeEnum changeType = orderDO.getChangeType();
        String redisVal = "";
        // 获取数据
        if (depositCoinCode.getTransferCoinCode().equals(receiveCoinCode.getTransferCoinCode())) {
            redisVal = "{\"depositCoinCode\": \"" + depositCoinCode.getTransferCoinCode() + "\", \"receiveCoinCode\": \"" + receiveCoinCode.getTransferCoinCode()
                    +"\", \"depth\": {\"1\": [10000, 1], \"3\": [1000000, 1], \"5\": [100000000, 1], \"10\": [100000000, 1], \"20\": [100000000, 1]}, \"timestamp\": \"2020-12-23 07:29:42.583014\"}";
        }else if (OrderDO.isXmr(orderDO)) {
            //xmr币订单特殊处理
            xmrMarketInfo(depositCoinCode, receiveCoinCode, orderDO);
            return;
        } else {
            String redisKey = depositCoinCode.getTransferCoinCode() + "to" + receiveCoinCode.getTransferCoinCode();
            redisVal = ServiceUtilMS.getManagerUtils().getRedisUtil().get(redisKey);

            String newRate = RateUtils.getNewRate(
                    depositCode,
                    receiveCode,
                    orderDO.getDepositCoinAmt(),
                    orderDO.getSourceFlag()
            );
            if(RateUtils.checkRate(redisVal, newRate, "0.05", depositCoinCode.getTransferCoinCode(), receiveCoinCode.getTransferCoinCode())){
                redisVal = newRate;
            }

            if (StringUtils.isEmpty(redisVal)) {
                return ;
            }
        }
        // 根据币种实时价格计算手续费
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        JSONObject depth = JSON.parseObject(redisVal).getJSONObject("depth");

        //原币最小存储额
        String depositMin = swapCoinRange(depositCoinCode, changeType, "min");

        //目标币最小存储额
        String receiveCoinMin = swapCoinRange(receiveCoinCode, changeType, "min");
        //目标币转为原币
        String receiveMin = CoinBalanceUtils.transferCoinBalance(priceMap, receiveCoinCode.getTransferCoinCode(), depositCoinCode.getTransferCoinCode(), receiveCoinMin);

        //选取两个最小额中的最大值
        if (NumberValidationUtils.compare(receiveMin, depositMin) > 0) {
            depositMin = receiveMin;
        }

        //原币最大存储额
        String depositMax = swapCoinRange(depositCoinCode, changeType, "max");

        //目标币最大存储额
        String receiveCoinMax = swapCoinRange(receiveCoinCode, changeType, "max");
        //目标币转原币
        String receiveMax = CoinBalanceUtils.transferCoinBalance(priceMap,receiveCoinCode.getTransferCoinCode(),depositCoinCode.getTransferCoinCode(), receiveCoinMax);

        //选取两个最大存储额中最小值
        if (NumberValidationUtils.compare(receiveMax, depositMax) < 0) {
            depositMax = receiveMax;
        }

        if (ObjectUtil.isEmpty(depositMin) || ObjectUtil.isEmpty(depositMax) ) {
            String warnMsg = depositCoinCode.getCoinCode() + "在redis中设置范围异常，depositMax:" + depositMax + ",depositMin:" + depositMin;
            log.error(warnMsg);
            depositMin = "0";
            depositMax = "0";
        }
        String noUseMaxCoinsRange = DataUtils.getConfig(RedisKeyContants.NO_USE_MAIN_COIN_USDT_RANGE);
        List noUseList = Arrays.asList(noUseMaxCoinsRange.split(","));

        String depositMax2 = "";
        Map<String, String> maxCoinsRange = ServiceUtilMS.getManagerUtils().getRedisUtil().hmget(Constants.MAIN_COIN_USDT_RANGE);
        if (maxCoinsRange == null) {
            maxCoinsRange = new HashMap<>();
        }
        String depositCoinsMax = maxCoinsRange.get(depositCoinCode.getTransferCoinCode());
        String receiveCoinsMax =  maxCoinsRange.get(receiveCoinCode.getTransferCoinCode());

//        Map<String, String> fromMaxCoinsRange = ServiceUtilMS.getManagerUtils().getRedisUtil().hmget(Constants.FROM_COIN_USDT_RANGE_MAX);
//        String fromCoinsMax = fromMaxCoinsRange.get(depositCoinCode.getTransferCoinCode());
        if (depositCoinsMax != null && receiveCoinsMax != null
                && !noUseList.contains(depositCoinCode.getCoinCode()) && !noUseList.contains(receiveCoinCode.getCoinCode())){
            String max = depositCoinsMax;
            if (NumberValidationUtils.compare(depositCoinsMax ,receiveCoinsMax) > 0) {
                max = receiveCoinsMax;
            }
            try {
                if(Constants.COIN_CODE_USDT.equals(depositCoinCode.getTransferCoinCode())){
                    depositMax2 = max;
                }else{
                    depositMax2 = CoinBalanceUtils.transferCoinBalance(priceMap, Constants.COIN_CODE_USDT, depositCoinCode.getTransferCoinCode(), max);
                }

                depositMax = depositMax2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else{
            String maxLimitKey = Constants.COIN_RANGE_MAX_LIMIT + receiveCoinCode;
            String maxLimitRMB = ServiceUtilMS.getManagerUtils().getRedisUtil().get(maxLimitKey);
            if (!StringUtils.isEmpty(maxLimitRMB)) {
                String depositlimitMax = "";
                String depositCoinPrice = priceMap.get(depositCoinCode.getTransferCoinCode());
                depositlimitMax = NumberValidationUtils.divide(maxLimitRMB, depositCoinPrice,
                        Constants.SYS_DECIMAL_NUMBER_6);
                if (NumberValidationUtils.compare(depositMax, depositlimitMax) > 0) {
                    depositMax = depositlimitMax;
                }
            }
        }

        // 原币在配置里 优先使用配置里的上限
        JSONObject config = JSONObject.parseObject(DataUtils.getConfig(Constants.FROM_COIN_USDT_RANGE_MAX));
        String fromCoinsMax = "";
        if (config.containsKey(depositCode)) {
            fromCoinsMax = config.getString(depositCode);
        }
        String sourceConfig = DataUtils.getConfig(Constants.FROM_COIN_USDT_RANGE_MAX + "_" + orderDO.getSourceFlag());
        if (!StringUtils.isEmpty(sourceConfig)) {
            JSONObject object = JSONObject.parseObject(sourceConfig);
            if (object.containsKey(depositCode)) {
                fromCoinsMax = object.getString(depositCode);
            }
        }
        if (!StringUtils.isEmpty(fromCoinsMax)) {
            depositMax2 = CoinBalanceUtils.transferCoinBalance(priceMap, Constants.COIN_CODE_USDT, depositCoinCode.getTransferCoinCode(), fromCoinsMax);
            if (NumberValidationUtils.compare(depositMax2, depositMax) < 0) {
                depositMax = depositMax2;
            }
        }

        depositMin = NumberValidationUtils.cutByPoint(depositMin, Constants.SYS_DECIMAL_NUMBER_6);
        depositMax = NumberValidationUtils.cutByPoint(depositMax, Constants.SYS_DECIMAL_NUMBER_6);
        //比较最小值和最大值，避免最小值小于最大值的情况
        if (NumberValidationUtils.compare(depositMin, depositMax) > 0) {
            this.setDepositMin("0");
            this.setDepositMax("0");
            this.setInstantRate("0");
            this.setInstantRateOriginal("0");
            return ;
        }
        if(NumberValidationUtils.compare(depositMin,"0") == 0){
            depositMax = "0";
        }
        String ethfDexCoin = DataUtils.getConfig(Constants.DEX_COIN_ETHF_ORISWAP);
        List<String> ethfDexCoinList = Arrays.asList(ethfDexCoin.split(","));
        if (ethfDexCoinList.contains(depositCoinCode.getCoinCode()) && ethfDexCoinList.contains(receiveCoinCode.getCoinCode())){
            depositMin = CoinBalanceUtils.transferCoinBalance(priceMap, "USDT", depositCoinCode.getTransferCoinCode(), DataUtils.getConfig(Constants.DEX_COIN_ETHF_ORISWAP_DEPOSIT_MIN));
        }

        //链上矿工费
        String chainFee = DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + receiveCoinCode.getCoinCode(), ServiceUtilMS.getManagerUtils());
        List<String> notUpdateCoin = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.NOT_UPDATE_RANGE_COIN).split(",")));
        String arbitrageCoins = ServiceUtilMS.getManagerUtils().getRedisUtil().get(RedisKeyContants.arbitrage_support_coins);
        List<String> arbitrageCoinList = new ArrayList<>(Arrays.asList(arbitrageCoins.split(",")));
        //走dex的币和同种币降低下限
        if ((depositCoinCode.getExSameCoin().contains(receiveCode) ||
                (arbitrageCoinList.contains(depositCoinCode.getTransferCoinCode().toLowerCase()) && arbitrageCoinList.contains(receiveCoinCode.getTransferCoinCode().toLowerCase()))) &&
                !(notUpdateCoin.contains(depositCode) || notUpdateCoin.contains(receiveCode)) && !isExCoin(depositCode)) {
            //下限计算(目标币的矿工费折合U * 2倍，和5U比较，谁大取谁，作为范围下限)
            if (!StringUtils.isEmpty(chainFee)) {
                String dexDepositMinConfig = DataUtils.getConfig(Constants.DEX_COIN_DEPOSIT_MIN);
                String dexDepositMinMultipleConfig = DataUtils.getConfig(Constants.DEX_COIN_DEPOSIT_MIN_MULTIPLE);
                String multiply = NumberValidationUtils.multiply(
                        CoinBalanceUtils.transferCoinBalance(priceMap, receiveCoinCode.getTransferCoinCode(), "USDT", chainFee),
                        dexDepositMinMultipleConfig, Constants.NUMBER_6);
                if (NumberValidationUtils.compare(dexDepositMinConfig, multiply) >= 0) {
                    depositMin = CoinBalanceUtils.transferCoinBalance(priceMap, "USDT", depositCoinCode.getTransferCoinCode(), dexDepositMinConfig);
                } else {
                    depositMin = CoinBalanceUtils.transferCoinBalance(priceMap, "USDT", depositCoinCode.getTransferCoinCode(), multiply);
                }
            }
        }

        if (!StringUtils.isEmpty(orderDO.getSource()) && orderDO.getSource().equals("small")) {
            String depositMaxSmall = DataUtils.getConfig(Constants.PLATFORM_SCAN_CONFIRM_LIMIT);
            String depositMaxUsdt = CoinBalanceUtils.transferCoinBalance(priceMap, depositCoinCode.getTransferCoinCode(), "USDT", depositMax);
            if (NumberValidationUtils.compare(depositMaxUsdt, depositMaxSmall) > 0) {
                depositMax = CoinBalanceUtils.transferCoinBalance(priceMap, "USDT", depositCoinCode.getTransferCoinCode(), depositMaxSmall);
            }
        }

        if ("swft-ad".equals(orderDO.getSourceFlag()) || (!isExCoin(depositCode) && !isExWithdrawalCoin(receiveCode) && !StringUtils.isEmpty(chainFee))) {
            String smallCoins = DataUtils.getConfig(Constants.SMALL_AMT_SYMBOLS);
            String smallAmt = DataUtils.getConfig(Constants.SMALL_AMT_RANGE_LOW);
            if (!StringUtils.isEmpty(smallCoins) && !StringUtils.isEmpty(smallAmt)) {
                List<String> coins = new ArrayList<>(Arrays.asList(smallCoins.split(",")));
                for (String coin : coins) {
                    String lowerCaseA = depositCoinCode.getTransferCoinCode().toLowerCase();
                    String lowerCaseB = receiveCoinCode.getTransferCoinCode().toLowerCase();
                    if (coin.equals(lowerCaseA + "_" + lowerCaseB) || coin.equals(lowerCaseB + "_" + lowerCaseA)) {
                        String min = CoinBalanceUtils.transferCoinBalance(priceMap, "USDT", depositCode, smallAmt);
                        String chainFees = CoinBalanceUtils.transferCoinBalance(priceMap, receiveCode, depositCode, chainFee);
                        if (NumberValidationUtils.compare(min, chainFees) > 0) {
                            depositMin = min;
                        }
                        break;
                    }
                }
            }
        }


        this.setDepositMin(depositMin);
        // 最大存储额
        this.setDepositMax(depositMax);

        //在redis中配置取第几批次的汇率，如果redis中未配置，默认为深度为3的批次的汇率
        String dealKey = ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.DEAL_BATCH_NO);
        if (StringUtils.isEmpty(dealKey)) {
            dealKey = "3";
        }

        //modify by 郑明亮 2018年10月29日17:22:46  单个币种深度覆盖全局深度
        String depositCoinDepthKey =ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.DEAL_BATCH_NO + depositCoinCode.getTransferCoinCode());
        if (!StringUtils.isEmpty(depositCoinDepthKey)) {
            dealKey = depositCoinDepthKey;
        }
        // 汇率
        String instantRate = depth.getJSONArray(dealKey).getString(1);

        // 注释不用逻辑
//        List<String> notPushList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNotPushCodes();
//        if (notPushList.contains(depositCoinCode.getCoinCode()) || notPushList.contains(receiveCoinCode.getCoinCode())) {
//            // 不推送的币种
//            String notPushCode = depositCoinCode.getCoinCode();
//            if (notPushList.contains(receiveCoinCode.getCoinCode())) {
//                notPushCode = receiveCoinCode.getCoinCode();
//            }
//            String instantRateTmp = instantRate;
//            String deductFee = ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.TRADE_DEDUCT_FEE_PRE + notPushCode);
//            if (StringUtils.isEmpty(deductFee)) {
//                deductFee = "0.05";
//            }
//            String receiveFee = NumberValidationUtils.subtract("1", deductFee, 6);
//            instantRate = NumberValidationUtils.multiply(instantRate, receiveFee, Constants.SYS_DECIMAL_NUMBER_18);
//            if (NumberValidationUtils.compare(instantRate, instantRateTmp) > 0) {
//                log.error("MarketInfoDO ERROR: " + notPushCode + "汇率处理错误。instantRateTmp:" + instantRateTmp
//                        + ",instantRate:" + instantRate);
//            }
//        }


        // 汇率降低
        String transactionFee = DataUtils.getConfig(Constants.TRANSACTION_RATE + "_" + orderDO.getSourceFlag());
        if (StringUtils.isEmpty(transactionFee)) {
            transactionFee = DataUtils.getConfig(Constants.TRANSACTION_RATE);
        }
        if (!StringUtils.isEmpty(transactionFee) && !(depositCoinCode.getTransferCoinCode().equals(receiveCoinCode.getTransferCoinCode()))){
            String receiveFee = NumberValidationUtils.subtract("1", transactionFee, 6);
            instantRate = NumberValidationUtils.multiply(receiveFee, instantRate, Constants.SYS_DECIMAL_NUMBER_18);
        }

        // 部分渠道原币种汇率调整
        String sourceFlagConfig = DataUtils.getConfig(Constants.SOURCE_COIN_RAISE_FEERATE + "_" + orderDO.getSourceFlag());
        if (!StringUtils.isEmpty(sourceFlagConfig) && !(depositCoinCode.getTransferCoinCode().equals(receiveCoinCode.getTransferCoinCode()))) {
            JSONObject raiseFeerateJson = JSONObject.parseObject(sourceFlagConfig);
            String raiseFeerate = raiseFeerateJson.getString(depositCoinCode.getCoinCode());
            if (!StringUtils.isEmpty(raiseFeerate)){
                instantRate = NumberValidationUtils.multiply(instantRate, raiseFeerate, Constants.SYS_DECIMAL_NUMBER_18);
            }
        }

        // 部分币对汇率提高
        String coinsConfig = DataUtils.getConfig(Constants.SPECIAL_COIN_RAISE_FEERATE + "_" + orderDO.getSourceFlag());
        if (StringUtils.isEmpty(coinsConfig)) {
            coinsConfig = DataUtils.getConfig(Constants.SPECIAL_COIN_RAISE_FEERATE);
        }
        if (!StringUtils.isEmpty(coinsConfig) && !(depositCoinCode.getTransferCoinCode().equals(receiveCoinCode.getTransferCoinCode()))) {
            JSONArray array = JSONArray.parseArray(coinsConfig);
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsonObject = array.getJSONObject(i);
                String coins = jsonObject.getString("coins");
                List<String> coinsList = new ArrayList<>(Arrays.asList(coins.split(",")));
                if (coinsList.contains(depositCoinCode.getTransferCoinCode()) && coinsList.contains(receiveCoinCode.getTransferCoinCode())) {
                    String rate = jsonObject.getString("rate");
                    instantRate = NumberValidationUtils.multiply(instantRate, rate, Constants.SYS_DECIMAL_NUMBER_18);
                    break;
                }
            }
        }

        if (depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEGALAXY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_BABYBNB_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TGDY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TADP_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEMARS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PIG_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEEARTH) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEBTC_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PAPEL_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_MTT_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_POLYBABYDOGE_MATIC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAVE_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TXS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_FWC_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_KREME_KRC20)
        ) {
            this.setInstantRate(NumberValidationUtils.cutByPoint(instantRate, Constants.SYS_DECIMAL_NUMBER_18));
        } else {
            this.setInstantRate(NumberValidationUtils.cutByPoint(instantRate, Constants.SYS_DECIMAL_NUMBER_12));
        }

        // 存币价格、速币价格、手续费率
        String depositPrice;
        if(!ObjectUtil.isEmpty(priceMap) && priceMap.containsKey(depositCoinCode.getTransferCoinCode())){
            depositPrice = priceMap.get(depositCoinCode.getTransferCoinCode());
        }else {
            depositPrice = "0";
        }

        String swftcPrice = priceMap.get(Constants.COIN_CODE_SWFTC);
        String swftcRate = ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.SWFT_COIN_FEE_RATE);
        if (!StringUtils.isEmpty(changeType) && (OrderDO.ChangeTypeEnum.limit.equals(changeType) ||OrderDO.ChangeTypeEnum.limited.equals(changeType))) {
            String swftcLimitRate =  ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.SWFT_COIN_LIMIT_FEE_RATE);
            if (!StringUtils.isEmpty(swftcLimitRate)) {
                swftcRate = swftcLimitRate;
            }
        }
        if (!StringUtils.isEmpty(orderDO.getUserDO())
                && orderDO.getUserDO().isLogin()
                && !StringUtils.isEmpty(orderDO.getUserDO().getUserNo())) {

            String tradeFee = ServiceUtilMS.getManagerUtils().getRedisUtil().hget(Constants.TRADE_USER_FEE_LIST, orderDO.getUserDO().getUserNo());
            if (!StringUtils.isEmpty(tradeFee) && NumberValidationUtils.isCoinAmt( tradeFee)) {
                swftcRate = tradeFee;
            }
        }
        // 获取速币手续费
        String minerFee = buildMinerFee(depositPrice, swftcPrice, swftcRate);
        if (minerFee.equals("0") || new Double(minerFee) <= 0) {
            minerFee = "0.0001";
        }
        // 汇率降低配置
        String reduceRate = DataUtils.getConfig(Constants.REDUCE_INSTANT_RATE, ServiceUtilMS.getManagerUtils());
        reduceRate = StringUtils.isEmpty(reduceRate) ? "0" : reduceRate;
        String reduceRateNum = NumberValidationUtils.subtract("1", reduceRate, Constants.SYS_DECIMAL_NUMBER_12);
        if (depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEGALAXY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_BABYBNB_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TGDY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TADP_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEMARS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PIG_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEEARTH) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEBTC_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PAPEL_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_MTT_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_POLYBABYDOGE_MATIC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAVE_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TXS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_FWC_BSC)
                || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_KREME_KRC20)
        ) {
            this.setInstantRate(NumberValidationUtils.multiply(reduceRateNum, instantRate, Constants.SYS_DECIMAL_NUMBER_18));
        } else {
            this.setInstantRate(NumberValidationUtils.multiply(reduceRateNum, instantRate, Constants.SYS_DECIMAL_NUMBER_12));
        }

        this.setReceiveCoinFee(DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + receiveCoinCode.getCoinCode(), ServiceUtilMS.getManagerUtils()));
        this.setMinerFee(minerFee);
        // 燃烧币，降低汇率
        String configCode = Constants.BURN_COIN_RATE + depositCoinCode.getCoinCode();
        String configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (!StringUtils.isEmpty(configVal)) {
            if (depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEGALAXY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_BABYBNB_BSC)
                    || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TGDY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TADP_BSC)
                    || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEMARS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PIG_BSC)
                    || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEEARTH) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEBTC_BSC)
                    || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PAPEL_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_MTT_BSC)
                    || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_POLYBABYDOGE_MATIC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAVE_BSC)
                    || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TXS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_FWC_BSC)
            ) {
                this.setInstantRate(NumberValidationUtils.multiply(configVal, instantRate, Constants.SYS_DECIMAL_NUMBER_18));
            } else {
                this.setInstantRate(NumberValidationUtils.multiply(configVal, instantRate, Constants.SYS_DECIMAL_NUMBER_12));
            }
        }


        // 需要额外收取手续费的币种
        String raiseFeerateConfig = DataUtils.getConfig(Constants.SOURCE_COIN_RAISE_FEERATE);
        JSONObject raiseFeerateJson = JSONObject.parseObject(raiseFeerateConfig);
        String raiseFeerate = raiseFeerateJson.getString(depositCoinCode.getCoinCode());
        if (!StringUtils.isEmpty(raiseFeerate)){
            this.setInstantRate(NumberValidationUtils.multiply(this.getInstantRate(), raiseFeerate, Constants.SYS_DECIMAL_NUMBER_18));
        }

        // 添加新字段
        String depositFeeRate = Constants.RateDepositCoinFee;
        String depositFeeRateConfig = DataUtils.getConfig(Constants.DEPOSIT_COIN_FEE_RATE);
        if (!StringUtils.isEmpty(depositFeeRateConfig)) {
            depositFeeRate = depositFeeRateConfig;
        }
        if (!StringUtils.isEmpty(orderDO.getSourceFlag())) {
            String otherPlatformFeeRate = "";
            // 优先获取币种费率
            String specialCoinFeeRate = DataUtils.getConfig(Constants.SPECIAL_COIN_FEE_RATE + "_" + orderDO.getSourceFlag());
            if (!StringUtils.isEmpty(specialCoinFeeRate)) {
                JSONObject specialCoinFee = JSONObject.parseObject(specialCoinFeeRate);

                if (specialCoinFee.containsKey(orderDO.getDepositCoinCode().getCoinCode()) && specialCoinFee.containsKey(orderDO.getReceiveCoinCode().getCoinCode())) {
                    String depositCoinCodeFee = specialCoinFee.getString(orderDO.getDepositCoinCode().getCoinCode());
                    String receiveCoinCodeFee = specialCoinFee.getString(orderDO.getReceiveCoinCode().getCoinCode());
                    if (NumberValidationUtils.compare(depositCoinCodeFee, receiveCoinCodeFee) > 0) {
                        otherPlatformFeeRate = depositCoinCodeFee;
                    } else {
                        otherPlatformFeeRate = receiveCoinCodeFee;
                    }
                } else if (specialCoinFee.containsKey(depositCode)) {
                    otherPlatformFeeRate = specialCoinFee.getString(depositCode);
                } else if (specialCoinFee.containsKey(receiveCode)) {
                    otherPlatformFeeRate = specialCoinFee.getString(receiveCode);
                }
            }

            if (StringUtils.isEmpty(otherPlatformFeeRate)) {
                otherPlatformFeeRate = DataUtils.getConfig(Constants.DEPOSIT_COIN_FEE_RATE + "_" + orderDO.getSourceFlag());
            }

            String detailedCoinFeeRate = DataUtils.getConfig(Constants.DETAILED_COIN_FEE_RATE);
            if (!StringUtils.isEmpty(detailedCoinFeeRate)) {
                JSONObject detailedCoinFee = JSONObject.parseObject(detailedCoinFeeRate);
                if (detailedCoinFee.containsKey(orderDO.getSourceFlag())) {
                    JSONObject coinFeeConfig = detailedCoinFee.getJSONObject(orderDO.getSourceFlag());
                    String coinFlag = orderDO.getDepositCoinCode().getCoinCode() + "," + orderDO.getReceiveCoinCode().getCoinCode();
                    if (coinFeeConfig.containsKey(coinFlag)) {
                        JSONObject amtFeeConfig = coinFeeConfig.getJSONObject(coinFlag);
                        Set<String> amtConfig = amtFeeConfig.keySet();
                        String depositAmt = CoinBalanceUtils.transferCoinBalance(orderDO.getDepositCoinCode().getCoinCode(), "USDT", orderDO.getDepositCoinAmt());
                        for (String amt : amtConfig) {
                            String[] split = amt.split(",");
                            if (NumberValidationUtils.isWithinInterval(depositAmt,split[0], split[1])) {
                                otherPlatformFeeRate = amtFeeConfig.getString(amt);
                            }
                        }
                    }
                }
            }


            String sourceFlag = orderDO.getSourceFlag();
            String noFeeSource = DataUtils.getConfig(Constants.SWAP_INNER_COIN_NO_FEE_BY + sourceFlag,false);

            if(!StringUtils.isEmpty(otherPlatformFeeRate)){
                depositFeeRate = otherPlatformFeeRate;
                if (!StringUtils.isEmpty(noFeeSource)){
                    JSONObject noFeeSourceFlagJson = JSONObject.parseObject(noFeeSource);
                    String noFeeSourceCoinCode = noFeeSourceFlagJson.getString("coinCode");
                    List noFeeSourceCoinCodeList = Arrays.asList(noFeeSourceCoinCode.split(","));
                    if (noFeeSourceCoinCodeList.contains(depositCode) && noFeeSourceCoinCodeList.contains(receiveCode)){
                        depositFeeRate = noFeeSourceFlagJson.getString("fee");
                    }
                }

            }
        }
        this.setDepositCoinFeeRate(depositFeeRate);
        // 链上旷工费
//        String chainFee = DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + receiveCoinCode.getCoinCode(), ServiceUtilMS.getManagerUtils());
        this.setChainFee(chainFee);


        // 渠道不为空，判断合法性
        String configUSDT = DataUtils.getConfig(Constants.THIRD_KYC_AMT_USDT + "_" + orderDO.getSourceFlag(), ServiceUtilMS.getManagerUtils());
        if(ObjectUtil.isEmpty(configUSDT)){
            configUSDT = DataUtils.getConfig(Constants.THIRD_KYC_AMT_USDT, ServiceUtilMS.getManagerUtils());;
        }

        //渠道额度USDT转原币
        String configUSDTMax = CoinBalanceUtils.transferCoinBalance(priceMap,"USDT",
                depositCoinCode.getTransferCoinCode(), configUSDT);
        //选取两个最大存储额中最小值
        configUSDTMax = NumberValidationUtils.multiply(configUSDTMax, "0.95", Constants.SYS_DECIMAL_NUMBER_6);
        if (NumberValidationUtils.compare(configUSDTMax, this.getDepositMax()) < 0) {
            depositMax = configUSDTMax;
            this.setDepositMax(depositMax);
        }


        // 2023/06/26 新增渠道额度配置 区分于kyc额度
        String configToUSDT = DataUtils.getConfig(Constants.THIRD_EXCHANGE_UPPER_LIMIT + "_" + orderDO.getSourceFlag(), ServiceUtilMS.getManagerUtils());
        if(ObjectUtil.isEmpty(configToUSDT)){
            configToUSDT = DataUtils.getConfig(Constants.THIRD_EXCHANGE_UPPER_LIMIT, ServiceUtilMS.getManagerUtils());
        }

        if (!StringUtils.isEmpty(configToUSDT)){
            //渠道额度USDT转原币
            String configToUSDTMax = CoinBalanceUtils.transferCoinBalance(priceMap,"USDT",
                    depositCoinCode.getTransferCoinCode(), configToUSDT);
            //选取两个最大存储额中最小值
            if (NumberValidationUtils.compare(configToUSDTMax, configUSDTMax) < 0) {
                depositMax = configToUSDTMax;
                this.setDepositMax(depositMax);
            }
        }

        if (StringUtils.isEmpty(orderDO.getSourceFlag())) {
            // 渠道没有配置特殊额度，返回
            // 减掉矿工费前存入原始汇率
            this.setInstantRateOriginal(this.instantRate);
            // dex 的币汇率减去矿工费
            this.setInstantRate(dexGasPrice(orderDO, this.instantRate));
            // 判断汇率是不是为负数
            if (NumberValidationUtils.compare(this.getInstantRate(), "0") < 0){
                this.setInstantRate("0");
            }
            return ;
        }


////        // 判断是不是大币
//        if (!StringUtils.isEmpty(maxCoinsRange.get(depositCoinCode.getTransferCoinCode()))
//                && !StringUtils.isEmpty(maxCoinsRange.get(receiveCoinCode.getTransferCoinCode()))) {
//
//            // 计算存币区间
//            configUSDT = NumberValidationUtils.multiply(configUSDT, "0.9", Constants.SYS_DECIMAL_NUMBER_6);
//            String maxRange = CoinBalanceUtils.transferCoinBalance(priceMap, Constants.COIN_CODE_USDT, depositCoinCode.getTransferCoinCode(), configUSDT);
//            //选取两个最大存储额中最小值
//            if (NumberValidationUtils.compare(maxRange, this.getDepositMax()) < 0) {
//                this.setDepositMax(maxRange);
//            }
//        }


        if(!ObjectUtil.isEmpty(walletAddress)){
            UserAccountThirdPO entity = ServiceUtilMS.getManagerUtils().getUserAccountThirdMapper().findByUserNo(walletAddress);
            String bigCustomerQuota = DataUtils.getConfig(Constants.BIG_CUSTOMER_QUOTA_USDT);
            String bigCustomerQuotaCoinCode = DataUtils.getConfig(Constants.BIG_CUSTOMER_QUOTA_COIN_CODE);
            if (!StringUtils.isEmpty(entity)
                    && entity.getSourceFlag().equals(Constants.BIG_CUSTOMER_widgetVip)
                    && entity.getKycState().equals(Constants.FLAG_Y)
                    && bigCustomerQuotaCoinCode.contains(depositCoinCode.getTransferCoinCode())
                    && bigCustomerQuotaCoinCode.contains(receiveCoinCode.getTransferCoinCode())){
                depositMax = CoinBalanceUtils.transferCoinBalance(priceMap,Constants.COIN_CODE_USDT, depositCoinCode.getTransferCoinCode(), bigCustomerQuota);
                this.setDepositMax(depositMax);
            }
        }

        //渠道定制汇率
        String specialSource = DataUtils.getConfig(RedisKeyContants.SPECIAL_INSTANT_RATE_SOURCE, ServiceUtilMS.getManagerUtils());
        if (!StringUtils.isEmpty(specialSource) && Arrays.asList(specialSource.split(",")).contains(orderDO.getSourceFlag())) {
            String specialRate = DataUtils.getConfig(RedisKeyContants.SPECIAL_SOURCE_INSTANT_RATE, ServiceUtilMS.getManagerUtils());
            if (!StringUtils.isEmpty(specialRate) && NumberValidationUtils.isPositiveDecimal(specialRate)){
                if (depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEGALAXY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_BABYBNB_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TGDY_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TADP_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEMARS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PIG_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEEARTH) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAFEBTC_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_PAPEL_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_MTT_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_POLYBABYDOGE_MATIC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_SAVE_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_TXS_BSC) || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_FWC_BSC)
                        || depositCoinCode.getCoinCode().equals(Constants.COIN_CODE_KREME_KRC20)
                ) {
                    this.setInstantRate(NumberValidationUtils.multiply(this.getInstantRate(),
                            NumberValidationUtils.subtract("1", specialRate, Constants.NUMBER_6), Constants.SYS_DECIMAL_NUMBER_18));
                } else {
                    this.setInstantRate(NumberValidationUtils.multiply(this.getInstantRate(),
                            NumberValidationUtils.subtract("1", specialRate, Constants.NUMBER_6), Constants.SYS_DECIMAL_NUMBER_12));
                }
            }
        }
        // 减掉矿工费前存入原始汇率
        this.setInstantRateOriginal(this.instantRate);
        // dex 的币汇率减去矿工费
        this.setInstantRate(dexGasPrice(orderDO, this.instantRate));
        // 判断汇率是不是为负数
        if (NumberValidationUtils.compare(this.getInstantRate(), "0") < 0){
            this.setInstantRate("0");
        }
    }

    public MarketInfoDO() {

    }


    private String buildMinerFee(String depositPrice, String swftcPrice, String swftcRate) {
        if(StringUtils.isEmpty(depositPrice)){
            depositPrice = "0";
        }
        // 按照万分之五计算后的速币费用
        String swftcFee = NumberValidationUtils.multiply(depositPrice, swftcRate, Constants.SYS_DECIMAL_NUMBER_18);
        return NumberValidationUtils.divide(swftcFee, swftcPrice, Constants.SYS_DECIMAL_NUMBER_18);
    }

    public static String swapCoinRange(CoinDO coinCodeDO, OrderDO.ChangeTypeEnum changType, String rangeField) {
        String coinCodeTransfer = coinCodeDO.getTransferCoinCode();
        String coinRange = Constants.COIN_RANGE;
        ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();
        String depositRange = "";
        String depositUSDTRange = "";
        String coinRangeKey = "";
        if (DataUtils.orEquals(changType, OrderDO.ChangeTypeEnum.simple, OrderDO.ChangeTypeEnum.limit, OrderDO.ChangeTypeEnum.limited)) {
            if (rangeField.equals("min")) {
                coinRangeKey = coinRange + coinCodeDO.getCoinCode();
                depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinSimple);
                depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinSimpleUSDT);
                if (StringUtils.isEmpty(depositRange)) {
                    coinRangeKey = coinRange + coinCodeTransfer;
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinSimple);
                    depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinSimpleUSDT);
                }
                if (updateScope(coinRangeKey, depositUSDTRange, depositRange, Constants.depositMinSimple, coinCodeDO, managerUtils)) {
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinSimple);
                }
            } else {
                coinRangeKey = coinRange + coinCodeDO.getCoinCode();
                depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxSimple);
                depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxSimpleUSDT);
                if (StringUtils.isEmpty(depositRange)) {
                    coinRangeKey = coinRange + coinCodeTransfer;
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxSimple);
                    depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxSimpleUSDT);
                }
                if (updateScope(coinRangeKey, depositUSDTRange, depositRange, Constants.depositMaxSimple, coinCodeDO, managerUtils)) {
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxSimple);
                }
            }
        }
        if (StringUtils.isEmpty(depositRange)) {
            if (rangeField.equals("min")) {
                coinRangeKey = coinRange + coinCodeDO.getCoinCode();
                depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMin);
                depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinUSDT);

                if (StringUtils.isEmpty(depositRange)) {
                    coinRangeKey = coinRange + coinCodeTransfer;
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMin);
                    depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMinUSDT);
                }
                if (updateScope(coinRangeKey, depositUSDTRange, depositRange, Constants.depositMin, coinCodeDO, managerUtils)) {
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMin);
                }
            } else {
                coinRangeKey = coinRange + coinCodeDO.getCoinCode();
                depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMax);
                depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxUSDT);
                if (StringUtils.isEmpty(depositRange)) {
                    coinRangeKey = coinRange + coinCodeTransfer;
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMax);
                    depositUSDTRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMaxUSDT);
                }

                if (updateScope(coinRangeKey, depositUSDTRange, depositRange, Constants.depositMax, coinCodeDO, managerUtils)) {
                    depositRange = managerUtils.getRedisUtil().hget(coinRangeKey, Constants.depositMax);
                }

            }
        }
        return depositRange;
    }

    private static Boolean updateScope (String coinRangeKey, String depositUSDTRange, String depositRange,  String type, CoinDO coinCodeDO, ManagerUtils managerUtils) {
        try {
            String config = DataUtils.getConfig(Constants.COIN_RANGE_FLOAT);
            String depositUSDT = CoinBalanceUtils.transferCoinBalance(coinCodeDO.getTransferCoinCode(), Constants.COIN_CODE_USDT, depositRange);
            if (!StringUtils.isEmpty(depositUSDT) && !StringUtils.isEmpty(depositUSDTRange)) {
                if (NumberValidationUtils.compare(depositUSDTRange, depositUSDT) > 0) {
                    String subtract = NumberValidationUtils.subtract(depositUSDTRange, depositUSDT, Constants.NUMBER_6);
                    if (NumberValidationUtils.compare(subtract, config) > 0) {
                        String s = CoinBalanceUtils.transferCoinBalance(Constants.COIN_CODE_USDT, coinCodeDO.getTransferCoinCode(), depositUSDTRange);
                        if (!StringUtils.isEmpty(s)) {
                            managerUtils.getRedisUtil().hset(coinRangeKey, type, s);
                            return true;
                        }
                    }
                } else {
                    String subtract = NumberValidationUtils.subtract(depositUSDT, depositUSDTRange, Constants.NUMBER_6);
                    if (NumberValidationUtils.compare(subtract, config) > 0) {
                        String s = CoinBalanceUtils.transferCoinBalance(Constants.COIN_CODE_USDT, coinCodeDO.getTransferCoinCode(), depositUSDTRange);
                        if (!StringUtils.isEmpty(s)) {
                            managerUtils.getRedisUtil().hset(coinRangeKey, type, s);
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("MarketInfoDO.updateScope has error ", e);
        }
        return false;
    }

    private void xmrMarketInfo(CoinDO depositCoinCode, CoinDO receiveCoinCode, OrderDO orderDO){
        this.setReceiveCoinFee(DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + receiveCoinCode.getCoinCode(), ServiceUtilMS.getManagerUtils()));
        this.setChainFee(this.getReceiveCoinFee());
        this.setDepositCoinFeeRate(Constants.RateDepositCoinFee);
        this.setMinerFee("0.0001");
        Map<String, String> changenowCoinMap = CoinListUtils.getChangenowCoins();
        if (changenowCoinMap.isEmpty()) {
            return;
        }
        if (!changenowCoinMap.containsKey(depositCoinCode.getCoinCode()) ||
                !changenowCoinMap.containsKey(receiveCoinCode.getCoinCode())) {
            return;
        }
        String changenowKey = DataUtils.getConfig(Constants.CHANGENOW_KEY);
        String changenowFrom = changenowCoinMap.get(depositCoinCode.getCoinCode());
        String changenowTo = changenowCoinMap.get(receiveCoinCode.getCoinCode());

        MinAmount minAmount = ChangenowClient.minAmount(changenowFrom,changenowTo,changenowKey);
        if (minAmount == null) {
            return;
        }
        Estimated estimated = ChangenowClient.estimated(changenowCoinMap.get(depositCoinCode.getCoinCode()),changenowCoinMap.get(receiveCoinCode.getCoinCode()),orderDO.getDepositCoinAmt(), changenowKey);
        if (estimated == null) {
            return;
        }
        String depositMin = String.valueOf(minAmount.getMinAmount());
        //获取最大值
        String depositMax = "";
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        Map<String, String> maxCoinsRange = ServiceUtilMS.getManagerUtils().getRedisUtil().hmget(Constants.MAIN_COIN_USDT_RANGE);
        if (maxCoinsRange == null) {
            maxCoinsRange = new HashMap<>();
        }
        String depositCoinsMax = maxCoinsRange.get(depositCoinCode.getTransferCoinCode());
        if(depositCoinsMax != null ){
            try {
                if(!Constants.COIN_CODE_USDT.equals(depositCoinCode.getTransferCoinCode())){
                    depositMax = CoinBalanceUtils.transferCoinBalance(priceMap, Constants.COIN_CODE_USDT, depositCoinCode.getTransferCoinCode(), depositMax);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (StrUtil.isEmpty(depositMax) || NumberValidationUtils.compare(depositMin, depositMax) > 0) {
            depositMax = String.valueOf(minAmount.getMinAmount() * 1000);
        }
        this.setDepositMin(depositMin);
        this.setDepositMax(depositMax);
        this.setInstantRate(NumberValidationUtils.divide(String.valueOf(estimated.getEstimatedAmount()), orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12));
    }

    private String dexGasPrice(OrderDO orderDO, String rate){
        String instantRate = rate;
        try {
            String coinWhiteList = DataUtils.getConfig("COIN_WHITE_LIST");
            List<String> whiteList = new ArrayList<String>(Arrays.asList(coinWhiteList.split(",")));
            if (whiteList.contains(orderDO.getDepositCoinCode().getCoinCode()) || whiteList.contains(orderDO.getReceiveCoinCode().getCoinCode())){
                return rate;
            }

            String depositCoinCode = orderDO.getDepositCoinCode().getTransferCoinCode();
            String receiverCoinCode = orderDO.getReceiveCoinCode().getTransferCoinCode();
            if (depositCoinCode.equals(receiverCoinCode)){
                String sameCoin = DataUtils.getConfig("EX_SAME_COIN_" + depositCoinCode);
                if (!StringUtils.isEmpty(sameCoin)){
                    List<String> sameCoinList = new ArrayList<String>(Arrays.asList(sameCoin.split(",")));
                    if (sameCoinList.contains(orderDO.getDepositCoinCode().getCoinCode()) && sameCoinList.contains(orderDO.getReceiveCoinCode().getCoinCode())){
                        return rate;
                    }
                }
            }

            JSONObject dexGas = JSONObject.parseObject(DataUtils.getConfig(Constants.DEX_GAS_FEE_LIMIT));

            if (!StringUtils.isEmpty(orderDO.getReceiveCoinCode().getTransferCoinCode())) {
                String arbitrageCoins = ServiceUtilMS.getManagerUtils().getRedisUtil().get(RedisKeyContants.arbitrage_support_coins);
                List<String> arbitrageCoinList = new ArrayList<>(Arrays.asList(arbitrageCoins.split(",")));
                if (arbitrageCoinList.contains(orderDO.getDepositCoinCode().getTransferCoinCode().toLowerCase()) && arbitrageCoinList.contains(orderDO.getReceiveCoinCode().getTransferCoinCode().toLowerCase())) {
                    CoinListPO coinListPO1 = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                    CoinListPO coinListPO2 = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
                    String network1 = coinListPO1.getMainNetwork().toUpperCase();
                    String network2 = coinListPO2.getMainNetwork().toUpperCase();
                    if ("AVAXC".equals(network1)) {
                        network1 = "AVAXCCHAIN";
                    }
                    if ("AVAXC".equals(network2)) {
                        network2 = "AVAXCCHAIN";
                    }
                    String redisGasPrice1 = ServiceUtilMS.getManagerUtils().getRedisUtil().get(network1 + "_GAS_PRICE");
                    String redisGasPrice2 = ServiceUtilMS.getManagerUtils().getRedisUtil().get(network2 + "_GAS_PRICE");
                    String gasLimit1 = dexGas.getString(coinListPO1.getMainNetwork());
                    gasLimit1 = StringUtils.isEmpty(gasLimit1) || gasLimit1.equals("0") ? "150000" : gasLimit1;
                    String gasLimit2 = dexGas.getString(coinListPO2.getMainNetwork());
                    gasLimit2 = StringUtils.isEmpty(gasLimit2) || gasLimit2.equals("0") ? "150000" : gasLimit2;
                    String chanFee1 = "0";
                    String chanFee2 = "0";
                    if (!StringUtils.isEmpty(redisGasPrice1)) {
                         chanFee1 = NumberValidationUtils.divide(
                                NumberValidationUtils.multiply(redisGasPrice1, gasLimit1, Constants.SYS_DECIMAL_NUMBER_12),
                                NumberValidationUtils.pow("10", 18),
                                Constants.SYS_DECIMAL_NUMBER_12
                        );
                    } else if (coinListPO1.getMainNetwork().equals("TRX")){
                        chanFee1 = dexGas.getString(coinListPO1.getMainNetwork());
                        chanFee1 = StringUtils.isEmpty(chanFee1) ? "0" : chanFee1;
                    }
                    if (!StringUtils.isEmpty(redisGasPrice2)) {
                        chanFee2 = NumberValidationUtils.divide(
                                NumberValidationUtils.multiply(redisGasPrice2, gasLimit2, Constants.SYS_DECIMAL_NUMBER_12),
                                NumberValidationUtils.pow("10", 18),
                                Constants.SYS_DECIMAL_NUMBER_12
                        );
                    } else if (coinListPO2.getMainNetwork().equals("TRX")){
                        chanFee2 = dexGas.getString(coinListPO2.getMainNetwork());
                        chanFee2 = StringUtils.isEmpty(chanFee2) ? "0" : chanFee2;
                    }

                    // 获取主币
                    CoinListPO mainCode1 = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectMainCode(coinListPO1.getMainNetwork());
                    CoinListPO mainCode2 = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectMainCode(coinListPO2.getMainNetwork());
                    String chanFeeAmt1 = CoinBalanceUtils.transferCoinBalance(mainCode1.getCoinCode(), orderDO.getReceiveCoinCode().getCoinCode(), chanFee1);
                    chanFeeAmt1 = StringUtils.isEmpty(chanFeeAmt1) ? "0" : chanFeeAmt1;
                    String chanFeeAmt2 = CoinBalanceUtils.transferCoinBalance(mainCode2.getCoinCode(), orderDO.getReceiveCoinCode().getCoinCode(), chanFee2);
                    chanFeeAmt2 = StringUtils.isEmpty(chanFeeAmt2) ? "0" : chanFeeAmt2;

                    String chanFeeAmt = NumberValidationUtils.add(chanFeeAmt1, chanFeeAmt2, Constants.SYS_DECIMAL_NUMBER_12);

                    // 扣除链上矿工费
                    String receiveAmt = NumberValidationUtils.subtract(
                            NumberValidationUtils.multiply(instantRate, orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12),
                            chanFeeAmt,
                            Constants.SYS_DECIMAL_NUMBER_12
                    );
                    // 计算扣除后的汇率
                    instantRate = NumberValidationUtils.divide(receiveAmt, orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12);

                } else if (arbitrageCoinList.contains(orderDO.getDepositCoinCode().getTransferCoinCode().toLowerCase())) {
                    CoinListPO coinListPO = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                    String network = coinListPO.getMainNetwork().toUpperCase();
                    if ("AVAXC".equals(network)) {
                        network = "AVAXCCHAIN";
                    }
                    String redisGasPrice = ServiceUtilMS.getManagerUtils().getRedisUtil().get(network + "_GAS_PRICE");
                    String gasLimit = dexGas.getString(coinListPO.getMainNetwork());
                    gasLimit = StringUtils.isEmpty(gasLimit) || gasLimit.equals("0") ? "150000" : gasLimit;
                    String chanFee = "0";
                    if (!StringUtils.isEmpty(redisGasPrice)) {
                        chanFee = NumberValidationUtils.divide(
                                NumberValidationUtils.multiply(redisGasPrice, gasLimit, Constants.SYS_DECIMAL_NUMBER_12),
                                NumberValidationUtils.pow("10", 18),
                                Constants.SYS_DECIMAL_NUMBER_12
                        );
                    } else if (coinListPO.getMainNetwork().equals("TRX")){
                        chanFee = dexGas.getString(coinListPO.getMainNetwork());
                        chanFee = StringUtils.isEmpty(chanFee) ? "0" : chanFee;
                    }
                    // 获取主币
                    CoinListPO mainCode = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectMainCode(coinListPO.getMainNetwork());
                    String chanFeeAmt = CoinBalanceUtils.transferCoinBalance(mainCode.getCoinCode(), orderDO.getReceiveCoinCode().getCoinCode(), chanFee);
                    chanFeeAmt = StringUtils.isEmpty(chanFeeAmt) ? "0" : chanFeeAmt;
                    // 扣除链上矿工费
                    String receiveAmt = NumberValidationUtils.subtract(
                            NumberValidationUtils.multiply(instantRate, orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12),
                            chanFeeAmt,
                            Constants.SYS_DECIMAL_NUMBER_12
                    );
                    // 计算扣除后的汇率
                    instantRate = NumberValidationUtils.divide(receiveAmt, orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12);

                } else if (arbitrageCoinList.contains(orderDO.getReceiveCoinCode().getTransferCoinCode().toLowerCase())) {
                    CoinListPO coinListPO = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
                    String network = coinListPO.getMainNetwork().toUpperCase();
                    if ("AVAXC".equals(network)) {
                        network = "AVAXCCHAIN";
                    }
                    String redisGasPrice = ServiceUtilMS.getManagerUtils().getRedisUtil().get(network + "_GAS_PRICE");
                    String gasLimit = dexGas.getString(coinListPO.getMainNetwork());
                    gasLimit = StringUtils.isEmpty(gasLimit) || gasLimit.equals("0") ? "150000" : gasLimit;
                    String chanFee = "0";
                    if (!StringUtils.isEmpty(redisGasPrice)) {
                        chanFee = NumberValidationUtils.divide(
                                NumberValidationUtils.multiply(redisGasPrice, gasLimit, Constants.SYS_DECIMAL_NUMBER_12),
                                NumberValidationUtils.pow("10", 18),
                                Constants.SYS_DECIMAL_NUMBER_12
                        );
                    } else if (coinListPO.getMainNetwork().equals("TRX")){
                        chanFee = dexGas.getString(coinListPO.getMainNetwork());
                        chanFee = StringUtils.isEmpty(chanFee) ? "0" : chanFee;
                    }
                    // 获取主币
                    CoinListPO mainCode = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectMainCode(coinListPO.getMainNetwork());
                    String chanFeeAmt = CoinBalanceUtils.transferCoinBalance(mainCode.getCoinCode(), orderDO.getReceiveCoinCode().getCoinCode(), chanFee);
                    chanFeeAmt = StringUtils.isEmpty(chanFeeAmt) ? "0" : chanFeeAmt;
                    // 扣除链上矿工费
                    String receiveAmt = NumberValidationUtils.subtract(
                            NumberValidationUtils.multiply(instantRate, orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12),
                            chanFeeAmt,
                            Constants.SYS_DECIMAL_NUMBER_12
                    );
                    // 计算扣除后的汇率
                    instantRate = NumberValidationUtils.divide(receiveAmt, orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_12);
                }
            }
        } catch (Exception e) {
            log.error("MarketInfoDO.dexGasPrice Exception e : {}", e.getMessage());
        }
        return instantRate;
    }

    private boolean isExCoin(String depositCode){
        boolean flag = false;
        // 3.2 交易所模式
        List<String> platformExNamesList = PlatformExAddressUtils.getPlatformExNames();
        for (String platformExName : platformExNamesList) {
            List<String> coinList = PlatformExAddressUtils.getPlatformExCoins(platformExName);
            if (coinList == null || coinList.size() == 0) {
                continue;
            }
            // 校验币种是否都存在于交易所，查詢配置
            if (coinList.contains(depositCode)) {
                flag = true;
                return flag;
            }
        }

        // 3.3 多交易所模式
        List<String> platformMoreExNames = PlatformExAddressUtils.getPlatformMultiExNames();
        for (String moreExName : platformMoreExNames) {
            List<String> coinList = PlatformExAddressUtils.getPlatformMultiExCoins(moreExName);
            if (coinList == null || coinList.size() == 0) {
                continue;
            }
            // 校验币种是否都存在于交易所，查詢配置
            if (coinList.contains(depositCode)) {
                flag = true;
                return flag;
            }
        }
        return flag;
    }

    private boolean isExWithdrawalCoin(String coinCode){
        boolean flag = false;
        List<String> tibiExNames = PlatformExAddressUtils.getTibiExNames();
        for (String exName : tibiExNames) {
            List<String> coinList = PlatformExAddressUtils.getTibiExCoins(exName);
            if (coinList == null || coinList.size() == 0) {
                continue;
            }
            // 校验币种是否都存在于交易所，查詢配置
            if (coinList.contains(coinCode)) {
                flag = true;
                return flag;
            }
        }
        return flag;
    }
}
