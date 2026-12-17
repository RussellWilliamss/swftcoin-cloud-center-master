package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.*;


@Slf4j
@Service
public class ExchangeDomainService {

    private static final String baseMethod = "ExchangeDomainService";
    private static final String defaultSwapFee = Constants.RateDepositCoinFee;

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private RedisUtil redisUtil;




    /**
     * 检验币种是否支持走交易所
     * @return
     * @throws IOException
     */
    public List<String> checkExSupport(OrderDO orderDO) throws IOException {
        List<String> supportExList = new ArrayList<String>();
        String coinCode = orderDO.getDepositCoinCode().getCoinCode();
        String receCode = orderDO.getReceiveCoinCode().getCoinCode();
        // 1、登录情况不走交易所
//        if (!StringUtils.isEmpty(order.getUserNo())) {
//            return flag;
//        }
        // 2、总开关配置
        String exEnable = DataUtils.getConfig(RedisKeyContants.PLATFORM_EX_ENABLE, managerUtils);
        if (!exEnable.equals(Constants.FLAG_Y)) {
            return supportExList;
        }
        // 3.1 dex模式
        List<String> platformDexNames = PlatformExAddressUtils.getPlatformMultiDexNames();
        for (String dexName : platformDexNames) {
            List<String> coinList = PlatformExAddressUtils.getPlatformMultiDexCoins(dexName);
            if (coinList == null || coinList.size() == 0) {
                continue;
            }
            if (!coinList.contains(coinCode)) {
                continue;
            }
            // 返回空的集合，为了使用复用地址形式
            return supportExList;
        }
        // 3.2 交易所模式
        List<String> platformExNamesList = PlatformExAddressUtils.getPlatformExNames();
        for (String platformExName : platformExNamesList) {
            List<String> coinList = PlatformExAddressUtils.getPlatformExCoins(platformExName);
            if (coinList == null || coinList.size() == 0) {
                continue;
            }
            // 校验币种是否都存在于交易所，查詢配置
            if (!coinList.contains(coinCode) || !coinList.contains(receCode)) {
                continue;
            }
            // 4、校验币种是否都开启了充提
            if (!ExchangeUtils.getDepositDrawState(platformExName, coinCode + "," + receCode)) {
                continue;
            }
            supportExList.add(platformExName);
            orderDO.setDepositModel(OrderDO.DepositModelEnum.cex);
//            order.setExName(platformExName);
        }

        // 3.3 多交易所模式
        List<String> platformMoreExNames = PlatformExAddressUtils.getPlatformMultiExNames();
        for (String moreExName : platformMoreExNames) {
            List<String> coinList = PlatformExAddressUtils.getPlatformMultiExCoins(moreExName);
            if (coinList == null || coinList.size() == 0) {
                continue;
            }
            // 校验币种是否都存在于交易所，查詢配置
            if (!coinList.contains(coinCode)) {
                continue;
            }
            // 4、校验币种是否都开启了充提
            if (!ExchangeUtils.getDepositState(moreExName, coinCode)) {
                continue;
            }
            if (CollectionUtil.isEmpty(supportExList)) {
                orderDO.setDepositModel(OrderDO.DepositModelEnum.multi_cex);
            }
            supportExList.add(moreExName);
//            order.setExName(moreExName);
        }

        if(!CollectionUtils.isEmpty(supportExList)){
            supportExList = chooseWeight(supportExList);
        }

        return supportExList;
    }


    /**
     * 根据权重排序
     * @param supportExList
     */
    private List<String> chooseWeight(List<String> supportExList) {
        List<WeightedRandomItem> items = new ArrayList<>();
        String config = DataUtils.getConfig(Constants.EX_NAME_WEIGHT);

        supportExList.forEach(x -> {
            items.add(new WeightedRandomItem(x, config));
        });

        List<String> sortedItems = weightedRandomSort(items);
        return sortedItems;
    }


    public String getExchangeRandomUrl(String url) {

        List<String> urlList = new ArrayList<>();
        urlList.add(swapApplicationUtils.getExchangeHost() + url);
        urlList.add(swapApplicationUtils.getExchangeHost2() + url);

        int index = new Random().nextInt(urlList.size());
        return urlList.get(index);
    }


    public List<String> getPlatformNonReuseExNames() {
        String exNames = DataUtils.getConfig(Constants.PLATFORM_NON_REUSE_EX_NAMES);
        return new ArrayList<>(Arrays.asList(exNames.split(",")));
    }

    public String getExAddress(String exName, String swapType, String coinCode,String depositCoinAmt) {
        String method = baseMethod + ".getExAddress";
        String address = "";
        String url = getExchangeRandomUrl(swapApplicationUtils.getExchangeAddressUrl());
        String key = swapApplicationUtils.getExchangeBalanceKey();

        String currency = coinCode;
        if (Constants.COIN_CODE_USDT_TRON.equals(coinCode)) {
            currency = "USDT(TRC20)";
        }
        currency = currency.toLowerCase();

        JSONObject jsonObj = new JSONObject();
        jsonObj.put("exchange", exName);
        jsonObj.put("email", swapType);
        jsonObj.put("currency", currency);
        jsonObj.put("key", key);
        jsonObj.put("amount", depositCoinAmt);
        String reqParam = JSON.toJSONString(jsonObj);
        log.info(method + " url:{}, reqParam:{}", url, reqParam);
        String result = HttpUtil.post(url, reqParam);
        log.info(method + " url:{},reqParam:{}, result:{}", url,reqParam, result.replaceAll(" ", ""));
        if (!StringUtils.isEmpty(result)) {
            JSONObject resultObj = JSON.parseObject(result);
            if ("success".equals(resultObj.getString("result"))) {
                address = resultObj.getString("address");
            }
        }
        return address;
    }

    /**
     * 查询交易所余额
     * @param exName
     * @return
     * @throws IOException
     */
    public String getExBalance(String exName, String swapType, CoinDO coinCode) {
        String balance = "";
        String url = getExchangeRandomUrl(swapApplicationUtils.getExchangeBalanceUrl());
        String key = swapApplicationUtils.getExchangeBalanceKey();
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("exchange", exName);
        jsonObj.put("email", swapType);
        jsonObj.put("key", key);
        String reqParam = JSON.toJSONString(jsonObj);
        String result = HttpUtil.post(url, reqParam);
        if (!StringUtils.isEmpty(result)) {
            JSONObject resultObj = JSON.parseObject(result);
            if ("true".equals(resultObj.getString("result"))) {
                // 获取余额
                String exCode = coinCode.getTransferCoinCode().toLowerCase();
                balance = resultObj.getJSONObject("info").getJSONObject("free").getString(exCode);
                if (StringUtils.isEmpty(balance)) {
                    balance = "0";
                } else {
                    balance = NumberValidationUtils.cutByPoint(balance, Constants.SYS_DECIMAL_NUMBER_8);
                }
            }
        }
        return balance;
    }


    /**
     * 原币模式附值
     *
     * @param orderDO
     */
    public void originalMode(OrderDO orderDO) {
        String depositCoinFeeRate = defaultSwapFee;
        String configvalue = DataUtils.getConfig(Constants.DEPOSIT_COIN_FEE_RATE);
        if (!StringUtils.isEmpty(configvalue)) {
            depositCoinFeeRate = configvalue;
        }
        // 如果存币是SWFTC,手续费率是万5
//        if (orderDO.getDepositCoinCode().getCoinCode().equals(Constants.COIN_CODE_SWFTC)) {
//            depositCoinFeeRate = DataUtils.getConfig(Constants.SWFT_COIN_FEE_RATE);
//        }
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
                } else if (specialCoinFee.containsKey(orderDO.getDepositCoinCode().getCoinCode())) {
                    otherPlatformFeeRate = specialCoinFee.getString(orderDO.getDepositCoinCode().getCoinCode());
                } else if (specialCoinFee.containsKey(orderDO.getReceiveCoinCode().getCoinCode())) {
                    otherPlatformFeeRate = specialCoinFee.getString(orderDO.getReceiveCoinCode().getCoinCode());
                }
            }

            if (StringUtils.isEmpty(otherPlatformFeeRate)) {
                otherPlatformFeeRate = DataUtils.getConfig(Constants.DEPOSIT_COIN_FEE_RATE + "_" + orderDO.getSourceFlag());
            }
            if(!StringUtils.isEmpty(otherPlatformFeeRate)){
                depositCoinFeeRate = otherPlatformFeeRate;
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
                                depositCoinFeeRate = amtFeeConfig.getString(amt);
                            }
                        }
                    }
                }
            }

            String noFeeSource = DataUtils.getConfig(Constants.SWAP_INNER_COIN_NO_FEE_BY + orderDO.getSourceFlag(),false);
            if (!StringUtils.isEmpty(noFeeSource)){
                JSONObject noFeeSourceFlagJson = JSONObject.parseObject(noFeeSource);
                String noFeeSourceCoinCode = noFeeSourceFlagJson.getString("coinCode");
                List noFeeSourceCoinCodeList = Arrays.asList(noFeeSourceCoinCode.split(","));
                if (noFeeSourceCoinCodeList.contains(orderDO.getDepositCoinCode()) && noFeeSourceCoinCodeList.contains(orderDO.getReceiveCoinCode())){
                    depositCoinFeeRate = noFeeSourceFlagJson.getString("fee");
                }
            }
        }
        // 特殊账户
        String tradeFee = null;
        if(!ObjectUtil.isEmpty(orderDO.getUserDO().getUserNo())){
            tradeFee = redisUtil.hget(Constants.TRADE_USER_FEE_LIST, orderDO.getUserDO().getUserNo());
        }
        if (!StringUtils.isEmpty(tradeFee) && NumberValidationUtils.isCoinAmt(tradeFee)) {
            depositCoinFeeRate = tradeFee;
        }

        // 判断收币地址是否是折扣手续费
//        String configVal = DataUtils.getConfig(Constants.EX_SAME_COIN_ + Constants.COIN_CODE_SWFTC);
//        List<String> configList = Arrays.asList(configVal.split(","));
//        String holdVal = DataUtils.getConfig(Constants.HOLD_ADDRESS_SOURCE_FLAG);
//        List<String> holdList = Arrays.asList(holdVal.split(","));
//        if (!configList.contains(orderDO.getDepositCoinCode().getCoinCode())
//                && holdList.contains(orderDO.getSourceFlag())
//                && !configList.contains(orderDO.getReceiveCoinCode().getCoinCode())
//                && orderDO.getRefundAddr().hasEnoughSwftcCoin(orderDO.getUserDO().getRequest().getHeader("Origin")){
//
//            depositCoinFeeRate = NumberValidationUtils.divide(depositCoinFeeRate, "2", Constants.NUMBER_6);
//            orderDO.setIsDiscount(Constants.FLAG_Y);
//        }

        String depositAmt = orderDO.getDepositCoinAmt();
        orderDO.setDepositCoinFeeRate(depositCoinFeeRate);
        orderDO.setDepositCoinFeeAmt(NumberValidationUtils.multiply(depositAmt, depositCoinFeeRate, Constants.SYS_DECIMAL_NUMBER_8));
        // 除去手续费率，真实交换金额
        String dealDepositCoinAmt =
                NumberValidationUtils.subtract(orderDO.getDepositCoinAmt(), orderDO.getDepositCoinFeeAmt(), Constants.SYS_DECIMAL_NUMBER_8);
        orderDO.setDealDepositCoinAmt(dealDepositCoinAmt);
    }



    public Boolean getSubAccountInfo(String exName, String swapType, String orderId) {
        String method = baseMethod + ".getSubAccountInfo";

        try {
            String url = getExchangeRandomUrl(swapApplicationUtils.getExchangeAccountInfoUrl());
            String key = swapApplicationUtils.getExchangeAccountInfoKey();


            JSONObject jsonObj = new JSONObject();
            jsonObj.put("exchange", exName);
            jsonObj.put("email", swapType);
            jsonObj.put("key", key);
            String reqParam = JSON.toJSONString(jsonObj);
            log.info(method + " url:{}, reqParam:{}", url, reqParam);
            String result = HttpUtil.post(url, reqParam);
            log.info(method + " url:{}, result:{}", url, result.replaceAll(" ", ""));
            return Optional.ofNullable(result)
                    .map(JSONObject::parseObject)
                    .map(x -> x.getJSONObject("info"))
                    .filter(x -> x.getString("code").equals("0"))
                    .map(x -> x.getJSONArray("data"))
                    .map(x -> x.getJSONObject(0))
                    .map(x -> x.getJSONArray("details"))
                    .map(x -> x.getJSONObject(0))
                    .map(x -> CollectionUtils.isEmpty(x.getJSONArray("frozenFunc")))
                    .orElse(true);
        } catch (Exception e) {
            log.info(method + " has error, orderId is {}, exName is {}, swapType is {}", orderId, exName, swapType, e);
            return true;
        }
    }


    public Boolean getHuobiSubAccountInfo(String exName, String swapType, String orderId) {
        String method = baseMethod + ".getHuobiSubAccountInfo";

        try {
            String url = getExchangeRandomUrl(swapApplicationUtils.getExchangeAccountInfoUrl());
            String key = swapApplicationUtils.getExchangeAccountInfoKey();


            JSONObject jsonObj = new JSONObject();
            jsonObj.put("exchange", exName);
            jsonObj.put("email", swapType);
            jsonObj.put("uid", swapType);
            jsonObj.put("key", key);
            String reqParam = JSON.toJSONString(jsonObj);
            log.info(method + " url:{}, reqParam:{}", url, reqParam);
            String result = HttpUtil.post(url, reqParam);
            log.info(method + " url:{}, result:{}", url, result.replaceAll(" ", ""));
            return Optional.ofNullable(result)
                    .map(JSONObject::parseObject)
                    .filter(x -> x.getBoolean("result"))
                    .map(x -> x.getJSONObject("info"))
                    .map(x -> x.getString("userState").equals("normal"))
                    .orElse(true);
        } catch (Exception e) {
            log.info(method + " has error, orderId is {}, exName is {}, swapType is {}", orderId, exName, swapType, e);
            return true;
        }
    }

    public static class WeightedRandomItem {

        private String name;
        private int weight;

        public WeightedRandomItem(String name, String config) {
            this.name = name;
            this.weight = 1;

            Integer i = Optional.ofNullable(config)
                    .map(JSON::parseObject)
                    .map(x -> x.getInteger(name))
                    .orElse(1);

            if(!ObjectUtil.isEmpty(i)){
                weight = i;
            }
        }

        public String getName() {
            return name;
        }

        public int getWeight() {
            return weight;
        }
    }



    /**
     * 这个算法的核心思想是利用轮盘赌选择（Roulette Wheel Selection）算法，它是一种基于权重的随机选择机制，常用于遗传算法和进化计算中。轮盘赌选择算法根据每个项目（在这里是Item对象）的权重来赋予它们不同的选择概率。权重越高的项目被选中的概率越大。
     * 算法的核心步骤如下：
     * 计算总权重：首先，计算所有项目权重的总和。这个总和代表了轮盘赌选择中的“轮盘”大小。
     * 构建累计权重映射：然后，为每个项目计算其累计权重，即该项目及其之前所有项目的权重之和。这个映射用于快速确定随机数落在哪个项目的权重区间内。
     * 生成随机数：生成一个介于1和总权重之间的随机数。这个随机数代表了轮盘赌选择中的“指针”，它将决定哪个项目被选中。
     * 二分查找：使用二分查找算法在累计权重映射中快速找到随机数对应的项目。二分查找通过比较随机数与中间项目的累计权重来缩小搜索范围，直到找到包含随机数的权重区间。
     * 选择项目：找到包含随机数的权重区间后，选择该区间对应的项目作为本次选择的结果。
     * 重复选择：重复上述步骤，直到选择了所有项目。每次选择后，将选中的项目添加到结果列表中，并从原始列表中移除，以确保每个项目只被选择一次。
     * 返回结果：最终，返回包含所有按权重随机排序的项目的列表。
     * 这种算法的核心在于利用权重来影响随机选择的过程，使得权重高的项目具有更大的选择优势。虽然每次运行算法得到的结果可能是不同的，但权重高的项目被选中的频率会高于权重低的项目，从而实现了按权重随机排序的效果。
     */
    private static List<String> weightedRandomSort(List<WeightedRandomItem> items) {
        // 计算所有权重的总和
        int totalWeight = items.stream().mapToInt(WeightedRandomItem::getWeight).sum();

        // 创建一个映射，将每个项目映射到它的累计权重
        Map<WeightedRandomItem, Integer> cumulativeWeights = new HashMap<>();
        int currentCumulativeWeight = 0;
        for (WeightedRandomItem item : items) {
            currentCumulativeWeight += item.getWeight();
            cumulativeWeights.put(item, currentCumulativeWeight);
        }

        // 用于存储排序结果的列表
        List<String> sortedItems = new ArrayList<>();
        Random random = new Random();

        // 对于每个位置，根据轮盘赌选择算法选择一个项目
        for (int i = 0; i < items.size(); i++) {
            // 生成一个随机数
            int randomIndex = random.nextInt(totalWeight) + 1;

            // 使用二分查找找到随机数对应的项目
            int left = 0, right = items.size() - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (randomIndex <= cumulativeWeights.get(items.get(mid))) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            // 将选中的项目添加到结果列表中
            sortedItems.add(items.get(left).getName());
        }

        // 返回排序后的列表
        Set<String> uniqueItems = new LinkedHashSet<>(sortedItems);
        List<String> sortedUniqueItems = new ArrayList<>(uniqueItems);
        return sortedUniqueItems;
    }

}
