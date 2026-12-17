package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Slf4j
public class ExchangeUtils {

    /**
     * 币种转换
     */
    public static String transferCoinCode(String coinCode) {
        if(ObjectUtil.isEmpty(coinCode)){
            return null;
        }
        String result = coinCode;

        String coinSting =  DataUtils.getConfig(Constants.COINCODE_ANALYSIS);
        JSONObject coinsJson = JSONObject.parseObject(coinSting);
        String transferCode = coinsJson.getString(coinCode);
        if (!StringUtils.isEmpty(transferCode)){
            result = transferCode;
            return  result;
        }

        if (coinCode.contains("(HECO)")) {
            result = coinCode.replaceAll("\\(HECO\\)", "");
        } else if (coinCode.contains("(BSC)")) {
            result = coinCode.replaceAll("\\(BSC\\)", "");
        }else if (coinCode.contains("(PEGO)")) {
            result = coinCode.replaceAll("\\(PEGO\\)", "");
        }else if (coinCode.contains("(DRC20)")) {
            result = coinCode.replaceAll("\\(DRC20\\)", "");
        } else if (coinCode.contains("(OKExChain)")) {
            result = coinCode.replaceAll("\\(OKExChain\\)", "");
        } else if (coinCode.contains("(POL)")) {
            result = coinCode.replaceAll("\\(POL\\)", "");
        } else if (coinCode.contains("(SOL)")) {
            result = coinCode.replaceAll("\\(SOL\\)", "");
        } else if (coinCode.contains("(MTR)")) {
            result = coinCode.replaceAll("\\(MTR\\)", "");
        } else if (coinCode.contains("(FSC)")) {
            result = coinCode.replaceAll("\\(FSC\\)", "");
        } else if (coinCode.contains("(C-Chain)")) {
            result = coinCode.replaceAll("\\(C-Chain\\)", "\\(C-CHAIN\\)");
        }
//        switch (coinCode) {
//            case Constants.COIN_CODE_BCH:
//                result = "BCC";
//                break;
//            case Constants.COIN_CODE_CK_USD:
//                result = "CKUSD";
//                break;
//            //            case "BCC":
//            //                result = "BCCCLASS";
//            //                break;
//            case "MIOTA":
//                result = "IOTA";
//                break;
//            case "GooCoin":
//                result = "GOOC";
//                break;
//            case "GooChain":
//                result = "GOOCL";
//                break;
//            case "KSS(ERC20)":
//                result = "KSSE";
//                break;
//            case "KSS(WAVES)":
//                result = "KSSW";
//                break;
//            case "PI(ERC20)":
//                result = "PI";
//                break;
//            case "ODEM":
//                result = "ODE";
//                break;
//            case "VOLLAR":
//                result = "VDS";
//                break;
//            case "SAI":
//                result = "DAI";
//                break;
//            case "USDT(OMNI)":
//            case "USDT(ERC20)":
//            case "USDT(TRON)":
//            case "USDT(EOS)":
//            case "USDT(ERC)":
//            case "USDT(BSC)":
//            case "USDT(MATIC)":
//            case "USDT(CRONOS)":
//            case "USDT(C-Chain)":
//            case "USDT(CUBE)":
//            case "USDT(DRC20)":
//            case "USDT(Optimism)":
//            case "USDT(ETHF)":
//            case "USDT(XTZ)":
//            case "USDT(FRZ)":
//            case "USDT(ARB)":
//            case "USDT(BITXOR)":
//                result = "USDT";
//                break;
//            case "USDC(TRON)":
//            case "USDC(CRONOS)":
//            case "USDC(C-Chain)":
//            case "USDC(CUBE)":
//            case "USDC(Optimism)":
//            case "USDC(RON)":
//            case "USDC(XLM)":
//            case "USDC(ALGO)":
//            case "USDC(ARB)":
//            case "USDC(ZKSYNC)":
//            case "USDC.E(ARB)":
//                result = "USDC";
//                break;
//            case "BUSD(TRON)":
//            case "BUSD(Optimism)":
//            case "BUSD(C-Chain)":
//                result = "BUSD";
//                break;
//            case "IZI(ETC)":
//                result = "IZI";
//                break;
//            case "EOS(EVM)":
//                result = "EOS";
//                break;
//            case "JYD(DC)":
//                result = "JYD";
//                break;
//            case "TRX(BSC)":
//                result = "TRX";
//                break;
//            case "WIN(TRON)":
//                result = "WIN";
//                break;
//            case "USDD(TRON)":
//                result = "USDD";
//                break;
//            case "SWFTC(ETHF)":
//                result = "SWFTC";
//                break;
//            case "HBTC":
//            case "BBTC":
//            case "BTCB":
//            case "HBTC(HECO)":
//            case "BTC(HECO)":
//            case "BTC(MATIC)":
//                result = "BTC";
//                break;
//            case "WBCD":
//                result = "BCD";
//                break;
//            case "ARB(ARB)":
//                result = "ARB";
//                break;
//            case "DX(BSC)":
//            case "VCC(BSC)":
//            case "PRIMO(BSC)":
//            case "RACA(BSC)":
//            case "DATE(SOL)":
//            case "SRX(XDC)":
//            case "PLI(XDC)":
//            case "ECOIN(XDC)":
//            case "GRLC(BSC)":
//            case "GBEX(XDC)":
//            case "USDG(XDC)":
//            case "EURG(XDC)":
//            case "ELV(ERC20)":
//            case "PLZ(BSC)":
//            case "CUBY(BSC)":
//            case "PLZ(TRON)":
//            case "GMX(BSC)":
//            case "WBTC(ERC20)":
//            case "FREN(BSC)":
//                result = coinCode;
//                break;
//            case "CFX(CFX)":
//                result = "CFX";
//                break;
//            case "DF(Optimism)":
//                result = "DF";
//                break;
//            case "DBC(ERC20)":
//                result = "DBC";
//                break;
//            case "DRAC(ERC20)":
//                result = "DRAC";
//                break;
//            case "DBC(BSC)":
//                result = "DBC(BSC)";
//                break;
//            case "TUSD(TRON)":
//                result = "TUSD";
//                break;
//            case "XSP(XDC)":
//                result = "XSP";
//                break;
//            case "PG(PEGO)":
//                result = "PG";
//                break;
//            case "DYP(C-Chain)":
//                result = "DYP";
//                break;
//            case "PRNT(XDC)":
//                result = "PRNT";
//                break;
//            case "FRZSSCOIN(BSC)":
//                result = "FRZSS";
//                break;
//            case "GMX(ARB)":
//            case "GMX(C-Chain)":
//                result = "GMX";
//                break;
//            case "NKN(ERC20)":
//                result = "NKN";
//                break;
//            case "IQ(EOS)":
//                result = "IQ";
//                break;
//            case "BTT(BTTC)":
//                result = "BTT";
//                break;
//            case "ETH(MATIC)":
//            case "ETH(ARB)":
//            case "WETH":
//            case "WETH(MATIC)":
//            case "ETH(Optimism)":
//            case "ETH(ZKSYNC)":
//            case "ETH(BASE)":
//            case "ETH(LINEA)":
//                result = "ETH";
//                break;
//            case "NVT(NERVE)":
//            case "NVT(NULS)":
//                result = "NVT";
//                break;
//            case "WLD(ERC20)":
//            case "WLD(Optimism)":
//                result = "WLD";
//                break;
//            case "MATIC(ERC20)":
//                result = "MATIC";
//                break;
//            case "WBNB(BSC)":
//                result = "BNB";
//                break;
//            case "BABYOKX(OKExChain)":
//                result = "BABYOKX(OKEXCHAIN)";
//                break;
//            case "DOT(OKExChain)":
//                result = "DOT(OKEXCHAIN)";
//                break;
//            case "KCS(KCC)":
//                result = "KCS";
//                break;
//            case "BRISE(BRISE)":
//                result = "BRISE";
//                break;
//            case "FIL(FVM)":
//                result = "FIL";
//                break;
//            case "PENDLE(ARB)":
//                result = "PENDLE";
//                break;
//            case "CRU(ERC20)":
//                result = "CRU";
//                break;
//            case "WONT":
//                result = "ONT";
//                break;
//            case "WONG":
//                result = "ONG";
//                break;
//            case "GZX":
//                result = "GZXXRPL";
//                break;
//            case "AVAX(C-Chain)":
//            case "QI(C-Chain)":
//            case "JOE(C-Chain)":
//                result = coinCode.replaceAll("\\(C-Chain\\)", "");
//                break;
//            default:
//                if (coinCode.contains("(HECO)")) {
//                    result = coinCode.replaceAll("\\(HECO\\)", "");
//                } else if (coinCode.contains("(BSC)")) {
//                    result = coinCode.replaceAll("\\(BSC\\)", "");
//                }else if (coinCode.contains("(DRC20)")) {
//                        result = coinCode.replaceAll("\\(DRC20\\)", "");
//                } else if (coinCode.contains("(OKExChain)")) {
//                    result = coinCode.replaceAll("\\(OKExChain\\)", "");
//                } else if (coinCode.contains("(MATIC)")) {
//                    result = coinCode.replaceAll("\\(MATIC\\)", "");
//                } else if (coinCode.contains("(SOL)")) {
//                    result = coinCode.replaceAll("\\(SOL\\)", "");
//                } else if (coinCode.contains("(MTR)")) {
//                    result = coinCode.replaceAll("\\(MTR\\)", "");
//                } else if (coinCode.contains("(FSC)")) {
//                    result = coinCode.replaceAll("\\(FSC\\)", "");
//                } else if (coinCode.contains("(C-Chain)")) {
//                    result = coinCode.replaceAll("\\(C-Chain\\)", "\\(C-CHAIN\\)");
//                }
//                break;
//        }
//        switch (result) {
//            case "USDC":
//                result = "BUSD";
//                break;
//            case "USDP":
//                result = "BUSD";
//                break;
//        }
        return result;
    }


    /**
     * 获取币种的存币状态
     */
    public static boolean getDepositState(String platformExName, String coinCode) {
        String method = "ExchangeDomainService.getDepositDrawState";
        String cacheTime = DataUtils.getConfig(Constants.EX_CHARGE_WITHDRAW_CACHE_TIME);
        String depositFlagInRedis =
                ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.EX_ALLOW_RECHARGE+coinCode);
        if (!StringUtils.isEmpty(depositFlagInRedis) && Constants.FLAG_Y.equals(depositFlagInRedis)){
            return true;
        }else {
            String url = getExchangeRandomUrl(ServiceUtilMS.getManagerUtils().getSwapApplicationUtils().getExchangeDepositDrawStateUrl());
            String key = ServiceUtilMS.getManagerUtils().getSwapApplicationUtils().getExchangeBalanceKey();
            boolean flag = false;
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("exchange", platformExName);
            jsonObj.put("currency", coinCode.toLowerCase());
            jsonObj.put("key", key);
            String reqParam = JSON.toJSONString(jsonObj);
            log.info(method + " url:{}, reqParam:{}", url, reqParam);
            String result = HttpUtil.post(url, reqParam);
            if (!StringUtils.isEmpty(result)) {
                log.info(method + " url:{}, result:{}", url, result.replaceAll(" ", ""));
                JSONObject resultObj = JSON.parseObject(result);
                if ("true".equals(resultObj.getString("result"))) {
                    JSONObject dataObject = resultObj.getJSONObject("data");
                    String depoCode = coinCode.toLowerCase();
                    String depositEnable = dataObject.getJSONObject(depoCode).getString("depositEnable");
                    if ("true".equals(depositEnable)) {
                        flag = true;
                        ServiceUtilMS.getManagerUtils().getRedisUtil().set(Constants.EX_ALLOW_RECHARGE+coinCode ,
                                Constants.FLAG_Y,Long.valueOf(cacheTime));
                    }
                }
            }
            return flag;
        }

    }

    /**
     * 获取同种币
     * @return
     */
    public static List<String> getExSameCoin(String coinCode) {
        List<String> coinList = new ArrayList<String>();
        String depoTransCode = transferCoinCode(coinCode);
        String configCode = Constants.EX_SAME_COIN_ + depoTransCode;
        String configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (StringUtils.isEmpty(configVal)) {
            return coinList;
        }
        coinList = new ArrayList<String>(Arrays.asList(configVal.split(",")));
        return coinList;
    }


    public static boolean isSameCoin(String depositCode, String receiveCode) {
        return getExSameCoin(depositCode).contains(receiveCode);
    }


    /**
     * 校验币种是否都开启了充提
     * @param platformExName
     * @param coinCodes
     * @return
     * @throws IOException
     */
    public static boolean getDepositDrawState(String platformExName, String coinCodes) throws IOException {
        String method = "ExchangeDomainService.getDepositDrawState";
        String[] codeArr = coinCodes.toLowerCase().split(",");
        String depoCode = codeArr[0];
        String receCode = codeArr[1];
        String cacheTime = DataUtils.getConfig(Constants.EX_CHARGE_WITHDRAW_CACHE_TIME);
        String depositFlagInRedis =
                ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.EX_ALLOW_RECHARGE+depoCode.toUpperCase());
        String drawFlagInRedis =
                ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.EX_ALLOW_WITHDRAW+receCode.toUpperCase());
        if (!StringUtils.isEmpty(drawFlagInRedis) && !StringUtils.isEmpty(drawFlagInRedis) && Constants.FLAG_Y.equals(drawFlagInRedis)&& Constants.FLAG_Y.equals(depositFlagInRedis)){
            return true;
        }else {
            String url = getExchangeRandomUrl(ServiceUtilMS.getManagerUtils().getSwapApplicationUtils().getExchangeDepositDrawStateUrl());
            String key = ServiceUtilMS.getManagerUtils().getSwapApplicationUtils().getExchangeBalanceKey();
            boolean flag = false;
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("exchange", platformExName);
            jsonObj.put("currency", coinCodes.toLowerCase());
            jsonObj.put("key", key);
            String reqParam = JSON.toJSONString(jsonObj);
            log.info(method + " url:{}, reqParam:{}", url, reqParam);
            String result = HttpUtil.post(url, reqParam);
            if (!StringUtils.isEmpty(result)) {
                log.info(method + " url:{}, result:{}", url, result.replaceAll(" ", ""));
                JSONObject resultObj = JSON.parseObject(result);
                if ("true".equals(resultObj.getString("result"))) {
                    JSONObject dataObject = resultObj.getJSONObject("data");

                    String depositEnable = dataObject.getJSONObject(depoCode).getString("depositEnable");
                    String withdrawEnable = dataObject.getJSONObject(receCode).getString("withdrawEnable");
                    if ("true".equals(depositEnable) && "true".equals(withdrawEnable)) {
                        flag = true;
                        ServiceUtilMS.getManagerUtils().getRedisUtil().set(Constants.EX_ALLOW_RECHARGE+depoCode.toUpperCase() ,
                                Constants.FLAG_Y,Long.valueOf(cacheTime));
                        ServiceUtilMS.getManagerUtils().getRedisUtil().set(Constants.EX_ALLOW_WITHDRAW+receCode.toUpperCase() ,
                                Constants.FLAG_Y,Long.valueOf(cacheTime));
                    }
                }
            }
            return flag;
        }

    }



    public static String getExchangeRandomUrl(String url) {

        List<String> urlList = new ArrayList<>();
        urlList.add(ServiceUtilMS.getManagerUtils().getSwapApplicationUtils().getExchangeHost() + url);
        urlList.add(ServiceUtilMS.getManagerUtils().getSwapApplicationUtils().getExchangeHost2() + url);

        int index = new Random().nextInt(urlList.size());
        return urlList.get(index);
    }
}
