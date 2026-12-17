package com.swftcoin.swap.infrastructure.utils;

import com.google.common.collect.Maps;
import com.swftcoin.infrastructure.blockchain.model.TokenContractModel;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import lombok.Data;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Data
public class CoinListUtils {

//    private static List<String> allCodesList = null;
//    private static List<String> openCodesList = null;
//    private static List<String> transferCodes = null;
//    private static List<String> chargeCodes = null;
//    private static List<String> withdrawCodes = null;
//    private static List<String> erc20TokenList = null;
//    private static List<String> bsc20tokenList = null;
//    private static List<String> heco20tokenList = null;
//    private static List<String> revertCodesList = null;

    // 公共方法
    private static List<String> loadCodesCache(String redisKey, String field) {
        List<String> codesCache = new ArrayList<String>();
        String coinCodes = ServiceUtilMS.getManagerUtils().getRedisUtil().hget(redisKey, field);
        if (!StringUtils.isEmpty(coinCodes)) {
            codesCache = new ArrayList<String>(Arrays.asList(coinCodes.split(",")));
        }
        return codesCache;
    }


    public static List<String> getAlgoSeriesCode() {

        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getAlgoSeriesCode();
    }

//    public static void flushCoin() {
//        allCodesList = null;
//        openCodesList = null;
//        transferCodes = null;
//        chargeCodes = null;
//        withdrawCodes = null;
//        erc20TokenList = null;
//        bsc20tokenList = null;
//        heco20tokenList = null;
//        revertCodesList = null;
//    }

    /**
     * 获取已上线币种列表
     * 
     * @return
     */
    public static List<String> getAllCodesList() {
//        if (allCodesList == null || allCodesList.size() == 0) {
//            allCodesList = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALL_CODE);
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALL_CODE);
    }

    /**
     * 获取目前系统开放的币种
     * 
     * @return
     */
    public static List<String> getOnlineCodesList() {
//        if (openCodesList == null || openCodesList.size() == 0) {
//            openCodesList = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ONLINE_CODE);
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ONLINE_CODE);
    }

    /**
     * 获取内部转账开放的币列表
     * 
     * @return
     */
    public static List<String> getTransferCodes() {
//        if (transferCodes == null || transferCodes.size() == 0) {
//            transferCodes = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALLOW_TRANSFER);
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALLOW_TRANSFER);
    }

    /**
     * 获取开放充币的币列表
     * 
     * @return
     */
    public static List<String> getChargeCodes() {
//        if (chargeCodes == null || chargeCodes.size() == 0) {
//            chargeCodes = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALLOW_CHARGE);
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALLOW_CHARGE);
    }

    /**
     * 获取开放提币的币列表
     * 
     * @return
     */
    public static List<String> getWithdrawCodes() {
//        if (withdrawCodes == null || withdrawCodes.size() == 0) {
//            withdrawCodes = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALLOW_WITHDRAW);
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.ALLOW_WITHDRAW);
    }

    /**
     * 获取已上线erc20的币列表
     * 
     * @return
     */
    public static List<String> getErc20TokenList() {
//        if (erc20TokenList == null || erc20TokenList.size() == 0) {
//            erc20TokenList = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETH");
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETH");
    }

    /**
     * 获取已上线bsc的币列表
     * 
     * @return
     */
    public static List<String> getBsc20tokenList() {
//        if (bsc20tokenList == null || bsc20tokenList.size() == 0) {
//            bsc20tokenList = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BSC");
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BSC");
    }

    public static List<String> getHeco20tokenList() {
//        if (heco20tokenList == null || heco20tokenList.size() == 0) {
//            heco20tokenList = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "HECO");
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "HECO");
    }

    public static List<String> getPolygon20TokenList() {
      return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "POLYGON");
    }
    public static List<String> getOkt20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "OKExChain");
    }
    public static List<String> getArb20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ARB");
    }
    public static List<String> getFtm20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "FTM");
    }
    public static List<String> getNuls20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "NULS");
    }
    public static List<String> getSol20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "SOL");
    }
    public static List<String> getBxr20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BITXOR");
    }
    public static List<String> getXtz20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "XTZ");
    }
    public static List<String> getAlgo20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ALGO");
    }

    public static List<String> getTt20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "TT");
    }
    public static List<String> getAvaxCChain20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "AVAXC");
    }
    public static List<String> getXdc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "XDC");
    }
    public static List<String> getXrp20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "XRP");
    }
    public static List<String> getKlay20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "KLAY");
    }
    public static List<String> getTrx20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "TRX");
    }
    public static List<String> getOrc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ORC");
    }
    public static List<String> getSgb20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "SGB");
    }
    public static List<String> getHrc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Harmony");
    }
    public static List<String> getHpb20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "HPB");
    }
    public static List<String> getAme20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "AME");
    }
    public static List<String> getCro20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "CRONOS");
    }
    public static List<String> getEch20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ECH");
    }
    public static List<String> getCube20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "CUBE");
    }
    public static List<String> getGnosis20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "GNOSIS");
    }
    public static List<String> getBrise20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BRISE");
    }
    public static List<String> getKcc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "KCC");
    }
    public static List<String> getEtf20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETF");
    }
    public static List<String> getEthw20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETHW");
    }
    public static List<String> getEtc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETC");
    }
    public static List<String> getEthf20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETHF");
    }
    public static List<String> getOptimism20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Optimism");
    }
    public static List<String> getDrac20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "DRAC");
    }
    public static List<String> getDc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "DC");
    }
    public static List<String> getMtr20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "MTR");
    }
    public static List<String> getFsc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "FSC");
    }
    public static List<String> getFrz20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "FRZ");
    }
    public static List<String> getGrc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "GRC30");
    }
    public static List<String> getCore20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "CORE");
    }
    public static List<String> getBttc20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BTTC");
    }
    public static List<String> getZkSync20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ZKSYNC");
    }
    public static List<String> getMANTA20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Manta");
    }
    public static List<String> getBLAST20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Blast");
    }
    public static List<String> getAREA20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "AREA");
    }
    public static List<String> getXLAYER20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "XLayer");
    }
    public static List<String> getVANA20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "VANA");
    }
    public static List<String> getSONIC20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Sonic");
    }
    public static List<String> getHASHKEY20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "HashKey");
    }
    public static List<String> getWORLDCHAIN20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "WorldChain");
    }
    public static List<String> getHYPEREVM20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "HyperEVM");
    }
    public static List<String> getQUBETICS20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Qubetics");
    }
    public static List<String> getBERA20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BERA");
    }
    public static List<String> getUNICHAIN20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Unichain");
    }
    public static List<String> getAPE20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "APE");
    }
    public static List<String> getLAIKA20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "LAIKA");
    }
    public static List<String> getONCHAIN20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Onchain");
    }
    public static List<String> getCELO20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "CELO");
    }
    public static List<String> getTON20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "TON");
    }
    public static List<String> getKASPA20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "KASPA");
    }
    public static List<String> getApt20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "APT");
    }
    public static List<String> getMerlin20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Merlin");
    }
    public static List<String> getFraxtal20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Fraxtal");
    }
    public static List<String> getPLS20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "PLS");
    }
    public static List<String> getCMEMO20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "CMEMO");
    }
    public static List<String> getFvm20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "FVM");
    }
    public static List<String> getCfx20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "CFX");
    }
    public static List<String> getAurora20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "AURORA");
    }
    public static List<String> getEos20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "EVM");
    }
    public static List<String> getSui20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "SUI");
    }
    public static List<String> getBase20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "BASE");
    }
    public static List<String> getLinea20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "LINEA");
    }
    public static List<String> getPego20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "PEGO");
    }
    public static List<String> getOpbnb20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "opBNB");
    }
    public static List<String> getMantle20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "MNT");
    }
    public static List<String> getOzone20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "OZO");
    }
    public static List<String> getEte20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "ETRC20");
    }
    public static List<String> getQitmeer20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "QITMEER");
    }
    public static List<String> getPatex20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "PATEX");
    }
    public static List<String> getZKEVM20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "zkEVM");
    }
    public static List<String> getSCROLL20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "SCROLL");
    }
    public static List<String> getDis20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "DIS");
    }
    public static List<String> getMetis20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Metis");
    }
    public static List<String> getMoonbeam20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Moonbeam");
    }
    public static List<String> getMoonriver20TokenList() {
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ + "Moonriver");
    }
    /**
     * 获取系统复用的币列表
     * 
     * @return
     */
    public static List<String> getRevertCodesList() {
//        if (revertCodesList == null || revertCodesList.size() == 0) {
//            revertCodesList = loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.COIN_REVERT);
//        }
        return loadCodesCache(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.COIN_REVERT);
    }

    /**
     * 根据币种获取合约信息
     * 
     * @param coinCode
     * @return
     */
    public static TokenContractModel getTokenContract(String coinCode) {
        RedisUtil redis = ServiceUtilMS.getManagerUtils().getRedisUtil();
        String redisVal = redis.hget(RedisKeyContants.COIN_TOKEN_CONTRACT_LIST, coinCode);
        if (StringUtils.isEmpty(redisVal)) {
            return new TokenContractModel();
        }
        TokenContractModel contractModel;
        String[] contractArr = redisVal.split(",");
        if (contractArr.length <= 2){
            contractModel = new TokenContractModel(coinCode, contractArr[0], contractArr[1]);
        }else {
            contractModel = new TokenContractModel(coinCode, contractArr[0], contractArr[1],contractArr[2]);
        }
        return contractModel;
    }

    public static  List<String> getEvmTokenList(){
        RedisUtil redis = ServiceUtilMS.getManagerUtils().getRedisUtil();
        String evmCoinList = redis.hget(RedisKeyContants.COIN_CODES_LIST, RedisKeyContants.TOKEN_ALL_EVM);
        if (StringUtils.hasText(evmCoinList)){
            return new ArrayList<>(Arrays.asList(evmCoinList.split(",")));
        }
        List<String> evmTokenList = new ArrayList<>();
        //所有EVM类型的币种
        List<String> erc20TokenList = CoinListUtils.getErc20TokenList();
        List<String> bsc20TokenList = CoinListUtils.getBsc20tokenList();
        List<String> heco20TokenList = CoinListUtils.getHeco20tokenList();
        List<String> polygon20TokenList = CoinListUtils.getPolygon20TokenList();
        List<String> okt20TokenList = CoinListUtils.getOkt20TokenList();
        List<String> arb20TokenList = CoinListUtils.getArb20TokenList();
        List<String> ftm20TokenList = CoinListUtils.getFtm20TokenList();
        List<String> tt20TokenList = CoinListUtils.getTt20TokenList();
        List<String> avaxCChain20TokenList = CoinListUtils.getAvaxCChain20TokenList();
        List<String> klay20TokenList = CoinListUtils.getKlay20TokenList();
        List<String> orc20TokenList = CoinListUtils.getOrc20TokenList();
        List<String> sgb20TokenList = CoinListUtils.getSgb20TokenList();
        List<String> hrc20TokenList = CoinListUtils.getHrc20TokenList();
        List<String> hpb20TokenList = CoinListUtils.getHpb20TokenList();
        List<String> ame20TokenList = CoinListUtils.getAme20TokenList();
        List<String> cro20TokenList = CoinListUtils.getCro20TokenList();
        List<String> ech20TokenList = CoinListUtils.getEch20TokenList();
        List<String> cube20TokenList = CoinListUtils.getCube20TokenList();
        List<String> gnosis20TokenList = CoinListUtils.getGnosis20TokenList();
        List<String> brise20TokenList = CoinListUtils.getBrise20TokenList();
        List<String> kcc20TokenList = CoinListUtils.getKcc20TokenList();
        List<String> etf20TokenList = CoinListUtils.getEtf20TokenList();
        List<String> ethw20TokenList = CoinListUtils.getEthw20TokenList();
        List<String> ethf20TokenList = CoinListUtils.getEthf20TokenList();
        List<String> etc20TokenList = CoinListUtils.getEtc20TokenList();
        List<String> optimism20TokenList = CoinListUtils.getOptimism20TokenList();
        List<String> drac20TokenList = CoinListUtils.getDrac20TokenList();
        List<String> dc20TokenList = CoinListUtils.getDc20TokenList();
        List<String> mtr20TokenList = CoinListUtils.getMtr20TokenList();
        List<String> fsc20TokenList = CoinListUtils.getFsc20TokenList();
        List<String> frz20TokenList = CoinListUtils.getFrz20TokenList();
        List<String> grc20TokenList = CoinListUtils.getGrc20TokenList();
        List<String> core20TokenList = CoinListUtils.getCore20TokenList();
        List<String> bttc20TokenList = CoinListUtils.getBttc20TokenList();
        List<String> zkSync20TokenList = CoinListUtils.getZkSync20TokenList();
        List<String> fvm20TokenList = CoinListUtils.getFvm20TokenList();
        List<String> cfx20TokenList = CoinListUtils.getCfx20TokenList();
        List<String> aurora20TokenList = CoinListUtils.getAurora20TokenList();
        List<String> eos20TokenList = CoinListUtils.getEos20TokenList();
        List<String> base20TokenList = CoinListUtils.getBase20TokenList();
        List<String> linea20TokenList = CoinListUtils.getLinea20TokenList();
        List<String> pego20TokenList = CoinListUtils.getPego20TokenList();
        List<String> mantle20TokenList = CoinListUtils.getMantle20TokenList();
        List<String> opbnb20TokenList = CoinListUtils.getOpbnb20TokenList();
        List<String> ozone20TokenList = CoinListUtils.getOzone20TokenList();
        List<String> ete20TokenList = CoinListUtils.getEte20TokenList();
        List<String> qitmeer20TokenList = CoinListUtils.getQitmeer20TokenList();
        List<String> patex20TokenList = CoinListUtils.getPatex20TokenList();
        List<String> zkEVM20TokenList = CoinListUtils.getZKEVM20TokenList();
        List<String> SCROLL20TokenList = CoinListUtils.getSCROLL20TokenList();
        List<String> dis20TokenList = CoinListUtils.getDis20TokenList();

        //全都加入到evmTokenList中
        evmTokenList.addAll(erc20TokenList);
        evmTokenList.addAll(bsc20TokenList);
        evmTokenList.addAll(heco20TokenList);
        evmTokenList.addAll(polygon20TokenList);
        evmTokenList.addAll(okt20TokenList);
        evmTokenList.addAll(arb20TokenList);
        evmTokenList.addAll(ftm20TokenList);
        evmTokenList.addAll(tt20TokenList);
        evmTokenList.addAll(avaxCChain20TokenList);
        evmTokenList.addAll(klay20TokenList);
        evmTokenList.addAll(orc20TokenList);
        evmTokenList.addAll(sgb20TokenList);
        evmTokenList.addAll(hrc20TokenList);
        evmTokenList.addAll(hpb20TokenList);
        evmTokenList.addAll(ame20TokenList);
        evmTokenList.addAll(cro20TokenList);
        evmTokenList.addAll(ech20TokenList);
        evmTokenList.addAll(cube20TokenList);
        evmTokenList.addAll(gnosis20TokenList);
        evmTokenList.addAll(brise20TokenList);
        evmTokenList.addAll(etf20TokenList);
        evmTokenList.addAll(ethw20TokenList);
        evmTokenList.addAll(ethf20TokenList);
        evmTokenList.addAll(kcc20TokenList);
        evmTokenList.addAll(etc20TokenList);
        evmTokenList.addAll(optimism20TokenList);
        evmTokenList.addAll(drac20TokenList);
        evmTokenList.addAll(dc20TokenList);
        evmTokenList.addAll(mtr20TokenList);
        evmTokenList.addAll(fsc20TokenList);
        evmTokenList.addAll(frz20TokenList);
        evmTokenList.addAll(grc20TokenList);
        evmTokenList.addAll(core20TokenList);
        evmTokenList.addAll(bttc20TokenList);
        evmTokenList.addAll(zkSync20TokenList);
        evmTokenList.addAll(fvm20TokenList);
        evmTokenList.addAll(cfx20TokenList);
        evmTokenList.addAll(aurora20TokenList);
        evmTokenList.addAll(eos20TokenList);
        evmTokenList.addAll(base20TokenList);
        evmTokenList.addAll(linea20TokenList);
        evmTokenList.addAll(pego20TokenList);
        evmTokenList.addAll(opbnb20TokenList);
        evmTokenList.addAll(mantle20TokenList);
        evmTokenList.addAll(ozone20TokenList);
        evmTokenList.addAll(ete20TokenList);
        evmTokenList.addAll(qitmeer20TokenList);
        evmTokenList.addAll(patex20TokenList);
        evmTokenList.addAll(zkEVM20TokenList);
        evmTokenList.addAll(SCROLL20TokenList);
        evmTokenList.addAll(dis20TokenList);
        return evmTokenList;
    }

    public static List<String> getNdauSeriesCode() {
        return new ArrayList<>(Arrays.asList(ServiceUtilMS.getManagerUtils().getApplicationUtils().getNdauSeriesCodes().split(",")));
    }


    public static List<String> getEosSeriesCode() {
        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getEosSeriesCode();
    }
    public static List<String> getVaultaSeriesCode() {
        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getVaultaSeriesCode();
    }

    public static List<String> getBtoSeriesCode() {
        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getBtoSeriesCode();

    }
    public static List<String> getXmrSeriesCode() {
        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getXmrSeriesCode();
    }

    public static Map<String, String> getChangenowCoins() {
        Map<String, String> coinMap = Maps.newHashMap();
        String coinsVal = DataUtils.getConfig(Constants.CHANGENOW_COINS);
        if (StringUtils.isEmpty(coinsVal)) {
            return coinMap;
        }
        List<String> coinList = new ArrayList<>(Arrays.asList(coinsVal.split(",")));
        for (String coin : coinList) {
            String[] coinArr = coin.split(":");
            if (coinArr.length== 2){
                coinMap.put(coinArr[0], coinArr[1]);
            }
        }
        return coinMap;
    }
}
