package com.swftcoin.swap.service;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.marketCmcCoinInfo.MarketCmcCoinInfoExtPO;
import com.swftcoin.db.dao.marketCmcCoinInfo.MarketCmcCoinInfoMapper;
import com.swftcoin.db.dao.marketCmcCoinInfo.MarketCmcCoinInfoPO;
import com.swftcoin.db.dao.platformExAddress.PlatformExAddressExtPO;
import com.swftcoin.db.dao.platformExAddress.PlatformExAddressMapper;
import com.swftcoin.db.dao.platformExAddress.PlatformExAddressPO;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.api.request.swap.AccountExchangeReq;
import com.swftcoin.swap.api.request.swap.QueryBaseInfoReq;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfo2VO;
import com.swftcoin.swap.application.applicationservice.SwapApplicationService;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.domainservice.ExchangeDomainService;
import com.swftcoin.swap.domain.domainservice.OrderDomainService;
import com.swftcoin.swap.domain.model.order.MarketInfoDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.*;
import com.swftcoin.swap.starter.SwftcoinSwapStarterApplication;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
@Slf4j
public class SwapApplicationServiceTest {

    @Autowired
    private SwapApplicationService swapApplicationService;
    @Autowired
    private OrderDomainService orderDomainService;

    @Autowired
    private ManagerUtils managerUtils;
    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private ExchangeDomainService exchangeDomainService;

    @Autowired
    private PlatformExAddressMapper platformExAddressMapper;

    @Autowired
    private MarketCmcCoinInfoMapper marketCmcCoinInfoMapper;


    //    @Test
    public void advancedSwap() throws Exception {
        String json = "{\"equipmentNo\":\"UygOzjU7Aw5t7rtMK8wNpyqbTM0fgF3s\",\"sourceType\":\"H5\",\"userNo\":\"982541479@qq.com\",\"sessionUuid\":\"\",\"depositCoinCode\":\"NKN(ERC20)\",\"receiveCoinCode\":\"SWFTC\",\"depositCoinAmt\":59087.066779,\"receiveCoinAmt\":6035776.645838472,\"receiveSwftAmt\":1181.74133558,\"destinationAddr\":\"0x11c7f8beddaa009ee33709f6a957467e2825b0ad\",\"refundAddr\":\"NKNRUahbwYt35QZ2qXHHo7wkxtVZiP7nhQDh\",\"sourceFlag\":null}";
        AccountExchangeReq accountExchangeReq = JSON.parseObject(json, AccountExchangeReq.class);
//        swapApplicationService.advancedSwap(accountExchangeReq);

    }

//    @Test
    public void queryBaseInfo2() {
        String json = "{\"depositCoinCode\":\"FWC(BSC)\",\"receiveCoinCode\":\"BNB(BSC)\",\"changeType\":\"advanced\"}";

        QueryBaseInfoReq queryBaseInfoReq = JSON.parseObject(json, QueryBaseInfoReq.class);
        QueryBaseInfo2VO queryBaseInfo2VO = swapApplicationService.queryBaseInfo2(queryBaseInfoReq);
        System.out.println(queryBaseInfo2VO);

    }

//    @Test
    public void getBean() throws Exception {
        String beanName = ContextBeanUtils.formatBlockChainPathBeanName("WIN(TRON)");
        BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
        String balance = baseBlockChainPath.getBalance();

        System.out.println();
    }

//    @Test
    public void verifyAddressByCodeTest() throws Exception {

//        boolean b = VerifyUtils.verifyAddressByCode("MKjwBGu72QkiXD7BaKrvRSPsPqmYD6DHSW", "GRLC");
//
//        System.out.println(b);


        //调用交易系统查子账号状态
        if(!exchangeDomainService.getSubAccountInfo("okex004", "proKar00067", "1231231231")){
            //不可用, 则改为FORBID, 同时continue
            PlatformExAddressExtPO platformExAddressExtPO = new PlatformExAddressExtPO();
            platformExAddressExtPO.setExName("okex004");
            platformExAddressExtPO.setSwapType("proKar00067");
            List<PlatformExAddressPO> platformExAddressPOS = platformExAddressMapper.selectByParams(platformExAddressExtPO);

            platformExAddressPOS.forEach(x ->{
                x.setIsAvail("FORBID");
            });

            platformExAddressMapper.updateBatch(platformExAddressPOS);
            System.out.println();
        }
    }


//    @Test
    public void sendCoin() throws Exception {
        String s = BlockChainUtils.sendCoinByAddress("ETH",
                "1231",
                "312312",
                "3242",
                "1231", "");
        System.out.println(s);
    }

//    @Test
    public void getCoinCodeBalanceTest() throws Exception {
        String s = BlockChainUtils.getCoinCodeBalance("BLOCX", "B62hcLWtz7HhrLUhjVrHvAMGCvUToBBye7");
        System.out.println(s);
    }


//    @Test
    public void checkBaseCoinDepth() {
        String receiveCoinCode = "HT(HECO)";
        String depositCoinCode = "BNB(BSC)";
        String depositCoinAmt = "1000";
        String balance = redisUtil.get("Balance");
        JSONArray balanceJson = JSON.parseArray(balance);
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();

        String exchanges = DataUtils.getConfig(Constants.CHECK_DEPTH_EXCHANGE + receiveCoinCode);
        if(!ObjectUtils.isEmpty(exchanges)){

            //交易所
            List<String> exchangeList = new ArrayList<>(Arrays.asList(exchanges.split(",")));
            for (String exchange : exchangeList) {
                String baseCoins = DataUtils.getConfig(Constants.CHECK_DEPTH_EXCHANGE_COIN + exchange + "_" +receiveCoinCode);

                if(!ObjectUtils.isEmpty(baseCoins)){
                    //交易所配置的中间币
                    List<String> baseCoinList = new ArrayList<>(Arrays.asList(baseCoins.split(",")));
                    for (String baseCoin : baseCoinList) {
                        //存币数量换算成中间币
                        String baseCoinBalance = CoinBalanceUtils.transferCoinBalance
                                (
                                        priceMap,
                                        ExchangeUtils.transferCoinCode(depositCoinCode.toUpperCase(Locale.ROOT)),
                                        ExchangeUtils.transferCoinCode(baseCoin.toUpperCase(Locale.ROOT)),
                                        depositCoinAmt
                                );
                        //查询交易所余额
                        for (int i = 0; i < balanceJson.size(); i++) {
                            JSONObject jsonObject = balanceJson.getJSONObject(i);
                            String name = jsonObject.getString("name");
                            if(!ObjectUtils.isEmpty(name) && name.equalsIgnoreCase(exchange)){
                                JSONObject exchangeBalanceJson = jsonObject.getJSONObject("balance");
                                String exchangeBalance = exchangeBalanceJson.getString(baseCoin.toLowerCase(Locale.ROOT));
                                if(!ObjectUtils.isEmpty(exchangeBalance)
                                        && NumberValidationUtils.compare(exchangeBalance, baseCoinBalance) < 0){

                                    String title = "【警告】订单号 "+ "test-xz" +", 中间币" + baseCoin + " 交易所余额不足";
                                    String content = "【警告】订单号: " + "test-xz" +
                                            ", 交易所: " + exchange +
                                            ", 交易所数量: " + exchangeBalance +
                                            ", 交易所所需最小数量: " + baseCoinBalance +
                                            ", 处理方式:" +
                                            " 向 [" + exchange + "] 交易所充值最少 [" + baseCoinBalance +" ] [" + baseCoin + "],不需要手动改状态,程序会自动检测"
                                            ;
                                    SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                                }
                            }
                        }
                    }
                }
            }
        }
    }


//    @Test
    public void checkAmlAddrTest() throws Exception {
//        boolean b = BlacklistUtils.checkAmlAddr("SWFTC(BSC)", "0x20740ABeB6224D656BF6D78aa673d8b6Bc611fD6", managerUtils);
//        System.out.println();
        List<String> evmlist = new ArrayList<>(Arrays.asList("BASE", "LINEA", "ZKSYNC", "SCROLL", "MANTA", "ETH", "OKTC", "ARBITRUM", "DIS", "OP", "AVAXC", "BSC", "POLYGON"));
        CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();;
        coinOrderExtPO.setDetailState("receive_complete");
        coinOrderExtPO.setMinCreateTime("2024-08-06 00:00:00");
        List<CoinOrderPO> coinOrderPOS = managerUtils.getCoinOrderMapper().selectByParams(coinOrderExtPO);
        for (int i = 0; i < coinOrderPOS.size(); i++) {
            CoinOrderPO coinOrderPO = coinOrderPOS.get(i);
            String depositCoinCode = coinOrderPO.getDepositCoinCode();
            String refundAddr = coinOrderPO.getRefundAddr();

            String mainNetwork = managerUtils.getCoinListMapper().selectByCoinCode(depositCoinCode).getMainNetwork();
            if(mainNetwork.equals("ARB")){
                mainNetwork = "ARBITRUM";
            }else if (mainNetwork.equals("Optimism")){
                mainNetwork = "OP";
            }else if (mainNetwork.equals("OKExChain")){
                mainNetwork = "OKTC";
            }
            if(evmlist.contains(mainNetwork)){
                JSONObject params = new JSONObject();
                params.put("fromAddress", refundAddr);
                params.put("chainShortName", mainNetwork);
                String post = HttpUtil.post("https://www.swftc.info/gt/spider/blockchain/queryAddress", params.toJSONString());
                log.info("orderId: " + coinOrderPO.getOrderId() + ", result: " + post +", address: " + refundAddr);

            }
        }
    }


//    @Test
    public void countUsdt() throws Exception {
        CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
        coinOrderExtPO.setMinCreateTime("2020-01-1 00:00:00");
        coinOrderExtPO.setMaxCreateTime("2021-01-1 00:00:00");
        List<String> detailStateListIn = new ArrayList<>();
        detailStateListIn.add("receive_complete");
        detailStateListIn.add("refund_complete");
        coinOrderExtPO.setDetailStateListIn(detailStateListIn);
        List<CoinOrderPO> coinOrderPOS = managerUtils.getCoinOrderMapper().selectByParams(coinOrderExtPO);

        ArrayList<String> exSameCoinUsdt = new ArrayList<>(Arrays.asList(redisUtil.get("EX_SAME_COIN_USDT").split(",")));

        for (int i = 0; i < coinOrderPOS.size(); i++) {
            try {
                CoinOrderPO coinOrderPO = coinOrderPOS.get(i);
                if(!ObjectUtils.isEmpty(coinOrderPO.getSwapUsdtAmt())){
                    continue;
                }

                if(exSameCoinUsdt.contains(coinOrderPO.getDepositCoinCode()) ){
                    CoinOrderPO coinOrderPO2 = new CoinOrderPO();
                    coinOrderPO2.setId(coinOrderPO.getId());
                    coinOrderPO2.setSwapUsdtAmt(coinOrderPO.getDepositCoinAmt());
                    managerUtils.getCoinOrderMapper().updateByPrimaryKeySelective(coinOrderPO2);
                    continue;
                }
                if(exSameCoinUsdt.contains(coinOrderPO.getReceiveCoinCode()) ){
                    CoinOrderPO coinOrderPO2 = new CoinOrderPO();
                    coinOrderPO2.setId(coinOrderPO.getId());
                    coinOrderPO2.setSwapUsdtAmt(coinOrderPO.getReceiveCoinAmt());
                    managerUtils.getCoinOrderMapper().updateByPrimaryKeySelective(coinOrderPO2);
                    continue;
                }


                String amt = coinOrderPO.getDepositCoinAmt();
                MarketCmcCoinInfoExtPO record = new MarketCmcCoinInfoExtPO();
                record.setMarketCode(coinOrderPO.getDepositCoinCode());
                List<MarketCmcCoinInfoPO> marketCmcCoinInfoPOS = marketCmcCoinInfoMapper.selectByList(record);
                if(CollectionUtils.isEmpty(marketCmcCoinInfoPOS)){
                    record.setMarketCode(coinOrderPO.getReceiveCoinCode());
                    marketCmcCoinInfoPOS = marketCmcCoinInfoMapper.selectByList(record);
                    if(CollectionUtils.isEmpty(marketCmcCoinInfoPOS)){
                        CoinOrderPO coinOrderPO2 = new CoinOrderPO();
                        coinOrderPO2.setId(coinOrderPO.getId());
                        coinOrderPO2.setSwapUsdtAmt("0");
                        managerUtils.getCoinOrderMapper().updateByPrimaryKeySelective(coinOrderPO2);
                        continue;
                    }

                    amt = coinOrderPO.getReceiveCoinAmt();
                }

                Date createTime = coinOrderPO.getCreateTime();
                DateTime dateTime = DateUtil.beginOfDay(createTime);
                DateTime entTime = DateUtil.endOfDay(createTime);

                String url = "https://api.coinmarketcap.com/data-api/v3.1/cryptocurrency/historical";
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("id", marketCmcCoinInfoPOS.get(0).getCmcCoinId());
                jsonObject.put("timeStart", dateTime.getTime() / 1000);
                jsonObject.put("timeEnd", entTime.getTime() / 1000);
                jsonObject.put("interval", "1d");

                String s = HttpUtil.get(url, jsonObject);
                if(ObjectUtil.isEmpty(s)){
                    continue;
                }

                JSONObject result = JSON.parseObject(s);
                if(ObjectUtil.isEmpty(result.getJSONObject("data")) || CollectionUtils.isEmpty(result.getJSONObject("data").getJSONArray("quotes"))){
                    continue;
                }

                JSONObject quote = result.getJSONObject("data").getJSONArray("quotes").getJSONObject(0).getJSONObject("quote");
                String open = quote.getString("open");
                String close = quote.getString("close");

                String divide = NumberValidationUtils.divide(NumberValidationUtils.add(open, close, Constants.SYS_DECIMAL_NUMBER_18), "2", Constants.SYS_DECIMAL_NUMBER_18);
                String usdt = NumberValidationUtils.multiply(amt, divide, Constants.SYS_DECIMAL_NUMBER_8);
                System.out.println(usdt);


                CoinOrderPO coinOrderPO2 = new CoinOrderPO();
                coinOrderPO2.setId(coinOrderPO.getId());
                coinOrderPO2.setSwapUsdtAmt(usdt);
                managerUtils.getCoinOrderMapper().updateByPrimaryKeySelective(coinOrderPO2);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println();
        }

    }
}