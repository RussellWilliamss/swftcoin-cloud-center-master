package com.swftcoin.swap.converter;

import cn.hutool.http.HttpUtil;
import cn.hutool.log.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.infrastructure.converter.RateConverter;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.starter.SwftcoinSwapStarterApplication;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
@Slf4j
public class RateConverterTest {

    @Autowired
    private RedisUtil redisUtil;

    /**
     * 测试汇率
     */
//    @Test
    public void calculateCoinToCoinRateTest(){
        RateConverter rateConverter = new RateConverter("HT(HECO)", "XRP", "6000", "swft");
        String rate = rateConverter.calculateCoinToCoinRate();
        System.out.println(rate);
    }

    /**
     * 测试汇率
     */
//    @Test
    public void checkRateTest(){
        String oldRate = redisUtil.get("BTCtoSWFTC");
        String newRate = RateUtils.getNewRate("BTC", "SWFTC");
        boolean b = RateUtils.checkRate(oldRate, newRate, "0.05", "BTC", "MATIC");
        System.out.println();
    }

    /**
     * 测试汇率
     */
//    @Test
    public void checkDexRateTest3(){
        RateConverter rateConverter = new RateConverter("XRP", "SAVE(BSC)", "575", "swft");
        String rate = rateConverter.calculateCoinToCoinRate();
        System.out.println(rate);
    }

    /**
     * 测试汇率 1461442181275.68707989469935486
     * 2541871263.963943332314572622
     *0.000000000383566318
     * 0.000000000388625789
     * 0.000000000384229432
     */
//    @Test
    public void checkDexRateTest(){
        RateConverter rateConverter = new RateConverter("SAVE(BSC)", "XRP", "1893807648771.312295", "swft");
        String rate = rateConverter.calculateCoinToCoinRate();
        System.out.println(rate);
    }

    /**
     * 测试汇率
     */
//    @Test
    public void checkDexRateTest222(){
        RateConverter rateConverter = new RateConverter("USDT(BSC)", "SAVE(BSC)", "300.775", "swft");
        String rate = rateConverter.calculateCoinToCoinRate();
        System.out.println(rate);
    }

    /**
     * 测试汇率
     */
//    @Test
    public void checkDexRateTest11(){
        RateConverter rateConverter = new RateConverter("BET(HECO)", "USDT(BSC)", "901331.542894", "swft");
//        BigDecimal multiply2Big = new BigDecimal(multiply2);
    }

    /**
     * 测试汇率
     */
//    @Test
    public void checkDexRateTest22(){
        String str = "AAVE_SWFTC_10_%" +
                "ADA_AVAX(C-Chain)_270.67_%" +
                "ADA_BTC_1104_%" +
                "ADA_BTC_158_%" +
                "ADA_BTC_669.826088_%" +
                "ADA_BTC_800_%" +
                "ADA_CRU_3000_%" +
                "ADA_ETH_85_%" +
                "ADA_ETH_94.1_%" +
                "ADA_ETH_95_%" +
                "ADA_NKN_127_%" +
                "ADA_SOL_261.099827_%" +
                "ADA_USDT(TRON)_148_%" +
                "ADA_VET_3125_%" +
                "ADA_XRP_1000_%" +
                "ADA_XRP_357_%" +
                "ALGO_GBEX(XDC)_263_%" +
                "ALGO_XDC_1176.948451_%" +
                "ALGO_XRP_775_%" +
                "ALGO_XSP(XDC)_180_%" +
                "APT_ETH_247.02672_%" +
                "ATOM_BNB(BSC)_4.8_%" +
                "ATOM_BTC_10.16852_%" +
                "ATOM_BTC_100_%" +
                "ATOM_BTC_23_%" +
                "ATOM_BTC_79_%" +
                "ATOM_DOT_5.1_%" +
                "ATOM_LTC_82.658247_%" +
                "ATOM_SOL_35.5_%" +
                "ATOM_SOL_9_%" +
                "ATOM_XLM_40_%" +
                "ATOM_XRP_4.99285_%" +
                "AVAX(C-Chain)_BNB(opBNB)_2.535319_%" +
                "AVAX(C-Chain)_ETH_8.698297_%" +
                "AVAX(C-Chain)_FTM_1.8_%" +
                "AVAX(C-Chain)_SEI_2.3_%" +
                "AVAX(C-Chain)_TRX_600_%" +
                "AVAX(C-Chain)_USDT(BSC)_14.86_%" +
                "AVAX(C-Chain)_XRP_112.4_%" +
                "BCH_BTC_0.999987_%" +
                "BCH_BTC_1.69_%" +
                "BNB(BSC)_AVAX(C-Chain)_0.539949_%" +
                "BNB(BSC)_AVAX(C-Chain)_0.54_%" +
                "BNB(BSC)_BNB(opBNB)_0.07_%" +
                "BNB(BSC)_BTC_0.088673_%" +
                "BNB(BSC)_BTC_0.0947_%" +
                "BNB(BSC)_BTC_0.158337_%" +
                "BNB(BSC)_BTC_0.1_%" +
                "BNB(BSC)_BTC_0.249589_%" +
                "BNB(BSC)_BTC_0.284119_%" +
                "BNB(BSC)_BTC_0.349552_%" +
                "BNB(BSC)_BTC_0.360393_%" +
                "BNB(BSC)_BTC_0.3_%" +
                "BNB(BSC)_BTC_0.449578_%" +
                "BNB(BSC)_BTC_0.662031_%" +
                "BNB(BSC)_BTC_0.677941_%" +
                "BNB(BSC)_BTC_0.7_%" +
                "BNB(BSC)_BTC_0.807873_%" +
                "BNB(BSC)_BTC_0.9_%" +
                "BNB(BSC)_BTC_1.024031_%" +
                "BNB(BSC)_BTC_1.04_%" +
                "BNB(BSC)_BTC_1.1534_%" +
                "BNB(BSC)_BTC_11.148465_%" +
                "BNB(BSC)_BTC_12.785281_%" +
                "BNB(BSC)_BTC_2.303994_%" +
                "BNB(BSC)_BTC_8.173143_%" +
                "BNB(BSC)_BURN(CORE)_0.12_%" +
                "BNB(BSC)_CAKE(BSC)_0.30936_%" +
                "BNB(BSC)_CORE_0.064469_%" +
                "BNB(BSC)_CORE_0.070922_%" +
                "BNB(BSC)_CORE_0.079305_%" +
                "BNB(BSC)_CORE_0.07_%" +
                "BNB(BSC)_CORE_0.08013_%" +
                "BNB(BSC)_CORE_0.086797_%" +
                "BNB(BSC)_CORE_0.124882_%" +
                "BNB(BSC)_CORE_0.125_%" +
                "BNB(BSC)_CORE_0.145_%" +
                "BNB(BSC)_CORE_0.14_%" +
                "BNB(BSC)_CORE_0.155213_%" +
                "BNB(BSC)_CORE_0.15_%" +
                "BNB(BSC)_CORE_0.16_%" +
                "BNB(BSC)_CORE_0.181394_%" +
                "BNB(BSC)_CORE_0.222834_%" +
                "BNB(BSC)_CORE_0.245279_%" +
                "BNB(BSC)_CORE_0.304091_%" +
                "BNB(BSC)_CORE_0.44_%" +
                "BNB(BSC)_CORE_0.544295_%" +
                "BNB(BSC)_CORE_0.63867_%" +
                "BNB(BSC)_CORE_0.915241_%" +
                "BNB(BSC)_CORE_0.925_%" +
                "BNB(BSC)_CORE_0.953_%" +
                "BNB(BSC)_CORE_1.136312_%" +
                "BNB(BSC)_CORE_1.168_%" +
                "BNB(BSC)_CORE_1.880326_%" +
                "BNB(BSC)_CORE_2.266_%" +
                "BNB(BSC)_DOGE_0.065504_%" +
                "BNB(BSC)_DOGE_0.103895_%" +
                "BNB(BSC)_DOGE_0.2468_%" +
                "BNB(BSC)_DOGE_0.250639_%" +
                "BNB(BSC)_DOT_0.1_%" +
                "BNB(BSC)_EOS_0.085885_%" +
                "BNB(BSC)_ETH(ARB)_0.153399_%" +
                "BNB(BSC)_ETH(ARB)_0.1_%" +
                "BNB(BSC)_ETH(ARB)_1_%" +
                "BNB(BSC)_ETH(ARB)_2.4_%" +
                "BNB(BSC)_ETH(BASE)_0.0782_%" +
                "BNB(BSC)_ETH(BASE)_0.078_%" +
                "BNB(BSC)_ETH(BASE)_0.08_%" +
                "BNB(BSC)_ETH(BASE)_0.09_%" +
                "BNB(BSC)_ETH(BASE)_0.107_%" +
                "BNB(BSC)_ETH(BASE)_0.11_%" +
                "BNB(BSC)_ETH(BASE)_0.13_%" +
                "BNB(BSC)_ETH(BASE)_0.17_%" +
                "BNB(BSC)_ETH(BASE)_0.181_%" +
                "BNB(BSC)_ETH(BASE)_0.18_%" +
                "BNB(BSC)_ETH(BASE)_0.1_%" +
                "BNB(BSC)_ETH(BASE)_0.25_%" +
                "BNB(BSC)_ETH(BASE)_0.2_%" +
                "BNB(BSC)_ETH(BASE)_0.33_%" +
                "BNB(BSC)_ETH(BASE)_0.347484_%" +
                "BNB(BSC)_ETH(BASE)_0.35_%" +
                "BNB(BSC)_ETH(BASE)_0.37_%" +
                "BNB(BSC)_ETH(BASE)_0.3_%" +
                "BNB(BSC)_ETH(BASE)_0.402854_%" +
                "BNB(BSC)_ETH(BASE)_0.407996_%" +
                "BNB(BSC)_ETH(BASE)_0.41_%" +
                "BNB(BSC)_ETH(BASE)_0.437221_%" +
                "BNB(BSC)_ETH(BASE)_0.457488_%" +
                "BNB(BSC)_ETH(BASE)_0.45_%" +
                "BNB(BSC)_ETH(BASE)_0.4744_%" +
                "BNB(BSC)_ETH(BASE)_0.494_%" +
                "BNB(BSC)_ETH(BASE)_0.4_%" +
                "BNB(BSC)_ETH(BASE)_0.52_%" +
                "BNB(BSC)_ETH(BASE)_0.534868_%" +
                "BNB(BSC)_ETH(BASE)_0.5_%" +
                "BNB(BSC)_ETH(BASE)_0.69_%" +
                "BNB(BSC)_ETH(BASE)_0.71_%" +
                "BNB(BSC)_ETH(BASE)_0.830712_%" +
                "BNB(BSC)_ETH(BASE)_0.89_%" +
                "BNB(BSC)_ETH(BASE)_0.8_%" +
                "BNB(BSC)_ETH(BASE)_0.92_%" +
                "BNB(BSC)_ETH(BASE)_1.142_%" +
                "BNB(BSC)_ETH(BASE)_1.17_%" +
                "BNB(BSC)_ETH(BASE)_1.1_%" +
                "BNB(BSC)_ETH(BASE)_1.509263_%" +
                "BNB(BSC)_ETH(BASE)_1.62_%" +
                "BNB(BSC)_ETH(BASE)_1.75_%" +
                "BNB(BSC)_ETH(BASE)_1.77_%" +
                "BNB(BSC)_ETH(BASE)_1.8_%" +
                "BNB(BSC)_ETH(BASE)_1.957_%" +
                "BNB(BSC)_ETH(BASE)_19.962701_%" +
                "BNB(BSC)_ETH(BASE)_1_%" +
                "BNB(BSC)_ETH(BASE)_2.1376_%" +
                "BNB(BSC)_ETH(BASE)_2_%" +
                "BNB(BSC)_ETH(BASE)_4.898102_%" +
                "BNB(BSC)_ETH(BASE)_5.102254_%" +
                "BNB(BSC)_ETH(BASE)_9.981271_%" +
                "BNB(BSC)_ETH_0.085654_%" +
                "BNB(BSC)_ETH_0.086_%" +
                "BNB(BSC)_ETH_0.092713_%" +
                "BNB(BSC)_ETH_0.092_%" +
                "BNB(BSC)_ETH_0.093_%" +
                "BNB(BSC)_ETH_0.098209_%" +
                "BNB(BSC)_ETH_0.098252_%" +
                "BNB(BSC)_ETH_0.09_%" +
                "BNB(BSC)_ETH_0.10081_%" +
                "BNB(BSC)_ETH_0.112_%" +
                "BNB(BSC)_ETH_0.119688_%" +
                "BNB(BSC)_ETH_0.11_%" +
                "BNB(BSC)_ETH_0.122312_%" +
                "BNB(BSC)_ETH_0.125427_%" +
                "BNB(BSC)_ETH_0.132926_%" +
                "BNB(BSC)_ETH_0.134353_%" +
                "BNB(BSC)_ETH_0.143758_%" +
                "BNB(BSC)_ETH_0.150634_%" +
                "BNB(BSC)_ETH_0.15_%" +
                "BNB(BSC)_ETH_0.163392_%" +
                "BNB(BSC)_ETH_0.16_%" +
                "BNB(BSC)_ETH_0.175_%" +
                "BNB(BSC)_ETH_0.177821_%" +
                "BNB(BSC)_ETH_0.193_%" +
                "BNB(BSC)_ETH_0.1_%" +
                "BNB(BSC)_ETH_0.21948_%" +
                "BNB(BSC)_ETH_0.22_%" +
                "BNB(BSC)_ETH_0.232392_%" +
                "BNB(BSC)_ETH_0.235_%" +
                "BNB(BSC)_ETH_0.245159_%" +
                "BNB(BSC)_ETH_0.250502_%" +
                "BNB(BSC)_ETH_0.25_%" +
                "BNB(BSC)_ETH_0.28_%" +
                "BNB(BSC)_ETH_0.2_%" +
                "BNB(BSC)_ETH_0.318423_%" +
                "BNB(BSC)_ETH_0.31_%" +
                "BNB(BSC)_ETH_0.36_%" +
                "BNB(BSC)_ETH_0.374147_%" +
                "BNB(BSC)_ETH_0.377439_%" +
                "BNB(BSC)_ETH_0.38607_%" +
                "BNB(BSC)_ETH_0.38_%" +
                "BNB(BSC)_ETH_0.391869_%" +
                "BNB(BSC)_ETH_0.407136_%" +
                "BNB(BSC)_ETH_0.423273_%" +
                "BNB(BSC)_ETH_0.44515_%" +
                "BNB(BSC)_ETH_0.46_%" +
                "BNB(BSC)_ETH_0.476175_%" +
                "BNB(BSC)_ETH_0.496_%" +
                "BNB(BSC)_ETH_0.4_%" +
                "BNB(BSC)_ETH_0.508414_%" +
                "BNB(BSC)_ETH_0.53_%" +
                "BNB(BSC)_ETH_0.55_%" +
                "BNB(BSC)_ETH_0.563_%" +
                "BNB(BSC)_ETH_0.58886_%" +
                "BNB(BSC)_ETH_0.5_%" +
                "BNB(BSC)_ETH_0.637055_%" +
                "BNB(BSC)_ETH_0.640083_%" +
                "BNB(BSC)_ETH_0.646651_%" +
                "BNB(BSC)_ETH_0.64_%" +
                "BNB(BSC)_ETH_0.65_%" +
                "BNB(BSC)_ETH_0.7192_%" +
                "BNB(BSC)_ETH_0.746536_%" +
                "BNB(BSC)_ETH_0.74_%" +
                "BNB(BSC)_ETH_0.8_%" +
                "BNB(BSC)_ETH_0.95_%" +
                "BNB(BSC)_ETH_0.967623_%" +
                "BNB(BSC)_ETH_0.999924_%" +
                "BNB(BSC)_ETH_0.99_%" +
                "BNB(BSC)_ETH_0.9_%" +
                "BNB(BSC)_ETH_1.01_%" +
                "BNB(BSC)_ETH_1.028126_%" +
                "BNB(BSC)_ETH_1.08_%" +
                "BNB(BSC)_ETH_1.18_%" +
                "BNB(BSC)_ETH_1.281119_%" +
                "BNB(BSC)_ETH_1.320501_%" +
                "BNB(BSC)_ETH_1.3_%" +
                "BNB(BSC)_ETH_1.45_%" +
                "BNB(BSC)_ETH_1.4_%" +
                "BNB(BSC)_ETH_1.560338_%" +
                "BNB(BSC)_ETH_1.564339_%" +
                "BNB(BSC)_ETH_1.573393_%" +
                "BNB(BSC)_ETH_1.67017_%" +
                "BNB(BSC)_ETH_1.7_%" +
                "BNB(BSC)_ETH_1.8_%" +
                "BNB(BSC)_ETH_1.922662_%" +
                "BNB(BSC)_ETH_19.614_%" +
                "BNB(BSC)_ETH_1_%" +
                "BNB(BSC)_ETH_2.02201_%" +
                "BNB(BSC)_ETH_2.2_%" +
                "BNB(BSC)_ETH_2.47_%" +
                "BNB(BSC)_ETH_2.5_%" +
                "BNB(BSC)_ETH_20_%" +
                "BNB(BSC)_ETH_2_%" +
                "BNB(BSC)_ETH_3.25_%" +
                "BNB(BSC)_ETH_3_%" +
                "BNB(BSC)_ETH_4.55_%" +
                "BNB(BSC)_ETH_4.85_%" +
                "BNB(BSC)_FTM_0.1_%" +
                "BNB(BSC)_FTM_0.22_%" +
                "BNB(BSC)_HT(HECO)_0.09_%" +
                "BNB(BSC)_HT(HECO)_0.4_%" +
                "BNB(BSC)_HT(HECO)_1.1_%" +
                "BNB(BSC)_HT(HECO)_1_%" +
                "BNB(BSC)_HT(HECO)_4.7_%" +
                "BNB(BSC)_HT(HECO)_5_%" +
                "BNB(BSC)_IOST_0.609587_%" +
                "BNB(BSC)_MATIC(MATIC)_0.07_%" +
                "BNB(BSC)_MATIC(MATIC)_0.1_%" +
                "BNB(BSC)_MATIC(MATIC)_0.7_%" +
                "BNB(BSC)_MATIC(MATIC)_1.9_%" +
                "BNB(BSC)_MATIC(MATIC)_17_%" +
                "BNB(BSC)_MATIC(MATIC)_2.41_%" +
                "BNB(BSC)_MATIC(MATIC)_3.909379_%" +
                "BNB(BSC)_MATIC(MATIC)_7.160554_%" +
                "BNB(BSC)_SEI_0.105904_%" +
                "BNB(BSC)_SOL_0.07_%" +
                "BNB(BSC)_SOL_0.09_%" +
                "BNB(BSC)_SOL_0.333936_%" +
                "BNB(BSC)_SOL_0.793757_%" +
                "BNB(BSC)_TRX_0.063909_%" +
                "BNB(BSC)_TRX_0.065_%" +
                "BNB(BSC)_TRX_0.072_%" +
                "BNB(BSC)_TRX_0.078811_%" +
                "BNB(BSC)_TRX_0.07_%" +
                "BNB(BSC)_TRX_0.081931_%" +
                "BNB(BSC)_TRX_0.08_%" +
                "BNB(BSC)_TRX_0.091625_%" +
                "BNB(BSC)_TRX_0.095_%" +
                "BNB(BSC)_TRX_0.09_%" +
                "BNB(BSC)_TRX_0.107442_%" +
                "BNB(BSC)_TRX_0.113191_%" +
                "BNB(BSC)_TRX_0.126984_%" +
                "BNB(BSC)_TRX_0.12_%" +
                "BNB(BSC)_TRX_0.13031_%" +
                "BNB(BSC)_TRX_0.137076_%" +
                "BNB(BSC)_TRX_0.190175_%" +
                "BNB(BSC)_TRX_0.191_%" +
                "BNB(BSC)_TRX_0.1_%" +
                "BNB(BSC)_TRX_0.21_%" +
                "BNB(BSC)_TRX_0.231_%" +
                "BNB(BSC)_TRX_0.23_%" +
                "BNB(BSC)_TRX_0.277_%" +
                "BNB(BSC)_TRX_0.2_%" +
                "BNB(BSC)_TRX_0.55_%" +
                "BNB(BSC)_TRX_0.5_%" +
                "BNB(BSC)_TRX_0.801074_%" +
                "BNB(BSC)_TRX_0.997_%" +
                "BNB(BSC)_TRX_1.48_%" +
                "BNB(BSC)_TRX_1.76_%" +
                "BNB(BSC)_TRX_1.943496_%" +
                "BNB(BSC)_TRX_19.344891_%" +
                "BNB(BSC)_TRX_1_%" +
                "BNB(BSC)_TRX_2.17_%" +
                "BNB(BSC)_USDC(ZKSYNC)_0.08_%" +
                "BNB(BSC)_USDT(ARB)_2.6_%" +
                "BNB(BSC)_USDT(ARB)_30_%" +
                "BNB(BSC)_USDT(ARB)_64.3_%" +
                "BNB(BSC)_USDT(ARB)_66_%" +
                "BNB(BSC)_USDT(BSC)_0.48_%" +
                "BNB(BSC)_USDT(ERC20)_0.18888_%" +
                "BNB(BSC)_USDT(ERC20)_0.3855_%" +
                "BNB(BSC)_USDT(ERC20)_0.398743_%" +
                "BNB(BSC)_USDT(ERC20)_0.431356_%" +
                "BNB(BSC)_USDT(ERC20)_1.7_%" +
                "BNB(BSC)_USDT(ERC20)_2.17662_%" +
                "BNB(BSC)_USDT(ERC20)_85_%" +
                "BNB(BSC)_USDT(HECO)_0.141_%" +
                "BNB(BSC)_USDT(MATIC)_0.25_%" +
                "BNB(BSC)_USDT(MATIC)_0.35_%" +
                "BNB(BSC)_USDT(MATIC)_0.5_%" +
                "BNB(BSC)_USDT(MATIC)_0.68_%" +
                "BNB(BSC)_USDT(MATIC)_1.25_%" +
                "BNB(BSC)_USDT(SOL)_0.16499_%" +
                "BNB(BSC)_USDT(SOL)_0.97_%" +
                "BNB(BSC)_USDT(SOL)_1.278_%" +
                "BNB(BSC)_USDT(TRON)_0.06338_%" +
                "BNB(BSC)_USDT(TRON)_0.064043_%" +
                "BNB(BSC)_USDT(TRON)_0.066_%" +
                "BNB(BSC)_USDT(TRON)_0.074876_%" +
                "BNB(BSC)_USDT(TRON)_0.079208_%" +
                "BNB(BSC)_USDT(TRON)_0.07_%" +
                "BNB(BSC)_USDT(TRON)_0.0819_%" +
                "BNB(BSC)_USDT(TRON)_0.082984_%" +
                "BNB(BSC)_USDT(TRON)_0.0904_%" +
                "BNB(BSC)_USDT(TRON)_0.09235_%" +
                "BNB(BSC)_USDT(TRON)_0.099845_%" +
                "BNB(BSC)_USDT(TRON)_0.105832_%" +
                "BNB(BSC)_USDT(TRON)_0.114762_%" +
                "BNB(BSC)_USDT(TRON)_0.126_%" +
                "BNB(BSC)_USDT(TRON)_0.175_%" +
                "BNB(BSC)_USDT(TRON)_0.185_%" +
                "BNB(BSC)_USDT(TRON)_0.187063_%" +
                "BNB(BSC)_USDT(TRON)_0.1_%" +
                "BNB(BSC)_USDT(TRON)_0.21_%" +
                "BNB(BSC)_USDT(TRON)_0.241158_%" +
                "BNB(BSC)_USDT(TRON)_0.295_%" +
                "BNB(BSC)_USDT(TRON)_0.484_%" +
                "BNB(BSC)_USDT(TRON)_0.65_%" +
                "BNB(BSC)_USDT(TRON)_0.761319_%" +
                "BNB(BSC)_USDT(TRON)_0.87_%" +
                "BNB(BSC)_USDT(TRON)_0.99_%" +
                "BNB(BSC)_USDT(TRON)_1.11_%" +
                "BNB(BSC)_USDT(TRON)_1.22_%" +
                "BNB(BSC)_USDT(TRON)_100_%" +
                "BNB(BSC)_USDT(TRON)_12.8_%" +
                "BNB(BSC)_USDT(TRON)_14.292051_%" +
                "BNB(BSC)_USDT(TRON)_15.718131_%" +
                "BNB(BSC)_USDT(TRON)_1_%" +
                "BNB(BSC)_USDT(TRON)_2.22_%" +
                "BNB(BSC)_USDT(TRON)_2.55_%" +
                "BNB(BSC)_USDT(TRON)_20.756486_%" +
                "BNB(BSC)_USDT(TRON)_20_%" +
                "BNB(BSC)_USDT(TRON)_29.419841_%" +
                "BNB(BSC)_USDT(TRON)_2_%" +
                "BNB(BSC)_USDT(TRON)_3.404_%" +
                "BNB(BSC)_USDT(TRON)_35.7075_%" +
                "BNB(BSC)_USDT(TRON)_4.66_%" +
                "BNB(BSC)_USDT(TRON)_49.899861_%" +
                "BNB(BSC)_USDT(TRON)_5.12_%" +
                "BNB(BSC)_USDT(TRON)_50.749873_%" +
                "BNB(BSC)_USDT(TRON)_8.6_%" +
                "BNB(BSC)_USDT(TRON)_9_%" +
                "BNB(BSC)_XDC_0.11_%" +
                "BNB(BSC)_XDC_0.14_%" +
                "BNB(BSC)_XLM_1.6_%" +
                "BNB(BSC)_XRP_0.107136_%" +
                "BNB(BSC)_XRP_0.131526_%" +
                "BNB(BSC)_XRP_0.135_%" +
                "BNB(BSC)_XRP_0.174511_%" +
                "BNB(BSC)_XRP_0.215155_%" +
                "BNB(BSC)_XRP_0.267_%" +
                "BNB(BSC)_XRP_0.336963_%" +
                "BNB(BSC)_XRP_0.450473_%" +
                "BNB(BSC)_XRP_1.211506_%" +
                "BNB(BSC)_XRP_36_%" +
                "BNB(BSC)_XRP_4.7_%" +
                "BNB(BSC)_XRP_5_%" +
                "BNB(opBNB)_AVAX(C-Chain)_0.127744_%" +
                "BNB(opBNB)_HT(HECO)_0.133898_%" +
                "BNB(opBNB)_TRX_0.136079_%" +
                "BNB(opBNB)_USDT(BSC)_0.067915_%" +
                "BNB(opBNB)_USDT(BSC)_0.125449_%" +
                "BNB(opBNB)_USDT(BSC)_0.507303_%" +
                "BNB_BNB(BSC)_0.108834_%" +
                "BNB_BNB(BSC)_0.5_%" +
                "BNB_BNB(BSC)_2.75628_%" +
                "BNB_BTC_0.59085_%" +
                "BSMV(ERC20)_USDT(BSC)_111254.86527_%" +
                "BSMV(ERC20)_USDT(BSC)_117838.971289_%" +
                "BTCB_BTC_0.000649_%" +
                "BTCB_BTC_0.000806_%" +
                "BTCB_BTC_0.004313_%" +
                "BTC_ADA_0.010643_%" +
                "BTC_ADA_0.011605_%" +
                "BTC_ADA_0.017922_%" +
                "BTC_ADA_0.030751_%" +
                "BTC_ADA_0.037204_%" +
                "BTC_ADA_0.051567_%" +
                "BTC_BCH_0.0013_%" +
                "BTC_BNB(BSC)_0.0007_%" +
                "BTC_BNB(BSC)_0.0008_%" +
                "BTC_BNB(BSC)_0.00099_%" +
                "BTC_BNB(BSC)_0.001176_%" +
                "BTC_BNB(BSC)_0.001476_%" +
                "BTC_BNB(BSC)_0.0015_%" +
                "BTC_BNB(BSC)_0.001_%" +
                "BTC_BNB(BSC)_0.002771_%" +
                "BTC_BNB(BSC)_0.0029_%" +
                "BTC_BNB(BSC)_0.003585_%" +
                "BTC_BNB(BSC)_0.003758_%" +
                "BTC_BNB(BSC)_0.006007_%" +
                "BTC_BNB(BSC)_0.006854_%" +
                "BTC_BNB(BSC)_0.0103_%" +
                "BTC_BNB(BSC)_0.017544_%" +
                "BTC_BNB(BSC)_0.01826_%" +
                "BTC_BNB(BSC)_0.03967_%" +
                "BTC_BNB(BSC)_0.05_%" +
                "BTC_BNB(BSC)_0.067767_%" +
                "BTC_BNB_0.00919_%" +
                "BTC_BNB_0.014_%" +
                "BTC_BTCB_0.028814_%" +
                "BTC_CAKE(BSC)_0.000689_%" +
                "BTC_DOGE_0.017735_%" +
                "BTC_ETH(ARB)_0.001_%" +
                "BTC_ETH(MATIC)_0.011315_%" +
                "BTC_ETH(Optimism)_0.011203_%" +
                "BTC_ETH(Optimism)_0.011218_%" +
                "BTC_ETH_0.00068_%" +
                "BTC_ETH_0.000774_%" +
                "BTC_ETH_0.0007_%" +
                "BTC_ETH_0.00095_%" +
                "BTC_ETH_0.001029_%" +
                "BTC_ETH_0.001083_%" +
                "BTC_ETH_0.001128_%" +
                "BTC_ETH_0.001159_%" +
                "BTC_ETH_0.0011_%" +
                "BTC_ETH_0.0012_%" +
                "BTC_ETH_0.0013_%" +
                "BTC_ETH_0.001505_%" +
                "BTC_ETH_0.001511_%" +
                "BTC_ETH_0.001591_%" +
                "BTC_ETH_0.001872_%" +
                "BTC_ETH_0.001876_%" +
                "BTC_ETH_0.001978_%" +
                "BTC_ETH_0.0019_%" +
                "BTC_ETH_0.001_%" +
                "BTC_ETH_0.002384_%" +
                "BTC_ETH_0.002948_%" +
                "BTC_ETH_0.0036_%" +
                "BTC_ETH_0.003933_%" +
                "BTC_ETH_0.003946_%" +
                "BTC_ETH_0.0045_%" +
                "BTC_ETH_0.004906_%" +
                "BTC_ETH_0.005625_%" +
                "BTC_ETH_0.005939_%" +
                "BTC_ETH_0.005_%" +
                "BTC_ETH_0.006944_%" +
                "BTC_ETH_0.0075_%" +
                "BTC_ETH_0.009168_%" +
                "BTC_ETH_0.01073_%" +
                "BTC_ETH_0.011452_%" +
                "BTC_ETH_0.012366_%" +
                "BTC_ETH_0.01392_%" +
                "BTC_ETH_0.013_%" +
                "BTC_ETH_0.014253_%" +
                "BTC_ETH_0.016878_%" +
                "BTC_ETH_0.023_%" +
                "BTC_ETH_0.025_%" +
                "BTC_ETH_0.028_%" +
                "BTC_ETH_0.030711_%" +
                "BTC_ETH_0.034127_%" +
                "BTC_ETH_0.034386_%" +
                "BTC_ETH_0.035436_%" +
                "BTC_ETH_0.036134_%" +
                "BTC_ETH_0.03_%" +
                "BTC_ETH_0.049961_%" +
                "BTC_ETH_0.04_%" +
                "BTC_ETH_0.05_%" +
                "BTC_ETH_0.0693_%" +
                "BTC_ETH_0.07_%" +
                "BTC_ETH_0.092_%" +
                "BTC_ETH_0.12_%" +
                "BTC_ETH_0.138121_%";


        String[] split = str.split("_%");
        List<String> list = new ArrayList<>(Arrays.asList(split));
        for (String s : list) {
            try{
                String[] split2 = s.split("_");
                JSONObject object = new JSONObject();
                object.put("depositCoinCode", split2[0]);
                object.put("receiveCoinCode", split2[1]);
                object.put("depositCoinAmt", split2[2]);
                String post = HttpUtil.post("https://www.swftc.info/api/v1/getBaseInfo", JSON.toJSONString(object));
                JSONObject object1 = JSONObject.parseObject(post);
                JSONObject data = object1.getJSONObject("data");
                // 生产汇率
                String instantRate = data.getString("instantRate");
                RateConverter rateConverter = new RateConverter(split2[0], split2[1], split2[2], "swft");
                String rate = rateConverter.calculateCoinToCoinRate();
                JSONObject depth = JSON.parseObject(rate).getJSONObject("depth");
                // 本地汇率
                String ra = depth.getJSONArray("3").getString(1);
                log.error("存入币种 {}, 目标币种{}, 生产汇率{}, 本地汇率{}, 存入数量{}", split2[0], split2[1], instantRate, ra, split2[2]);
                File writeName = new File("V:\\data.txt");
                FileOutputStream fos = new FileOutputStream(writeName,true);
                OutputStreamWriter osw = new OutputStreamWriter(fos);
                BufferedWriter bw = new BufferedWriter(osw);
                bw.write("存入币种: " + split2[0] + ",目标币种: " + split2[1] + ",生产汇率: " + instantRate + ",本地汇率: " + ra + ",存入数量: " + split2[2]);
                bw.newLine();
                bw.flush();
                bw.close();
                osw.close();
                fos.close();
                Thread.sleep(2000);
            }catch (Exception e){
                continue;
            }
        }
    }
}
