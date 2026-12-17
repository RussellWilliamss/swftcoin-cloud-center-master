package com.swftcoin.swap.infrastructure.converter;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrQuoteReq;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrQuoteResp;
import com.swftcoin.swap.infrastructure.client.dex.req.DexQuoteReq;
import com.swftcoin.swap.infrastructure.client.dex.resp.DexQuoteResp;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;


/**
 * 汇率转换器
 */
@Slf4j
public class RateConverter {


    private ManagerUtils managerUtils;

    private  RedisUtil redisUtil;

    /**
     * 乘数
     */
    private String multiplier= "0.999";

    /**
     * uniswapv2 手续费计算 1 - 0.003 = 0.997
     */
    private String uniSwapServiceCharge = "0.997";

    /**
     * redis 前缀
     */
    private String exMarket= "EX_MARKET_";

    /**
     * redis 币池数量前缀
     */
    private String dexMarket= "DEX_MARKET_";

    private String v3Coin= "v3_coins";
    /**
     * redis 前缀
     */
    private String prefix= "_";

    /**
     * 默认基本币
     */
    private final ArrayList<String> baseCoinList= new ArrayList<String>(){
        {
            add("usdt");
            add("eth");
            add("btc");

        }
    };

    /**
     * 支持的交易对
     */
    private List<String> supportPairList = new ArrayList<>();

    /**
     * 币种
     */
    private String coinA;

    /**
     * 币种
     */
    private String coinB;


    /**
     * 转换前币种
     */
    private String originCoinA;

    /**
     * 转换前币种
     */
    private String originCoinB;


    /**
     * 存币数量
     */
    private String depositAmt;

    /**
     * 渠道
     */
    private String sourceFlag;

    /**
     * 是否开启根据深度计算
     */
    private boolean isCalculateDepth = false;

    /**
     * 深度
     */
    List<Integer> depthCountList = new ArrayList<Integer>(){
        {
            add(1);
            add(3);
            add(5);
            add(10);
            add(20);
        }
    };

    /**
     * 已有的深度,防止深度不存在,会将不存在的深度赋值为已有的深度
     */
    public static Integer depthCountExist = 1;

    /**
     * 初始化
     */
    private void init() {
        initManagerUtils(ServiceUtilMS.getManagerUtils());
        initRedisUtil();
        initSupportPair();
        initIsCalculateDepth();
        depthCountExist = 1;
    }

    private void initIsCalculateDepth() {
        String enable = DataUtils.getConfig(Constants.ENABLE_OPEN_CALCULATE_DEPTH);
        String config = DataUtils.getConfig(Constants.OPEN_CALCULATE_DEPTH_SOURCE);
        String coin = DataUtils.getConfig(Constants.OPEN_CALCULATE_DEPTH_COIN);
//        String coinList = "USDT(BSC),BNB(BSC),ETH,HT(HECO),XRP";
//                String enable = "Y";
//        String config = "swft";

        if(!StringUtils.isEmpty(coin)){
            List<String> coinList = Arrays.asList(coin.split(","));
            if(!coinList.contains(originCoinA) || !coinList.contains(originCoinB)){
                return;
            }
        }

        if(!ObjectUtil.isEmpty(enable)
                && enable.equalsIgnoreCase(Constants.FLAG_Y)
                && !ObjectUtil.isEmpty(depositAmt)
                && !ObjectUtil.isEmpty(sourceFlag)
                && !ObjectUtil.isEmpty(config)
                && Arrays.asList(config.split(",")).contains(sourceFlag)){

            this.isCalculateDepth = true;
        }

    }

    private void initRedisUtil() {
        if(ObjectUtil.isEmpty(this.redisUtil)){
            this.redisUtil = managerUtils.getRedisUtil();
        }
    }

    /**
     * 初始化支持的交易对
     */
    private void initSupportPair() {
//        String exchangeRatePair = managerUtils.getSwapApplicationUtils().getExchangeRatePair();
        String exchangeRatePair = redisUtil.get("exchangeRatePair");
        if(ObjectUtil.isEmpty(exchangeRatePair)){
            exchangeRatePair = "";
        }
        supportPairList = new ArrayList<>(Arrays.asList(exchangeRatePair.split(",")));
    }

    /**
     * 初始化工具类
     * @param managerUtils
     */
    private void initManagerUtils(ManagerUtils managerUtils) {
        if(ObjectUtil.isEmpty(this.managerUtils)
                && !ObjectUtil.isEmpty(managerUtils)){

            this.managerUtils = managerUtils;
        }
    }

    /**
     * 计算币种 to 币种
     *
     * {
     *     "depositCoinCode":"BTC",
     *     "receiveCoinCode":"USDT",
     *     "depth":{
     *         "1":[
     *             0.97766,
     *             47102.869979999996
     *         ],
     *         "3":[
     *             3.9753,
     *             47102.67411880371
     *         ],
     *         "5":[
     *             5.474332,
     *             47102.656619957685
     *         ],
     *         "10":[
     *             6.228532000000001,
     *             47102.61284594191
     *         ],
     *         "20":[
     *             8.142032,
     *             47102.353065017516
     *         ]
     *     },
     *     "timestamp":"2022-03-28 05:39:43.830897"
     * }
     *
     * @return
     */
    public String calculateCoinToCoinRate(){
        //初始化
        init();

        //是否支持
        if(!supportPair(coinA, coinB)){
            return null;
        }

        if(coinA.equalsIgnoreCase(coinB)){
            JSONObject depthJson = new JSONObject();
            depthCountList.forEach(x ->{
                JSONArray jsonArray = new JSONArray();
                jsonArray.add("100000000");
                jsonArray.add("1");
                depthJson.put(String.valueOf(x), jsonArray);
            });
            return executeSuccess(depthJson);
        }


        if (!StringUtils.isEmpty(depositAmt) && !depositAmt.equals("0") && ("rateTest".equals(sourceFlag) || Constants.FLAG_Y.equals(redisUtil.get(Constants.IS_OPEN_NEW_RATE)))) {
            String rate = rateCalculation(depositAmt, originCoinA, originCoinB);
            if (StringUtils.isEmpty(rate)){
                return executeSuccessByDex("0");
            } else {
                return executeSuccessByDex(rate);
            }
        }

        if (isDex(depositAmt, coinA, coinB)){
            //获取池子数量 key
            String rate = executeByDex(originCoinA, originCoinB, depositAmt);
            if (StringUtils.isEmpty(rate)){
                return executeSuccessByDex("0");
            } else {
                return executeSuccessByDex(rate);
            }
        }

        if (isUniSwapV3(depositAmt, coinA, coinB)){
            //获取池子数量 key
            String rate = executeByUniSwapV3(originCoinA, originCoinB, depositAmt);
            if (StringUtils.isEmpty(rate)){
                return executeSuccessByDex("0");
            } else {
                return executeSuccessByDex(rate);
            }
        }

        if (isUniSwapV2(depositAmt)){
            String rate = "";
            //获取池子数量 key
            String dexMarketInfo = getDexMarketKey(coinA, coinB);
            if (!ObjectUtil.isEmpty(dexMarketInfo)) {
                rate = executeByUniSwapV2(dexMarketInfo, coinA, coinB, depositAmt);
            } else {
                rate = executeByBaseCoinAndDex();
            }
            if (!StringUtils.isEmpty(rate)) {
                return executeSuccessByDex(rate);
            }
        }

        //获取深度 key
        String exMarkeInfo = getExMarketKey(coinA, coinB);
        if(!ObjectUtil.isEmpty(exMarkeInfo)){
            //直接换算
            return executeNormal(exMarkeInfo, coinA, coinB);
        }

        //需要通过基本币
        return executeByBaseCoin();
    }


    /**
     * 设置异常
     * {
     *     "depositCoinCode":"BTC",
     *     "receiveCoinCode":"USDT",
     *     "depth":{
     *         "1":[
     *             0,
     *             0
     *         ],
     *         "3":[
     *             0,
     *             0
     *         ],
     *         "5":[
     *             0,
     *             0
     *         ],
     *         "10":[
     *             0,
     *             0
     *         ],
     *         "20":[
     *             0,
     *             0
     *         ]
     *     },
     *     "timestamp":"2022-03-28 05:39:43.830897"
     * }
     */
    private String executeError(JSONObject depthJson) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("depositCoinCode", coinA);
        jsonObject.put("receiveCoinCode", coinB);

        depthJson.put("1", new Integer[]{0, 0});
        depthJson.put("3", new Integer[]{0, 0});
        depthJson.put("5", new Integer[]{0, 0});
        depthJson.put("10", new Integer[]{0, 0});
        depthJson.put("20", new Integer[]{0, 0});

        jsonObject.put("depth", depthJson);
        log.error("RateConverter  execute error, depthJson is {} ", jsonObject.toJSONString());
        return jsonObject.toJSONString();
    }

    private String executeSuccess(JSONObject depthJson) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("depositCoinCode", coinA);
        jsonObject.put("receiveCoinCode", coinB);
        jsonObject.put("depth", depthJson);
        return jsonObject.toJSONString();
    }


    private String executeSuccessByDex(String rate) {
        JSONObject depth = new JSONObject();
        for (int i = 0; i < depthCountList.size(); i++) {
            Integer depthCount = depthCountList.get(i);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(rate);
            jsonArray.add(rate);
            depth.put(String.valueOf(depthCount), jsonArray);
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("depositCoinCode", coinA);
        jsonObject.put("receiveCoinCode", coinB);
        jsonObject.put("depth", depth);
        return jsonObject.toJSONString();
    }

    private String executeByDex(String originCoinA, String originCoinB, String depositAmt){
        String rate = "";
        try {
            String dexCoins = DataUtils.getConfig(Constants.DEX_RATE_COIN);
            List<String> coins = new ArrayList<>(Arrays.asList(dexCoins.split(",")));

            if (coins.contains(coinA) && coins.contains(coinB)) {
                CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
                CoinListPO fromCoin = coinListMapper.selectByCoinCode(originCoinA);
                CoinListPO toCoin = coinListMapper.selectByCoinCode(originCoinB);

                String dexName = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE_NAME);
                JSONObject dexNameJson = JSONObject.parseObject(dexName);
                String channel = dexNameJson.getString(fromCoin.getMainNetwork());

                String v3Config = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE);
                JSONObject coinsJson = JSONObject.parseObject(v3Config);
                String middleCode = coinsJson.getString(fromCoin.getMainNetwork());
                if (StringUtils.isEmpty(middleCode)) {
                    return rate;
                }
                String fromTokenAddress = fromCoin.getContact();
                if (StringUtils.isEmpty(fromTokenAddress)) {
                    fromTokenAddress = fromCoin.getNftContact();
                }
                CoinListPO middleCoin = coinListMapper.selectByCoinCode(middleCode);
                String toTokenAddress = middleCoin.getContact();
                if (StringUtils.isEmpty(toTokenAddress)) {
                    toTokenAddress = middleCoin.getNftContact();
                }
                String fromTokenAmt = NumberValidationUtils.multiply(depositAmt, NumberValidationUtils.pow(10, fromCoin.getCoinDecimal()), 0);
                DexQuoteResp quote = new DexQuoteResp();
                for (int i = 0; i < 3; i++) {
                    quote = managerUtils.getDexClient().quote(DexQuoteReq.builder()
                            .channel(channel)
                            .dexName(channel)
                            .fromTokenAddress(fromTokenAddress)
                            .fromTokenChain(fromCoin.getMainNetwork().toUpperCase())
                            .toTokenAddress(toTokenAddress)
                            .toTokenChain(fromCoin.getMainNetwork().toUpperCase())
                            .fromTokenAmount(fromTokenAmt)
                            .build()
                    );
                    if (!ObjectUtils.isEmpty(quote)) {
                        break;
                    }
                }

                channel = dexNameJson.getString(toCoin.getMainNetwork());
                String middleCodeB = coinsJson.getString(toCoin.getMainNetwork());
                if (StringUtils.isEmpty(middleCodeB)) {
                    return rate;
                }
                CoinListPO middleCoinB = coinListMapper.selectByCoinCode(middleCodeB);
                fromTokenAmt = NumberValidationUtils.multiply(quote.getToTokenAmount(), NumberValidationUtils.pow(10, toCoin.getCoinDecimal()), 0);


                String configCode = Constants.EX_SAME_COIN_ + ExchangeUtils.transferCoinCode(middleCode);
                String configVal = DataUtils.getConfig(configCode);
                List<String> coinList = new ArrayList<>(Arrays.asList(configVal.split(",")));
                if (coinList.isEmpty() || !coinList.contains(middleCode) || !coinList.contains(middleCodeB)) {
                    String middleA = ExchangeUtils.transferCoinCode(middleCode);
                    String middleB = ExchangeUtils.transferCoinCode(middleCodeB);
                    // 非同种币
                    String coinAExMarketInfo = getExMarketKey(middleA, middleB);
                    String middleRate = "";
                    if (!ObjectUtil.isEmpty(coinAExMarketInfo)) {
                        this.depositAmt = fromTokenAmt;
                        middleRate = executeNormal(coinAExMarketInfo, middleA, middleB);
                    } else {
                        this.depositAmt = fromTokenAmt;
                        this.coinA = middleA;
                        this.coinB = middleB;
                        middleRate = executeByBaseCoin();
                    }
                    JSONObject coinBBaseRateJson = JSON.parseObject(middleRate).getJSONObject("depth");
                    String baseRate = coinBBaseRateJson.getJSONArray("1").getString(1);
                    String fromAmt = NumberValidationUtils.multiply(baseRate, fromTokenAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    fromTokenAmt = NumberValidationUtils.multiply(fromAmt, NumberValidationUtils.pow(10, toCoin.getCoinDecimal()), 0);
                }

                for (int i = 0; i < 3; i++) {
                    quote = managerUtils.getDexClient().quote(DexQuoteReq.builder()
                            .channel(channel)
                            .dexName(channel)
                            .fromTokenAddress(toTokenAddress)
                            .fromTokenChain(middleCoinB.getMainNetwork().toUpperCase())
                            .toTokenAddress(toCoin.getContact())
                            .toTokenChain(toCoin.getMainNetwork().toUpperCase())
                            .fromTokenAmount(fromTokenAmt)
                            .build()
                    );
                    if (!ObjectUtils.isEmpty(quote)) {
                        break;
                    }
                }
                String toTokenAmount = quote.getToTokenAmount();
                rate = NumberValidationUtils.divide(toTokenAmount, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                return rate;
            }

            if (coins.contains(coinA)) {
                CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
                CoinListPO fromCoin = coinListMapper.selectByCoinCode(originCoinA);

                String dexName = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE_NAME);
                JSONObject dexNameJson = JSONObject.parseObject(dexName);
                String channel = dexNameJson.getString(fromCoin.getMainNetwork());

                String v3Config = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE);
                JSONObject coinsJson = JSONObject.parseObject(v3Config);
                String middleCode = coinsJson.getString(fromCoin.getMainNetwork());
                if (StringUtils.isEmpty(middleCode)) {
                    return rate;
                }
                String fromTokenAddress = fromCoin.getContact();
                if (StringUtils.isEmpty(fromTokenAddress)) {
                    fromTokenAddress = fromCoin.getNftContact();
                }
                CoinListPO middleCoin = coinListMapper.selectByCoinCode(middleCode);
                String toTokenAddress = middleCoin.getContact();
                if (StringUtils.isEmpty(toTokenAddress)) {
                    toTokenAddress = middleCoin.getNftContact();
                }
                String toTokenName = middleCoin.getCoinCode();

                String fromTokenAmt = NumberValidationUtils.multiply(depositAmt, NumberValidationUtils.pow(10, fromCoin.getCoinDecimal()), 0);

                DexQuoteResp quote = new DexQuoteResp();
                for (int i = 0; i < 3; i++) {
                    quote = managerUtils.getDexClient().quote(DexQuoteReq.builder()
                            .channel(channel)
                            .dexName(channel)
                            .fromTokenAddress(fromTokenAddress)
                            .fromTokenChain(fromCoin.getMainNetwork().toUpperCase())
                            .toTokenAddress(toTokenAddress)
                            .toTokenChain(fromCoin.getMainNetwork().toUpperCase())
                            .fromTokenAmount(fromTokenAmt)
                            .build()
                    );
                    if (!ObjectUtils.isEmpty(quote)) {
                        break;
                    }
                }
                String toTokenAmount = quote.getToTokenAmount();
                String coinARate = NumberValidationUtils.divide(toTokenAmount, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                String coinAExMarketInfo = getExMarketKey(ExchangeUtils.transferCoinCode(toTokenName), coinB);
                String coinBBaseRate = "";
                if (!ObjectUtil.isEmpty(coinAExMarketInfo)) {
                    this.depositAmt = toTokenAmount;
                    coinBBaseRate = executeNormal(coinAExMarketInfo, ExchangeUtils.transferCoinCode(toTokenName), coinB);
                } else {
                    this.depositAmt = toTokenAmount;
                    this.coinA = ExchangeUtils.transferCoinCode(toTokenName);
                    coinBBaseRate = executeByBaseCoin();
                }
                JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");
                String baseRate = coinBBaseRateJson.getJSONArray("1").getString(1);
                rate = NumberValidationUtils.multiply(coinARate, baseRate, Constants.SYS_DECIMAL_NUMBER_18);
                return rate;
            }

            if (coins.contains(coinB)) {
                CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
                CoinListPO toCoin = coinListMapper.selectByCoinCode(originCoinB);

                String dexName = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE_NAME);
                JSONObject dexNameJson = JSONObject.parseObject(dexName);
                String channel = dexNameJson.getString(toCoin.getMainNetwork());

                String v3Config = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE);
                JSONObject coinsJson = JSONObject.parseObject(v3Config);
                String middleCode = coinsJson.getString(toCoin.getMainNetwork());
                if (StringUtils.isEmpty(middleCode)) {
                    return rate;
                }
                CoinListPO middleCoin = coinListMapper.selectByCoinCode(middleCode);
                String fromTokenAddress = middleCoin.getContact();
                if (StringUtils.isEmpty(fromTokenAddress)) {
                    fromTokenAddress = middleCoin.getNftContact();
                }
                String toTokenAddress = toCoin.getContact();
                if (StringUtils.isEmpty(toTokenAddress)) {
                    toTokenAddress = toCoin.getNftContact();
                }
                String fromTokenName = middleCoin.getCoinCode();
                Integer fromTokenDecimal = middleCoin.getCoinDecimal();
                if (ObjectUtils.isEmpty(fromTokenDecimal)) {
                    fromTokenDecimal = 1;
                }
                String coinAExMarketInfo = getExMarketKey(coinA, ExchangeUtils.transferCoinCode(fromTokenName));
                String coinABaseRate = "";
                if (!ObjectUtil.isEmpty(coinAExMarketInfo)) {
                    coinABaseRate = executeNormal(coinAExMarketInfo, coinA, ExchangeUtils.transferCoinCode(fromTokenName));
                } else {
                    this.coinB = ExchangeUtils.transferCoinCode(fromTokenName);
                    coinABaseRate = executeByBaseCoin();
                }
                JSONObject coinBBaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");
                String baseRate = coinBBaseRateJson.getJSONArray("1").getString(1);
                String fromAmt = NumberValidationUtils.multiply(baseRate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                String fromTokenAmt = NumberValidationUtils.multiply(fromAmt, NumberValidationUtils.pow(10, fromTokenDecimal), 0);
                DexQuoteResp quote = new DexQuoteResp();
                for (int i = 0; i < 3; i++) {
                    quote = managerUtils.getDexClient().quote(DexQuoteReq.builder()
                            .channel(channel)
                            .dexName(channel)
                            .fromTokenAddress(fromTokenAddress)
                            .fromTokenChain(toCoin.getMainNetwork().toUpperCase())
                            .toTokenAddress(toTokenAddress)
                            .toTokenChain(toCoin.getMainNetwork().toUpperCase())
                            .fromTokenAmount(fromTokenAmt)
                            .build()
                    );
                    if (!ObjectUtils.isEmpty(quote)) {
                        break;
                    }
                }
                String toTokenAmount = quote.getToTokenAmount();
                String toRate = NumberValidationUtils.divide(fromAmt, toTokenAmount, Constants.SYS_DECIMAL_NUMBER_18);
                rate = NumberValidationUtils.divide(baseRate, toRate, Constants.SYS_DECIMAL_NUMBER_18);
                return rate;
            }
            return rate;
        } catch (Exception e) {
            log.error("getBaseInfo.executeByDex has error: {}", e.getMessage());
            return rate;
        }
    }

    /**
     * DEX币种使用 UniSwapV3 汇率算法计算
     * @return String
     */
    private String executeByUniSwapV3(String originCoinA, String originCoinB, String depositAmt){
        String rate = "";
        try {
            String v3Coins = redisUtil.get(v3Coin);
            List<String> coins = new ArrayList<>(Arrays.asList(v3Coins.split(",")));
            if (coins.contains(coinA.toLowerCase())) {
                CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
                CoinListPO fromCoin = coinListMapper.selectByCoinCode(originCoinA);
                String v3Config = DataUtils.getConfig(Constants.V3_EXCHANGE_RATE);
                JSONObject coinsJson = JSONObject.parseObject(v3Config);
                String middleCode = coinsJson.getString(fromCoin.getMainNetwork());
                if (StringUtils.isEmpty(middleCode)) {
                    return rate;
                }
                String fromTokenAddress = fromCoin.getContact();
                if (StringUtils.isEmpty(fromTokenAddress)) {
                    fromTokenAddress = fromCoin.getNftContact();
                }
                CoinListPO middleCoin = coinListMapper.selectByCoinCode(middleCode);
                String toTokenAddress = middleCoin.getContact();
                if (StringUtils.isEmpty(toTokenAddress)) {
                    toTokenAddress = middleCoin.getNftContact();
                }
                String toTokenName = middleCoin.getCoinCode();

                String fromTokenAmt = NumberValidationUtils.multiply(depositAmt, NumberValidationUtils.pow(10, fromCoin.getCoinDecimal()), 0);
                AggrQuoteResp quote = managerUtils.getAggrClient().quote(AggrQuoteReq.builder()
                        .equipmentNo("")
                        .sourceFlag("")
                        .fromTokenAddress(fromTokenAddress)
                        .fromTokenChain(fromCoin.getMainNetwork().toUpperCase())
                        .toTokenAddress(toTokenAddress)
                        .toTokenChain(fromCoin.getMainNetwork().toUpperCase())
                        .fromTokenAmount(fromTokenAmt)
                        .build()
                );
                String toTokenAmount = quote.getToAmount();
                String coinARate = NumberValidationUtils.divide(toTokenAmount, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                String coinAExMarketInfo = getExMarketKey(ExchangeUtils.transferCoinCode(toTokenName), coinB);
                String coinBBaseRate = "";
                if (!ObjectUtil.isEmpty(coinAExMarketInfo)) {
                    this.depositAmt = toTokenAmount;
                    coinBBaseRate = executeNormal(coinAExMarketInfo, ExchangeUtils.transferCoinCode(toTokenName), coinB);
                } else {
                    this.depositAmt = toTokenAmount;
                    this.coinA = ExchangeUtils.transferCoinCode(toTokenName);
                    coinBBaseRate = executeByBaseCoin();
                }
                JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");
                String baseRate = coinBBaseRateJson.getJSONArray("1").getString(1);
                rate = NumberValidationUtils.multiply(coinARate, baseRate, Constants.SYS_DECIMAL_NUMBER_18);
                return rate;
            }

            if (coins.contains(coinB.toLowerCase())) {
                CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
                CoinListPO toCoin = coinListMapper.selectByCoinCode(originCoinB);
                String v3Config = DataUtils.getConfig(Constants.V3_EXCHANGE_RATE);
                JSONObject coinsJson = JSONObject.parseObject(v3Config);
                String middleCode = coinsJson.getString(toCoin.getMainNetwork());
                if (StringUtils.isEmpty(middleCode)) {
                    return rate;
                }
                CoinListPO middleCoin = coinListMapper.selectByCoinCode(middleCode);
                String fromTokenAddress = middleCoin.getContact();
                if (StringUtils.isEmpty(fromTokenAddress)) {
                    fromTokenAddress = middleCoin.getNftContact();
                }
                String toTokenAddress = toCoin.getContact();
                if (StringUtils.isEmpty(toTokenAddress)) {
                    toTokenAddress = toCoin.getNftContact();
                }
                String fromTokenName = middleCoin.getCoinCode();
                Integer fromTokenDecimal = middleCoin.getCoinDecimal();
                if (ObjectUtils.isEmpty(fromTokenDecimal)) {
                    fromTokenDecimal = 1;
                }
                String coinAExMarketInfo = getExMarketKey(coinA, ExchangeUtils.transferCoinCode(fromTokenName));
                String coinABaseRate = "";
                if (!ObjectUtil.isEmpty(coinAExMarketInfo)) {
                    coinABaseRate = executeNormal(coinAExMarketInfo, coinA, ExchangeUtils.transferCoinCode(fromTokenName));
                } else {
                    this.coinB = ExchangeUtils.transferCoinCode(fromTokenName);
                    coinABaseRate = executeByBaseCoin();
                }
                JSONObject coinBBaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");
                String baseRate = coinBBaseRateJson.getJSONArray("1").getString(1);
                String fromAmt = NumberValidationUtils.multiply(baseRate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                String fromTokenAmt = NumberValidationUtils.multiply(fromAmt, NumberValidationUtils.pow(10, fromTokenDecimal), 0);

                AggrQuoteResp quote = managerUtils.getAggrClient().quote(AggrQuoteReq.builder()
                        .equipmentNo("")
                        .sourceFlag("")
                        .fromTokenAddress(fromTokenAddress)
                        .fromTokenChain(toCoin.getMainNetwork().toUpperCase())
                        .toTokenAddress(toTokenAddress)
                        .toTokenChain(toCoin.getMainNetwork().toUpperCase())
                        .fromTokenAmount(fromTokenAmt)
                        .build()
                );
                String toTokenAmount = quote.getToAmount();
                String toRate = NumberValidationUtils.divide(fromAmt, toTokenAmount, Constants.SYS_DECIMAL_NUMBER_18);
                rate = NumberValidationUtils.divide(baseRate, toRate, Constants.SYS_DECIMAL_NUMBER_18);
                return rate;
            }
            return rate;
        } catch (Exception e) {
            log.error("getBaseInfo.executeByUniSwapV3 has error: {}", e.getMessage());
            return rate;
        }
    }

    /**
     * DEX币种使用 UniSwapV2 汇率算法计算
     * @return String
     */

    private String executeByUniSwapV2(String dexMarket, String coinA, String coinB, String depositAmt){
        try {
            JSONObject dexMarketInfo = JSON.parseObject(dexMarket);
            Date date = dexMarketInfo.getDate("timestamp");
            long intervalSeconds = DateUtil.getIntervalSeconds(date, new Date()) - (8 * 60 * 60);
            long startTime = 3 * 60 * 60;
            if (intervalSeconds > startTime){
                return "";
            }
            String coinAPoolNum = dexMarketInfo.getString(coinA.toLowerCase(Locale.ROOT)).trim();
            String coinBPoolNum = dexMarketInfo.getString(coinB.toLowerCase(Locale.ROOT)).trim();
            return calculateDexFront(coinAPoolNum, coinBPoolNum, depositAmt.trim());
        } catch (Exception e){
            log.error("RateConverter.executeByUniSwapV2 has error redisValue is {}", dexMarket, e);
            return "";
        }
    }

    private String calculateDexFront(String coinAPoolNum, String coinBPoolNum, String depositAmt) {
        /**
         *  计算方式
         *  x = (1- 手续费率) * 存入数量
         *  (x ÷ (x + 存入币种币池数量)) * 目标币种币池数量 = 目标币数量
         */
        try {
            // 求得 x = (1- 手续费率) * 存入数量
            String xNum = NumberValidationUtils.multiply(uniSwapServiceCharge
                    , depositAmt, Constants.SYS_DECIMAL_NUMBER_18);

            // 求得 (x ÷ (x + 存入币种币池数量))
            String divide = NumberValidationUtils.divide(xNum,
                    NumberValidationUtils.add(xNum, coinAPoolNum, Constants.SYS_DECIMAL_NUMBER_18), Constants.SYS_DECIMAL_NUMBER_18);

            // 求得 (x ÷ (x + 存入币种币池数量)) * 目标币种币池数量 = 目标币数量
            String receiveAmt = NumberValidationUtils.multiply(divide, coinBPoolNum, Constants.SYS_DECIMAL_NUMBER_18);

            // 获取汇率
            String exchangeRate = NumberValidationUtils.divide(receiveAmt, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);

            return exchangeRate;
        } catch (Exception e){
            log.error("RateConverter.calculateDexFront has error coinAPoolNum is {} coinBPoolNum is {} depositAmt is {}", coinAPoolNum, coinBPoolNum, depositAmt, e);
            return "";
        }
    }


    /**
     * 通过基本币换算汇率
     * @return
     */
    private String executeByBaseCoinAndDex() {
        String baseCoin = "USDT";
        String dexRate = "";
        try {
            String coinADexMarketInfo = getDexMarketKey(coinA, baseCoin);
            String coinBDexMarketInfo = getDexMarketKey(coinB, baseCoin);

            /**
             *  coinA ===> 基本币 不存在DexKey
             *  先走 ExKey coinA ===> 基本币
             *  根据 coinA ===> 基本币的汇率 更新存入数量
             *  coinB 存在DexKey 使用更新后的存入数量求得 基本币 ===> coinB 的汇率
             *  两个汇率相乘 = coinA ==> coinB 的及时汇率
             */
            if (ObjectUtil.isEmpty(coinADexMarketInfo) && !ObjectUtil.isEmpty(coinBDexMarketInfo)){
                String coinAExMarketInfo = getExMarketKey(coinA, baseCoin);
                if (!ObjectUtil.isEmpty(coinAExMarketInfo)){
                    String coinABaseRate = executeNormal(coinAExMarketInfo, coinA, baseCoin);
                    JSONObject coinABaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");
                    String baseRate = coinABaseRateJson.getJSONArray("1").getString(1);
                    this.depositAmt = NumberValidationUtils.multiply(baseRate, this.depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    String coinBDexRate = executeByUniSwapV2(coinBDexMarketInfo, baseCoin, coinB, this.depositAmt);
                    dexRate = NumberValidationUtils.multiply(baseRate, coinBDexRate, Constants.SYS_DECIMAL_NUMBER_18);
                    log.info("RateConverter.executeByBaseCoinAndDex exKey->dexKey coinA={} coinB={} baseCoin={} dexRate={}", coinA, coinB, baseCoin, dexRate);
                    return dexRate;
                }
            }

            if (ObjectUtil.isEmpty(coinBDexMarketInfo) && !ObjectUtil.isEmpty(coinADexMarketInfo)){
                String coinBExMarketInfo = getExMarketKey(coinB, baseCoin);
                if (!ObjectUtil.isEmpty(coinBExMarketInfo)){
                    String coinADexRate = executeByUniSwapV2(coinADexMarketInfo, coinA, baseCoin, depositAmt);
                    this.depositAmt = NumberValidationUtils.multiply(coinADexRate, this.depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    String coinBBaseRate = executeNormal(coinBExMarketInfo, baseCoin, coinB);
                    JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");
                    String baseRate = coinBBaseRateJson.getJSONArray("1").getString(1);
                    dexRate = NumberValidationUtils.multiply(baseRate, coinADexRate, Constants.SYS_DECIMAL_NUMBER_18);
                    log.info("RateConverter.executeByBaseCoinAndDex dexKey->exKey coinA={} coinB={} baseCoin={} dexRate={}", coinA, coinB, baseCoin, dexRate);
                    return dexRate;
                }
            }

            if (!ObjectUtil.isEmpty(coinBDexMarketInfo) && !ObjectUtil.isEmpty(coinADexMarketInfo)){
                String coinADexRate = executeByUniSwapV2(coinADexMarketInfo, coinA, baseCoin, depositAmt);
                this.depositAmt = NumberValidationUtils.multiply(coinADexRate, this.depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                String coinBDexRate = executeByUniSwapV2(coinBDexMarketInfo, baseCoin, coinB, depositAmt);
                dexRate = NumberValidationUtils.multiply(coinADexRate, coinBDexRate, Constants.SYS_DECIMAL_NUMBER_18);
                log.info("RateConverter.executeByBaseCoinAndDex dexKey->dexKey coinA={} coinB={} baseCoin={} dexRate={}", coinA, coinB, baseCoin, dexRate);
                return dexRate;
            }

            return dexRate;
        } catch (Exception e) {
            log.error("RateConverter.executeByBaseCoin has error coinA={} coinB={} baseCoin={}", coinA, coinB, baseCoin, e);
            return dexRate;
        }
    }

    /**
     * 通过基本币换算汇率
     * @return
     */
    private String executeByBaseCoin(String coinA, String coinB, String depositAmt) {
        JSONObject depthJson = new JSONObject();
        try {
            for (String baseCoin : baseCoinList) {
                String coinAExMarkeInfo = getExMarketKey(coinA, baseCoin);
                String coinBExMarkeInfo = getExMarketKey(coinB, baseCoin);
                if(!ObjectUtil.isEmpty(coinAExMarkeInfo) && !ObjectUtil.isEmpty(coinBExMarkeInfo)){
                    String coinABaseRate = executeNormal(coinAExMarkeInfo, coinA, baseCoin, depositAmt);
                    JSONObject coinABaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");

                    //因为要通过中间币, 所以depositAmt要转化成中间币的数量
                    if(isCalculateDepth){
                        String baseRate = coinABaseRateJson.getJSONArray("1").getString(1);
                        depositAmt = NumberValidationUtils.multiply(baseRate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    }

                    String coinBBaseRate = executeNormal(coinBExMarkeInfo, baseCoin, coinB, depositAmt);
                    JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");

                    for (Integer depthCount : depthCountList) {
                        JSONArray jsonArrayA = coinABaseRateJson.getJSONArray(String.valueOf(depthCount));
                        JSONArray jsonArrayB = coinBBaseRateJson.getJSONArray(String.valueOf(depthCount));

                        JSONArray jsonArray = new JSONArray();
                        jsonArray.add(jsonArrayA.getString(0));
                        String divide = NumberValidationUtils.multiply(jsonArrayA.getString(1), jsonArrayB.getString(1), Constants.SYS_DECIMAL_NUMBER_18);
                        jsonArray.add(divide);
                        depthJson.put(String.valueOf(depthCount), jsonArray);
                    }

                    return executeSuccess(depthJson);
                } else if (!ObjectUtil.isEmpty(coinAExMarkeInfo) && ObjectUtil.isEmpty(coinBExMarkeInfo)){
                    // 获取不到汇率key 尝试计算三层 中间币->中间币
                    for (String baseCode : baseCoinList) {
                        String coinCExMarkeInfo = getExMarketKey(baseCoin, baseCode);
                        coinBExMarkeInfo = getExMarketKey(coinB, baseCode);
                        if (!ObjectUtil.isEmpty(coinAExMarkeInfo) && !ObjectUtil.isEmpty(coinBExMarkeInfo)&& !ObjectUtil.isEmpty(coinCExMarkeInfo)) {
                            String coinABaseRate = executeNormal(coinAExMarkeInfo, coinA, baseCoin, depositAmt);
                            JSONObject coinABaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");

                            //因为要通过中间币, 所以depositAmt要转化成中间币的数量
                            if(isCalculateDepth){
                                String baseRate = coinABaseRateJson.getJSONArray("1").getString(1);
                                depositAmt = NumberValidationUtils.multiply(baseRate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                            }

                            String coinCBaseRate = executeNormal(coinCExMarkeInfo, baseCoin, baseCode, depositAmt);
                            JSONObject coinCBaseRateJson = JSON.parseObject(coinCBaseRate).getJSONObject("depth");

                            if(isCalculateDepth){
                                String baseRate = coinCBaseRateJson.getJSONArray("1").getString(1);
                                depositAmt = NumberValidationUtils.multiply(baseRate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                            }

                            String coinBBaseRate = executeNormal(coinBExMarkeInfo, baseCode, coinB, depositAmt);
                            JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");

                            for (Integer depthCount : depthCountList) {
                                JSONArray jsonArrayA = coinABaseRateJson.getJSONArray(String.valueOf(depthCount));
                                JSONArray jsonArrayB = coinBBaseRateJson.getJSONArray(String.valueOf(depthCount));
                                JSONArray jsonArrayC = coinCBaseRateJson.getJSONArray(String.valueOf(depthCount));

                                JSONArray jsonArray = new JSONArray();
                                jsonArray.add(jsonArrayA.getString(0));
                                String divide = NumberValidationUtils.multiply(NumberValidationUtils.multiply(jsonArrayA.getString(1), jsonArrayB.getString(1), Constants.SYS_DECIMAL_NUMBER_18),jsonArrayC.getString(1),Constants.SYS_DECIMAL_NUMBER_18);
                                jsonArray.add(divide);
                                depthJson.put(String.valueOf(depthCount), jsonArray);
                            }
                            return executeSuccess(depthJson);
                        }
                    }
                }
            }
            log.error("RateConverter.executeByBaseCoin fail, not find coin to baseCoin");
            return executeError(depthJson);
        } catch (Exception e) {
            log.error("RateConverter.executeByBaseCoin has error redisValue is {}", "", e);
            return executeError(depthJson);
        }
    }


    private String executeByBaseCoin() {
        JSONObject depthJson = new JSONObject();

        try {
            for (String baseCoin : baseCoinList) {
                String coinAExMarkeInfo = getExMarketKey(coinA, baseCoin);
                String coinBExMarkeInfo = getExMarketKey(coinB, baseCoin);
                if(!ObjectUtil.isEmpty(coinAExMarkeInfo) && !ObjectUtil.isEmpty(coinBExMarkeInfo)){
                    String coinABaseRate = executeNormal(coinAExMarkeInfo, coinA, baseCoin);
                    JSONObject coinABaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");

                    //因为要通过中间币, 所以depositAmt要转化成中间币的数量
                    if(isCalculateDepth){
                        String baseRate = coinABaseRateJson.getJSONArray("1").getString(1);
                        this.depositAmt = NumberValidationUtils.multiply(baseRate, this.depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    }

                    String coinBBaseRate = executeNormal(coinBExMarkeInfo, baseCoin, coinB);
                    JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");

                    for (Integer depthCount : depthCountList) {
                        JSONArray jsonArrayA = coinABaseRateJson.getJSONArray(String.valueOf(depthCount));
                        JSONArray jsonArrayB = coinBBaseRateJson.getJSONArray(String.valueOf(depthCount));

                        JSONArray jsonArray = new JSONArray();
                        jsonArray.add(jsonArrayA.getString(0));
                        String divide = NumberValidationUtils.multiply(jsonArrayA.getString(1), jsonArrayB.getString(1), Constants.SYS_DECIMAL_NUMBER_18);
                        jsonArray.add(divide);
                        depthJson.put(String.valueOf(depthCount), jsonArray);
                    }

                    return executeSuccess(depthJson);
                } else if (!ObjectUtil.isEmpty(coinAExMarkeInfo) && ObjectUtil.isEmpty(coinBExMarkeInfo)){
                    // 获取不到汇率key 尝试计算三层 中间币->中间币
                    for (String baseCode : baseCoinList) {
                        String coinCExMarkeInfo = getExMarketKey(baseCoin, baseCode);
                        coinBExMarkeInfo = getExMarketKey(coinB, baseCode);
                        if (!ObjectUtil.isEmpty(coinAExMarkeInfo) && !ObjectUtil.isEmpty(coinBExMarkeInfo)&& !ObjectUtil.isEmpty(coinCExMarkeInfo)) {
                            String coinABaseRate = executeNormal(coinAExMarkeInfo, coinA, baseCoin);
                            JSONObject coinABaseRateJson = JSON.parseObject(coinABaseRate).getJSONObject("depth");

                            //因为要通过中间币, 所以depositAmt要转化成中间币的数量
                            if(isCalculateDepth){
                                String baseRate = coinABaseRateJson.getJSONArray("1").getString(1);
                                this.depositAmt = NumberValidationUtils.multiply(baseRate, this.depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                            }

                            String coinCBaseRate = executeNormal(coinCExMarkeInfo, baseCoin, baseCode);
                            JSONObject coinCBaseRateJson = JSON.parseObject(coinCBaseRate).getJSONObject("depth");

                            if(isCalculateDepth){
                                String baseRate = coinCBaseRateJson.getJSONArray("1").getString(1);
                                this.depositAmt = NumberValidationUtils.multiply(baseRate, this.depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                            }

                            String coinBBaseRate = executeNormal(coinBExMarkeInfo, baseCode, coinB);
                            JSONObject coinBBaseRateJson = JSON.parseObject(coinBBaseRate).getJSONObject("depth");

                            for (Integer depthCount : depthCountList) {
                                JSONArray jsonArrayA = coinABaseRateJson.getJSONArray(String.valueOf(depthCount));
                                JSONArray jsonArrayB = coinBBaseRateJson.getJSONArray(String.valueOf(depthCount));
                                JSONArray jsonArrayC = coinCBaseRateJson.getJSONArray(String.valueOf(depthCount));

                                JSONArray jsonArray = new JSONArray();
                                jsonArray.add(jsonArrayA.getString(0));
                                String divide = NumberValidationUtils.multiply(NumberValidationUtils.multiply(jsonArrayA.getString(1), jsonArrayB.getString(1), Constants.SYS_DECIMAL_NUMBER_18),jsonArrayC.getString(1),Constants.SYS_DECIMAL_NUMBER_18);
                                jsonArray.add(divide);
                                depthJson.put(String.valueOf(depthCount), jsonArray);
                            }
                            return executeSuccess(depthJson);
                        }
                    }
                }
            }
            log.error("RateConverter.executeByBaseCoin fail, not find coin to baseCoin");
            return executeError(depthJson);
        } catch (Exception e) {
            log.error("RateConverter.executeByBaseCoin has error redisValue is {}", "", e);
            return executeError(depthJson);
        }
    }

    /**
     * 直接换算汇率
     * @param exMarkeInfo
     * @return
     */
    private String executeNormal(String exMarkeInfo, String coinA, String coinB) {
        JSONObject depthJson = new JSONObject();

        try {
            //是否为反向, 正向: 计算买盘, 反向:计算卖盘
            boolean isReverse = checkReverse(coinA, coinB);

            JSONObject exMarkeInfoJson = JSON.parseObject(exMarkeInfo);
            if(Boolean.FALSE.equals(exMarkeInfoJson.getBoolean("result"))){
                log.error("RateConverter.executeNormal fail , result is {}", exMarkeInfoJson);
                return executeError(depthJson);
            }

            //反向,计算卖盘
            if(isReverse){
                //根据深度计算汇率
                if(isCalculateDepth){
                    return calculateAsksDepthByDepositAmt(exMarkeInfoJson, depthJson);
                }else {
                    return calculateAsksDepth(exMarkeInfoJson, depthJson);
                }
            }else {
                if(isCalculateDepth){
                    return calculateBidsDepthByDepositAmt(exMarkeInfoJson, depthJson);
                }else {
                    return calculateBidsDepth(exMarkeInfoJson, depthJson);
                }
            }
        } catch (Exception e) {
            log.error("RateConverter.executeNormal has error redisValue is {}", exMarkeInfo, e);
            return executeError(depthJson);
        }
    }


    private String executeNormal(String exMarkeInfo, String coinA, String coinB, String depositAmt) {
        JSONObject depthJson = new JSONObject();

        try {
            //是否为反向, 正向: 计算买盘, 反向:计算卖盘
            boolean isReverse = checkReverse(coinA, coinB);

            JSONObject exMarkeInfoJson = JSON.parseObject(exMarkeInfo);
            if(Boolean.FALSE.equals(exMarkeInfoJson.getBoolean("result"))){
                log.error("RateConverter.executeNormal fail , result is {}", exMarkeInfoJson);
                return executeError(depthJson);
            }

            //反向,计算卖盘
            if(isReverse){
                //根据深度计算汇率
                if(isCalculateDepth){
                    return calculateAsksDepthByDepositAmt(exMarkeInfoJson, depthJson, depositAmt);
                }else {
                    return calculateAsksDepth(exMarkeInfoJson, depthJson);
                }
            }else {
                if(isCalculateDepth){
                    return calculateBidsDepthByDepositAmt(exMarkeInfoJson, depthJson, depositAmt);
                }else {
                    return calculateBidsDepth(exMarkeInfoJson, depthJson);
                }
            }
        } catch (Exception e) {
            log.error("RateConverter.executeNormal has error redisValue is {}", exMarkeInfo, e);
            return executeError(depthJson);
        }
    }


    private String calculateBidsDepthByDepositAmt(JSONObject exMarkeInfoJson, JSONObject depthJson) {
        JSONArray bidsArray = exMarkeInfoJson.getJSONArray("bids");
        boolean isStop = false;
        String depositAmt = this.depositAmt;
        for (int i = 0; i < depthCountList.size(); i++) {
            //当前深度
            Integer depthCount = depthCountList.get(i);
            if(bidsArray.size() < depthCount || isStop){
                if(depthCount == 1){
                    log.error("RateConverter.calculateBidsDepth fail, depthCount not equals 1");
                    return executeError(depthJson);
                }
                //如果小于depthCount就取上一条
                depthJson.put(String.valueOf(depthCount), depthJson.getJSONArray(String.valueOf(depthCountExist)));
                continue;
            }

            //计算汇率(0.11286 + 0.04525) / (46982.66 * 0.11286  + 46982.67 * 0.04525)
            //[数量，价格]
            //数量：sum（每个深度的数量 * 每个深度的价格）
            //价格：sum（每个深度的数量） /sum（每个深度的数量 * 每个深度的价格）
            String num = "0";
            String price = "0";
            for (int j = 0; j < bidsArray.size(); j++) {
                JSONArray jsonArray = (JSONArray) bidsArray.get(j);
                String depth = jsonArray.getString(1);

                if(NumberValidationUtils.compare(depositAmt, depth) <= 0){
                    //递减深度
                    num = NumberValidationUtils.add(num, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);
                    //停止
                    isStop = true;
                    break;
                }else {
                    //存币数量递减
                    depositAmt = NumberValidationUtils.subtract(depositAmt, depth, Constants.SYS_DECIMAL_NUMBER_18);
                    //正常计算完整深度
                    num = NumberValidationUtils.add(num, depth, Constants.SYS_DECIMAL_NUMBER_18);
                    String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), depth, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);
                }

                //取所有深度
                if(j == bidsArray.size() -1){
                    isStop = true;
                    break;
                }
            }
            String divide = NumberValidationUtils.divide(price, num, Constants.SYS_DECIMAL_NUMBER_18);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(price);
            jsonArray.add(NumberValidationUtils.multiply(divide, multiplier, Constants.SYS_DECIMAL_NUMBER_18));
            depthJson.put(String.valueOf(depthCount), jsonArray);
            depthCountExist = depthCount;

        }
        return executeSuccess(depthJson);
    }


    private String calculateBidsDepthByDepositAmt(JSONObject exMarkeInfoJson, JSONObject depthJson, String depositAmt) {
        JSONArray bidsArray = exMarkeInfoJson.getJSONArray("bids");
        boolean isStop = false;
        for (int i = 0; i < depthCountList.size(); i++) {
            //当前深度
            Integer depthCount = depthCountList.get(i);
            if(bidsArray.size() < depthCount || isStop){
                if(depthCount == 1){
                    log.error("RateConverter.calculateBidsDepth fail, depthCount not equals 1");
                    return executeError(depthJson);
                }
                //如果小于depthCount就取上一条
                depthJson.put(String.valueOf(depthCount), depthJson.getJSONArray(String.valueOf(depthCountExist)));
                continue;
            }

            //计算汇率(0.11286 + 0.04525) / (46982.66 * 0.11286  + 46982.67 * 0.04525)
            //[数量，价格]
            //数量：sum（每个深度的数量 * 每个深度的价格）
            //价格：sum（每个深度的数量） /sum（每个深度的数量 * 每个深度的价格）
            String num = "0";
            String price = "0";
            for (int j = 0; j < bidsArray.size(); j++) {
                JSONArray jsonArray = (JSONArray) bidsArray.get(j);
                String depth = jsonArray.getString(1);

                if(NumberValidationUtils.compare(depositAmt, depth) <= 0){
                    //递减深度
                    num = NumberValidationUtils.add(num, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);
                    //停止
                    isStop = true;
                    break;
                }else {
                    //存币数量递减
                    depositAmt = NumberValidationUtils.subtract(depositAmt, depth, Constants.SYS_DECIMAL_NUMBER_18);
                    //正常计算完整深度
                    num = NumberValidationUtils.add(num, depth, Constants.SYS_DECIMAL_NUMBER_18);
                    String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), depth, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);
                }

                //取所有深度
                if(j == bidsArray.size() -1){
                    isStop = true;
                    break;
                }
            }
            String divide = NumberValidationUtils.divide(price, num, Constants.SYS_DECIMAL_NUMBER_18);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(price);
            jsonArray.add(NumberValidationUtils.multiply(divide, multiplier, Constants.SYS_DECIMAL_NUMBER_18));
            depthJson.put(String.valueOf(depthCount), jsonArray);
            depthCountExist = depthCount;

        }
        return executeSuccess(depthJson);
    }


    /**
     * 计算汇率
     *  [数量，价格]
     *  @param exMarkeInfoJson
     *
     */
    public String calculateAsksDepthByDepositAmt(JSONObject exMarkeInfoJson, JSONObject depthJson) {
        JSONArray asksArray = exMarkeInfoJson.getJSONArray("asks");
        boolean isStop = false;
        String depositAmt = this.depositAmt;
        for (int i = 0; i < depthCountList.size(); i++) {
            //当前深度
            Integer depthCount = depthCountList.get(i);
            if(asksArray.size() < depthCount || isStop){
                if(depthCount == 1){
                    log.error("RateConverter.calculateAsksDepth fail, depthCount not equals 1");
                    return executeError(depthJson);
                }
                //如果小于depthCount就取上一条
                depthJson.put(String.valueOf(depthCount), depthJson.getJSONArray(String.valueOf(depthCountExist)));
                continue;
            }

            //bnb_usdt : [[313.6, 302], [313.0, 500]]
            String price = "0";
            String num = "0";   //80
            for (int j = 0; j < asksArray.size(); j++) {
                JSONArray jsonArray = (JSONArray) asksArray.get(j);
                String depth = jsonArray.getString(1);
                //usdt的深度
                String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), depth, Constants.SYS_DECIMAL_NUMBER_18);

                if(NumberValidationUtils.compare(depositAmt, multiply) <= 0){

                    String newDepth = NumberValidationUtils.divide(depositAmt, jsonArray.getString(0), Constants.SYS_DECIMAL_NUMBER_18);
                    num = NumberValidationUtils.add(num, newDepth, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, NumberValidationUtils.multiply(newDepth, jsonArray.getString(0), Constants.SYS_DECIMAL_NUMBER_18), Constants.SYS_DECIMAL_NUMBER_18);

                    //停止
                    isStop = true;
                    break;
                }else {
                    //存币数量递减
                    depositAmt = NumberValidationUtils.subtract(depositAmt, multiply, Constants.SYS_DECIMAL_NUMBER_18);

                    //正常计算完整深度
                    num = NumberValidationUtils.add(num, depth, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);

                }

                //取所有深度
                if(j == asksArray.size() -1){
                    isStop = true;
                    break;
                }
            }

            String divide = NumberValidationUtils.divide(num, price, Constants.SYS_DECIMAL_NUMBER_18);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(price);
            jsonArray.add(NumberValidationUtils.multiply(divide, multiplier, Constants.SYS_DECIMAL_NUMBER_18));
            depthJson.put(String.valueOf(depthCount), jsonArray);
            depthCountExist = depthCount;
        }
        return executeSuccess(depthJson);
    }

    public String calculateAsksDepthByDepositAmt(JSONObject exMarkeInfoJson, JSONObject depthJson, String depositAmt) {
        JSONArray asksArray = exMarkeInfoJson.getJSONArray("asks");
        boolean isStop = false;
        for (int i = 0; i < depthCountList.size(); i++) {
            //当前深度
            Integer depthCount = depthCountList.get(i);
            if(asksArray.size() < depthCount || isStop){
                if(depthCount == 1){
                    log.error("RateConverter.calculateAsksDepth fail, depthCount not equals 1");
                    return executeError(depthJson);
                }
                //如果小于depthCount就取上一条
                depthJson.put(String.valueOf(depthCount), depthJson.getJSONArray(String.valueOf(depthCountExist)));
                continue;
            }

            //bnb_usdt : [[313.6, 302], [313.0, 500]]
            String price = "0";
            String num = "0";   //80
            for (int j = 0; j < asksArray.size(); j++) {
                JSONArray jsonArray = (JSONArray) asksArray.get(j);
                String depth = jsonArray.getString(1);
                //usdt的深度
                String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), depth, Constants.SYS_DECIMAL_NUMBER_18);

                if(NumberValidationUtils.compare(depositAmt, multiply) <= 0){

                    String newDepth = NumberValidationUtils.divide(depositAmt, jsonArray.getString(0), Constants.SYS_DECIMAL_NUMBER_18);
                    num = NumberValidationUtils.add(num, newDepth, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, NumberValidationUtils.multiply(newDepth, jsonArray.getString(0), Constants.SYS_DECIMAL_NUMBER_18), Constants.SYS_DECIMAL_NUMBER_18);

                    //停止
                    isStop = true;
                    break;
                }else {
                    //存币数量递减
                    depositAmt = NumberValidationUtils.subtract(depositAmt, multiply, Constants.SYS_DECIMAL_NUMBER_18);

                    //正常计算完整深度
                    num = NumberValidationUtils.add(num, depth, Constants.SYS_DECIMAL_NUMBER_18);
                    price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);

                }

                //取所有深度
                if(j == asksArray.size() -1){
                    isStop = true;
                    break;
                }
            }

            String divide = NumberValidationUtils.divide(num, price, Constants.SYS_DECIMAL_NUMBER_18);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(price);
            jsonArray.add(NumberValidationUtils.multiply(divide, multiplier, Constants.SYS_DECIMAL_NUMBER_18));
            depthJson.put(String.valueOf(depthCount), jsonArray);
            depthCountExist = depthCount;
        }
        return executeSuccess(depthJson);
    }

    private String calculateBidsDepth(JSONObject exMarkeInfoJson, JSONObject depthJson) {
        JSONArray bidsArray = exMarkeInfoJson.getJSONArray("bids");
        for (int i = 0; i < depthCountList.size(); i++) {
            //当前深度
            Integer depthCount = depthCountList.get(i);
            if(bidsArray.size() < depthCount){
                if(depthCount == 1){
                    log.error("RateConverter.calculateBidsDepth fail, depthCount not equals 1");
                    return executeError(depthJson);
                }
                //如果小于depthCount就取上一条
                depthJson.put(String.valueOf(depthCount), depthJson.getJSONArray(String.valueOf(depthCountExist)));
                continue;
            }

            //计算汇率(0.11286 + 0.04525) / (46982.66 * 0.11286  + 46982.67 * 0.04525)
            //[数量，价格]
            //数量：sum（每个深度的数量 * 每个深度的价格）
            //价格：sum（每个深度的数量） /sum（每个深度的数量 * 每个深度的价格）

            String num = "0";
            String price = "0";

            for (int j = 0; j < depthCount; j++) {
                JSONArray jsonArray = (JSONArray) bidsArray.get(j);
                num = NumberValidationUtils.add(num, jsonArray.getString(1), Constants.SYS_DECIMAL_NUMBER_18);
                String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), jsonArray.getString(1), Constants.SYS_DECIMAL_NUMBER_18);
                price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);
            }
            String divide = NumberValidationUtils.divide(price, num, Constants.SYS_DECIMAL_NUMBER_18);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(price);
            jsonArray.add(NumberValidationUtils.multiply(divide, multiplier, Constants.SYS_DECIMAL_NUMBER_18));
            depthJson.put(String.valueOf(depthCount), jsonArray);
            depthCountExist = depthCount;

        }
        return executeSuccess(depthJson);
    }


    /**
     * 计算汇率
     *  [数量，价格]
     *  @param exMarkeInfoJson
     *
     */
    public String calculateAsksDepth(JSONObject exMarkeInfoJson, JSONObject depthJson) {
        JSONArray asksArray = exMarkeInfoJson.getJSONArray("asks");
        for (int i = 0; i < depthCountList.size(); i++) {
            //当前深度
            Integer depthCount = depthCountList.get(i);
            if(asksArray.size() < depthCount){
                if(depthCount == 1){
                    log.error("RateConverter.calculateAsksDepth fail, depthCount not equals 1");
                    return executeError(depthJson);
                }
                //如果小于depthCount就取上一条
                depthJson.put(String.valueOf(depthCount), depthJson.getJSONArray(String.valueOf(depthCountExist)));
                continue;
            }

            //计算汇率(0.11286 + 0.04525) / (46982.66 * 0.11286  + 46982.67 * 0.04525)
            //[数量，价格]
            //数量：sum（每个深度的数量 * 每个深度的价格）
            //价格：sum（每个深度的数量） /sum（每个深度的数量 * 每个深度的价格）
            // 重置变量
            String price = "0";
            String num = "0";   //80
            for (int j = 0; j < depthCount; j++) {
                JSONArray jsonArray = (JSONArray) asksArray.get(j);
                num = NumberValidationUtils.add(num, jsonArray.getString(1), Constants.SYS_DECIMAL_NUMBER_18);
                String multiply = NumberValidationUtils.multiply(jsonArray.getString(0), jsonArray.getString(1), Constants.SYS_DECIMAL_NUMBER_18);
                price = NumberValidationUtils.add(price, multiply, Constants.SYS_DECIMAL_NUMBER_18);
            }

            String divide = NumberValidationUtils.divide(num, price, Constants.SYS_DECIMAL_NUMBER_18);
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(price);
            jsonArray.add(NumberValidationUtils.multiply(divide, multiplier, Constants.SYS_DECIMAL_NUMBER_18));
            depthJson.put(String.valueOf(depthCount), jsonArray);
            depthCountExist = depthCount;
        }
        return executeSuccess(depthJson);
    }

    private String getExMarketKey(String coinA, String coinB) {
        String key = redisUtil.get(exMarket + coinA.toLowerCase(Locale.ROOT) + prefix + coinB.toLowerCase(Locale.ROOT));
        if(ObjectUtil.isEmpty(key)){
            return redisUtil.get(exMarket + coinB.toLowerCase(Locale.ROOT) + prefix + coinA.toLowerCase(Locale.ROOT));
        }
        return key;
    }

    private String getDexMarketKey(String coinA, String coinB) {
        String key = redisUtil.get(dexMarket + coinA.toLowerCase(Locale.ROOT) + prefix + coinB.toLowerCase(Locale.ROOT));
        if(ObjectUtil.isEmpty(key)){
            return redisUtil.get(dexMarket + coinB.toLowerCase(Locale.ROOT) + prefix + coinA.toLowerCase(Locale.ROOT));
        }
        return key;
    }

    private boolean isUniSwapV2(String depositAmt){
        boolean flag = false;
        try {
            if (StringUtils.isEmpty(depositAmt)) {
                return flag;
            }
            if (Constants.FLAG_N.equals(redisUtil.get(Constants.IS_OPEN_DEX_UNISWAPV2))) {
                return flag;
            }

            String ip = DataUtils.getRemoteIp(getRequest());
            String ips = DataUtils.getConfig("RATE_TEST_WHITE_IP");
            if(ObjectUtil.isEmpty(ips) || Arrays.asList(ips.split(",")).contains(ip)) {
                return !flag;
            }
            return flag;
        }catch (Exception e){
            return flag;
        }
    }

    private boolean isUniSwapV3(String depositAmt, String coinA, String coinB){
        boolean flag = false;
        try {
            if (StringUtils.isEmpty(depositAmt)) {
                return flag;
            }
            if (Constants.FLAG_N.equals(redisUtil.get(Constants.IS_OPEN_DEX_UNISWAPV3))) {
                return flag;
            }
            String v3Coins = redisUtil.get(v3Coin);
            if (StringUtils.isEmpty(v3Coins)) {
               return !flag;
            }
            List<String> coins = new ArrayList<>(Arrays.asList(v3Coins.split(",")));
            if (coins.contains(coinA.toLowerCase()) || coins.contains(coinB.toLowerCase())) {
                return !flag;
            }
            return flag;
        }catch (Exception e){
            return flag;
        }
    }

    private boolean isDex(String depositAmt, String coinA, String coinB){
        boolean flag = false;
        try {
            if (StringUtils.isEmpty(depositAmt)) {
                return flag;
            }
            if (Constants.FLAG_N.equals(redisUtil.get(Constants.IS_OPEN_DEX))) {
                return flag;
            }
            String dexCoins = DataUtils.getConfig(Constants.DEX_RATE_COIN);
            if (StringUtils.isEmpty(dexCoins)) {
                return !flag;
            }
            List<String> coins = new ArrayList<>(Arrays.asList(dexCoins.split(",")));
            if (coins.contains(coinA) || coins.contains(coinB)) {
                return !flag;
            }
            return flag;
        }catch (Exception e){
            return flag;
        }
    }

    private HttpServletRequest getRequest() {
        return  ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
    }

    /**
     * 是否为正向, 正向: 计算买盘, 反向:计算卖盘
     * @param coinA
     * @param coinB
     * @return
     */
    private boolean checkReverse(String coinA, String coinB) {
        return redisUtil.hasKey(exMarket + coinB.toLowerCase(Locale.ROOT) + prefix + coinA.toLowerCase(Locale.ROOT));
    }


    /**
     * 是否支持
     * @param coinA
     * @param coinB
     * @return
     */
    public boolean supportPair(String coinA, String coinB) {
        //全部使用新汇率
        String isUseNewRate = ServiceUtilMS.getManagerUtils().getRedisUtil().get("use-new-rate");
        if(ObjectUtil.isEmpty(isUseNewRate) || isUseNewRate.equalsIgnoreCase("true")){
            return true;
        }
        return supportPairList.contains(coinA) || supportPairList.contains(coinB);
    }


    public RateConverter(String coinA, String coinB) {
        this.originCoinA = coinA;
        this.originCoinB = coinB;
        this.coinA = ExchangeUtils.transferCoinCode(coinA);
        this.coinB = ExchangeUtils.transferCoinCode(coinB);
    }

    public RateConverter(String coinA, String coinB, String depositAmt,  String sourceFlag) {
        this.originCoinA = coinA;
        this.originCoinB = coinB;
        this.coinA = ExchangeUtils.transferCoinCode(coinA);
        this.coinB = ExchangeUtils.transferCoinCode(coinB);
        this.depositAmt = depositAmt;
        this.sourceFlag = sourceFlag;

    }


    private String rateCalculation(String depositAmt, String originCoinA, String originCoinB){
        String rate = "0";
        try {
            JSONArray router = router(originCoinA, originCoinB);
            String amount = depositAmt;
            if (router.isEmpty()) {
                return rate;
            } else {
                // 解析 router
                for (Object o : router) {
                    JSONObject object = (JSONObject) o;
                    String routerName = object.getString("routerName");
                    String routerCoinA = object.getString("routerCoinA");
                    String routerCoinB = object.getString("routerCoinB");

                    switch (routerName) {
                        case "dex":
                            amount = executeDex(routerCoinA, routerCoinB, amount);
                            break;
                        case "v3":
                            amount = executeV3(routerCoinA, routerCoinB, amount);
                            break;
                        case "v2":
                            amount = executeV2(routerCoinA, routerCoinB, amount);
                            break;
                        case "ex":
                            amount = executeEx(routerCoinA, routerCoinB, amount);
                            break;
                        default:
                            amount = executeEx(routerCoinA, routerCoinB, amount);
                            break;
                    }
                }
                // 获取最终汇率
                rate = NumberValidationUtils.divide(amount, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
            }
        } catch (Exception e) {
            log.error("getBaseInfo.executeDex has error:", e);
        }
        return rate;
    }


    private JSONArray router(String originCoinA, String originCoinB){
        JSONArray router = new JSONArray();
        JSONArray dex = isDex(originCoinA, originCoinB);
        if (!dex.isEmpty()) {
            router.addAll(dex);
            return router;
        }
//        else {
//            JSONArray v3 = isUniSwapV3(originCoinA, originCoinB);
//            if (!v3.isEmpty()) {
//                router.addAll(v3);
//                return router;
//            }
//        }

        JSONArray v2 = isUniSwapV2(originCoinA, originCoinB);
        if (!v2.isEmpty()) {
            router.addAll(v2);
            return router;
        } else {
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "ex");
            objectA.put("routerCoinA", originCoinA);
            objectA.put("routerCoinB", originCoinB);
            router.add(objectA);
            return router;
        }
    }

    private JSONArray isUniSwapV2(String originCoinA, String originCoinB){
        String baseCoin = "USDT";
        JSONArray router = new JSONArray();
        String transferCoinA = ExchangeUtils.transferCoinCode(originCoinA);
        String transferCoinB = ExchangeUtils.transferCoinCode(originCoinB);

        String coinADexMarketInfo = getDexMarketKey(transferCoinA, baseCoin);
        String coinBDexMarketInfo = getDexMarketKey(transferCoinB, baseCoin);

        if (!ObjectUtil.isEmpty(coinBDexMarketInfo) && !ObjectUtil.isEmpty(coinADexMarketInfo)){
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "v2");
            objectA.put("routerCoinA", originCoinA);
            objectA.put("routerCoinB", baseCoin);

            JSONObject objectB = new JSONObject();
            objectB.put("routerName", "v2");
            objectB.put("routerCoinA", baseCoin);
            objectB.put("routerCoinB", originCoinB);

            router.add(objectA);
            router.add(objectB);
        } else if (ObjectUtil.isEmpty(coinADexMarketInfo) && !ObjectUtil.isEmpty(coinBDexMarketInfo)) {
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "ex");
            objectA.put("routerCoinA", originCoinA);
            objectA.put("routerCoinB", baseCoin);

            JSONObject objectB = new JSONObject();
            objectB.put("routerName", "v2");
            objectB.put("routerCoinA", baseCoin);
            objectB.put("routerCoinB", originCoinB);

            router.add(objectA);
            router.add(objectB);
        } else if (ObjectUtil.isEmpty(coinBDexMarketInfo) && !ObjectUtil.isEmpty(coinADexMarketInfo)) {
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "v2");
            objectA.put("routerCoinA", originCoinA);
            objectA.put("routerCoinB", baseCoin);

            JSONObject objectB = new JSONObject();
            objectB.put("routerName", "ex");
            objectB.put("routerCoinA", baseCoin);
            objectB.put("routerCoinB", originCoinB);

            router.add(objectA);
            router.add(objectB);
        }
        return router;
    }

    private JSONArray isDex(String originCoinA, String originCoinB){
        JSONArray router = new JSONArray();
        List<String> dexCoins = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.DEX_RATE_COIN).split(",")));
        CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
        CoinListPO coinCodeA = coinListMapper.selectByCoinCode(originCoinA);
        CoinListPO coinCodeB = coinListMapper.selectByCoinCode(originCoinB);
        JSONObject middleCodeJson = JSONObject.parseObject(DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE));
        String middleCodeA = middleCodeJson.getString(coinCodeA.getMainNetwork());
        String middleCodeB = middleCodeJson.getString(coinCodeB.getMainNetwork());
        if (dexCoins.contains(originCoinA) && dexCoins.contains(originCoinB)) {
            //判断中间币是否为同种币
            if (ExchangeUtils.isSameCoin(middleCodeA, middleCodeB)) {
                JSONObject objectA = new JSONObject();
                objectA.put("routerName", "dex");
                objectA.put("routerCoinA", originCoinA);
                objectA.put("routerCoinB", middleCodeA);

                JSONObject objectB = new JSONObject();
                objectB.put("routerName", "dex");
                objectB.put("routerCoinA", middleCodeB);
                objectB.put("routerCoinB", originCoinB);
                router.add(objectA);
                router.add(objectB);
            } else  {
                JSONArray uniSwapV2 = isUniSwapV2(middleCodeA, middleCodeB);
                if (!uniSwapV2.isEmpty()) {
                    router.addAll(uniSwapV2);
                    JSONObject objectB = new JSONObject();
                    objectB.put("routerName", "dex");
                    objectB.put("routerCoinA", middleCodeB);
                    objectB.put("routerCoinB", originCoinB);
                    router.add(objectB);
                } else {
                    JSONObject objectA = new JSONObject();
                    objectA.put("routerName", "dex");
                    objectA.put("routerCoinA", originCoinA);
                    objectA.put("routerCoinB", middleCodeA);

                    JSONObject objectMiddle = new JSONObject();
                    objectMiddle.put("routerName", "ex");
                    objectMiddle.put("routerCoinA", middleCodeA);
                    objectMiddle.put("routerCoinB", middleCodeB);

                    JSONObject objectB = new JSONObject();
                    objectB.put("routerName", "dex");
                    objectB.put("routerCoinA", middleCodeB);
                    objectB.put("routerCoinB", originCoinB);
                    router.add(objectA);
                    router.add(objectMiddle);
                    router.add(objectB);
                }

            }
        } else if (dexCoins.contains(originCoinA) && !dexCoins.contains(originCoinB)) {
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "dex");
            objectA.put("routerCoinA", originCoinA);
            objectA.put("routerCoinB", middleCodeA);
            router.add(objectA);
            JSONArray uniSwapV2 = isUniSwapV2(middleCodeA, originCoinB);
            if (!uniSwapV2.isEmpty()) {
                router.addAll(uniSwapV2);
            } else {
                JSONObject objectB = new JSONObject();
                objectB.put("routerName", "ex");
                objectB.put("routerCoinA", middleCodeA);
                objectB.put("routerCoinB", originCoinB);
                router.add(objectB);
            }
        } else if (!dexCoins.contains(originCoinA) && dexCoins.contains(originCoinB)) {
            JSONArray uniSwapV2 = isUniSwapV2(originCoinA, middleCodeB);
            if (!uniSwapV2.isEmpty()) {
                router.addAll(uniSwapV2);
            } else {
                JSONObject objectB = new JSONObject();
                objectB.put("routerName", "ex");
                objectB.put("routerCoinA", originCoinA);
                objectB.put("routerCoinB", middleCodeB);
                router.add(objectB);
            }
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "dex");
            objectA.put("routerCoinA", middleCodeB);
            objectA.put("routerCoinB", originCoinB);
            router.add(objectA);
        }
        return router;
    }

    private JSONArray isUniSwapV3(String originCoinA, String originCoinB){
        JSONArray router = new JSONArray();
        List<String> v3Coins = new ArrayList<>(Arrays.asList(redisUtil.get(v3Coin).split(",")));
        CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
        CoinListPO coinCodeA = coinListMapper.selectByCoinCode(originCoinA);
        CoinListPO coinCodeB = coinListMapper.selectByCoinCode(originCoinB);
        String transferCoinA = ExchangeUtils.transferCoinCode(originCoinA).toLowerCase();
        String transferCoinB = ExchangeUtils.transferCoinCode(originCoinB).toLowerCase();
        // 获取中间币
        JSONObject middleCodeJson = JSONObject.parseObject(DataUtils.getConfig(Constants.V3_EXCHANGE_RATE));
        String middleCodeA = middleCodeJson.getString(coinCodeA.getMainNetwork());
        String middleCodeB = middleCodeJson.getString(coinCodeB.getMainNetwork());
        if (v3Coins.contains(transferCoinA) && v3Coins.contains(transferCoinB)) {
            //判断中间币是否为同种币
            if (ExchangeUtils.isSameCoin(middleCodeA, middleCodeB)) {
                JSONObject objectA = new JSONObject();
                objectA.put("routerName", "v3");
                objectA.put("routerCoinA", originCoinA);
                objectA.put("routerCoinB", middleCodeA);

                JSONObject objectB = new JSONObject();
                objectB.put("routerName", "v3");
                objectB.put("routerCoinA", middleCodeB);
                objectB.put("routerCoinB", originCoinB);
                router.add(objectA);
                router.add(objectB);
            } else  {
                JSONArray uniSwapV2 = isUniSwapV2(middleCodeA, middleCodeB);
                if (!uniSwapV2.isEmpty()) {
                    router.addAll(uniSwapV2);
                    JSONObject objectB = new JSONObject();
                    objectB.put("routerName", "v3");
                    objectB.put("routerCoinA", middleCodeB);
                    objectB.put("routerCoinB", originCoinB);
                    router.add(objectB);
                } else {
                    JSONObject objectA = new JSONObject();
                    objectA.put("routerName", "ex");
                    objectA.put("routerCoinA", middleCodeA);
                    objectA.put("routerCoinB", middleCodeB);

                    JSONObject objectB = new JSONObject();
                    objectB.put("routerName", "v3");
                    objectB.put("routerCoinA", middleCodeB);
                    objectB.put("routerCoinB", originCoinB);
                    router.add(objectA);
                    router.add(objectB);
                }
            }
        } else if (v3Coins.contains(transferCoinA) && !v3Coins.contains(transferCoinB)) {
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "v3");
            objectA.put("routerCoinA", transferCoinA);
            objectA.put("routerCoinB", middleCodeA);
            router.add(objectA);
            JSONArray uniSwapV2 = isUniSwapV2(middleCodeA, originCoinB);
            if (!uniSwapV2.isEmpty()) {
                router.addAll(uniSwapV2);
            } else {
                JSONObject objectB = new JSONObject();
                objectB.put("routerName", "ex");
                objectB.put("routerCoinA", middleCodeA);
                objectB.put("routerCoinB", originCoinB);
                router.add(objectB);
            }
        } else if (!v3Coins.contains(transferCoinA) && v3Coins.contains(transferCoinB)) {
            JSONArray uniSwapV2 = isUniSwapV2(originCoinA, middleCodeB);
            if (!uniSwapV2.isEmpty()) {
                router.addAll(uniSwapV2);
            } else {
                JSONObject objectB = new JSONObject();
                objectB.put("routerName", "ex");
                objectB.put("routerCoinA", originCoinA);
                objectB.put("routerCoinB", middleCodeB);
                router.add(objectB);
            }
            JSONObject objectA = new JSONObject();
            objectA.put("routerName", "v3");
            objectA.put("routerCoinA", middleCodeB);
            objectA.put("routerCoinB", originCoinB);
            router.add(objectA);
        }
        return router;
    }



    private String executeDex(String originCoinA, String originCoinB, String depositAmt){
        String amount = "0";
        try {
            CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
            CoinListPO fromCoin = coinListMapper.selectByCoinCode(originCoinA);
            CoinListPO toCoin = coinListMapper.selectByCoinCode(originCoinB);

            String dexName = DataUtils.getConfig(Constants.DEX_EXCHANGE_RATE_NAME);
            JSONObject dexNameJson = JSONObject.parseObject(dexName);
            String channel = dexNameJson.getString(fromCoin.getMainNetwork());

            String fromTokenAddress = fromCoin.getContact();
            if (StringUtils.isEmpty(fromTokenAddress)) {
                fromTokenAddress = fromCoin.getNftContact();
            }
            String toTokenAddress = toCoin.getContact();
            if (StringUtils.isEmpty(toTokenAddress)) {
                toTokenAddress = toCoin.getNftContact();
            }
            String fromTokenAmt = NumberValidationUtils.multiply(depositAmt, NumberValidationUtils.pow(10, fromCoin.getCoinDecimal()), 0);
            String upperCase = fromCoin.getMainNetwork().toUpperCase();
            if (upperCase.equals("SOL")) {
                upperCase = "SOLANA";
            } else if (upperCase.equals("TRX")) {
                upperCase = "TRON";
            }
            DexQuoteResp quote = new DexQuoteResp();
            for (int i = 0; i < 3; i++) {
                quote = managerUtils.getDexClient().quote(DexQuoteReq.builder()
                        .channel(channel)
                        .dexName(channel)
                        .fromTokenAddress(fromTokenAddress)
                        .fromTokenChain(upperCase)
                        .toTokenAddress(toTokenAddress)
                        .toTokenChain(upperCase)
                        .fromTokenAmount(fromTokenAmt)
                        .build()
                );
                if (!ObjectUtils.isEmpty(quote)) {
                    break;
                }
            }
            String toTokenAmount = quote.getToTokenAmount();
            amount = StringUtils.isEmpty(toTokenAmount) ? "0" : toTokenAmount;
            return amount;
        } catch (Exception e) {
            log.error("getBaseInfo.executeDex has error:", e);
            return amount;
        }
    }


    private String executeV3(String originCoinA, String originCoinB, String depositAmt){
        String amount = "";
        try {
            CoinListMapper coinListMapper = managerUtils.getCoinListMapper();
            CoinListPO fromCoin = coinListMapper.selectByCoinCode(originCoinA);
            CoinListPO toCoin = coinListMapper.selectByCoinCode(originCoinB);

            String fromTokenAddress = fromCoin.getContact();
            if (StringUtils.isEmpty(fromTokenAddress)) {
                fromTokenAddress = fromCoin.getNftContact();
            }
            String toTokenAddress = toCoin.getContact();
            if (StringUtils.isEmpty(fromTokenAddress)) {
                toTokenAddress = toCoin.getNftContact();
            }

            String fromTokenAmt = NumberValidationUtils.multiply(depositAmt, NumberValidationUtils.pow(10, fromCoin.getCoinDecimal()), 0);

            AggrQuoteResp quote = new AggrQuoteResp();
            for (int i = 0; i < 3; i++) {
                quote = managerUtils.getAggrClient().quote(AggrQuoteReq.builder()
                        .equipmentNo("")
                        .sourceFlag("")
                        .fromTokenAddress(fromTokenAddress)
                        .fromTokenChain(fromCoin.getMainNetwork().toUpperCase())
                        .toTokenAddress(toTokenAddress)
                        .toTokenChain(fromCoin.getMainNetwork().toUpperCase())
                        .fromTokenAmount(fromTokenAmt)
                        .build()
                );
                if (!ObjectUtils.isEmpty(quote)) {
                    break;
                }
            }
            String toTokenAmount = quote.getToAmount();
            amount = StringUtils.isEmpty(toTokenAmount) ? "0" : toTokenAmount;
            return amount;
        } catch (Exception e) {
            log.error("getBaseInfo.executeV3 has error:", e);
            return amount;
        }
    }


    private String executeV2(String originCoinA, String originCoinB, String depositAmt){
        String amount = "0";
        try {
            String transferCoinA = ExchangeUtils.transferCoinCode(originCoinA);
            String transferCoinB = ExchangeUtils.transferCoinCode(originCoinB);
            String dexMarketInfo = getDexMarketKey(transferCoinA, transferCoinB);
            if (!ObjectUtil.isEmpty(dexMarketInfo)) {
                String rate = executeByUniSwapV2(dexMarketInfo, transferCoinA, transferCoinB, depositAmt);
                amount = NumberValidationUtils.multiply(rate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
            }
            return amount;
        } catch (Exception e) {
            log.error("getBaseInfo.executeV2 has error:", e);
            return amount;
        }
    }

    private String executeEx(String originCoinA, String originCoinB, String depositAmt){
        String amount = "0";
        try {
            String transferCoinA = ExchangeUtils.transferCoinCode(originCoinA);
            String transferCoinB = ExchangeUtils.transferCoinCode(originCoinB);
            String exMarkeInfo = getExMarketKey(transferCoinA, transferCoinB);
            if(!ObjectUtil.isEmpty(exMarkeInfo)){
                //直接换算
                String rate = executeNormal(exMarkeInfo, transferCoinA, transferCoinB, depositAmt);
                JSONObject coinRateJson = JSON.parseObject(rate).getJSONObject("depth");
                rate = coinRateJson.getJSONArray("1").getString(1);
                amount = NumberValidationUtils.multiply(rate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
                return amount;
            }
            //需要通过基本币
            String rate = executeByBaseCoin(transferCoinA, transferCoinB, depositAmt);
            JSONObject coinRateJson = JSON.parseObject(rate).getJSONObject("depth");
            rate = coinRateJson.getJSONArray("1").getString(1);
            amount = NumberValidationUtils.multiply(rate, depositAmt, Constants.SYS_DECIMAL_NUMBER_18);
            return amount;
        } catch (Exception e) {
            log.error("getBaseInfo.executeEx has error:", e);
            return amount;
        }
    }
}
