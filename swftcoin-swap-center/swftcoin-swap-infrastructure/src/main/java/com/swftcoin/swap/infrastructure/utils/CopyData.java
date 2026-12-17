package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;

public class CopyData {

    public static String getExplore(String coinCode) {
        if(ObjectUtil.isEmpty(coinCode)){
            return null;
        }
        ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();

        String redisKey = Constants.BLOCK_EXPLORER;
        String exploreStr = managerUtils.getRedisUtil().hget(redisKey, coinCode);


        if(ObjectUtil.isEmpty(exploreStr)){
            CoinListPO coinListPO = managerUtils.getCoinListMapper().selectByCoinCode(coinCode);
            if(!ObjectUtil.isEmpty(coinListPO)){
                if (CoinListUtils.getSui20TokenList().contains(coinCode)){
                    exploreStr = managerUtils.getRedisUtil().hget(redisKey, "SUI");
                }else {
                    CoinListPO mainCode = managerUtils.getCoinListMapper().selectMainCode(coinListPO.getMainNetwork());
                    if (!ObjectUtil.isEmpty(mainCode)) {
                        exploreStr = managerUtils.getRedisUtil().hget(redisKey, mainCode.getCoinCode());
                    } else {
                        exploreStr = managerUtils.getRedisUtil().hget(redisKey, coinListPO.getMainNetwork());
                    }
                }
            }
        }


//        List<String> ercTokenList = CoinListUtils.getErc20TokenList();
//        List<String> bscTokenList = CoinListUtils.getBsc20tokenList();
//        List<String> hecoTokenList = CoinListUtils.getHeco20tokenList();
//        List<String> polygonTokenList = CoinListUtils.getPolygon20TokenList();
//        List<String> ttTokenList = CoinListUtils.getTt20TokenList();
//        List<String> oktList = CoinListUtils.getOkt20TokenList();
//        List<String> arbList = CoinListUtils.getArb20TokenList();
//        List<String> ftmList = CoinListUtils.getFtm20TokenList();
//        List<String> avaxCChain20TokenList = CoinListUtils.getAvaxCChain20TokenList();
//        List<String> xdcList = CoinListUtils.getXdc20TokenList();
//        List<String> klayList = CoinListUtils.getKlay20TokenList();
//        List<String> nulsList = CoinListUtils.getKlay20TokenList();
//        List<String> xtzList = CoinListUtils.getXtz20TokenList();
//        List<String> solList = CoinListUtils.getSol20TokenList();
//        List<String> xrpList = CoinListUtils.getXrp20TokenList();
//        List<String> ndauList = CoinListUtils.getNdauSeriesCode();
//        List<String> orc20TokenList = CoinListUtils.getOrc20TokenList();
//        List<String> sgb20TokenList = CoinListUtils.getSgb20TokenList();
//        List<String> hrc20TokenList = CoinListUtils.getHrc20TokenList();
//        List<String> hpb20TokenList = CoinListUtils.getHpb20TokenList();
//        List<String> ame20TokenList = CoinListUtils.getAme20TokenList();
//        List<String> cro20TokenList = CoinListUtils.getCro20TokenList();
//        List<String> ech20TokenList = CoinListUtils.getEch20TokenList();
//        List<String> cube20TokenList = CoinListUtils.getCube20TokenList();
//        List<String> gnosis20TokenList = CoinListUtils.getGnosis20TokenList();
//        List<String> brise20TokenList = CoinListUtils.getBrise20TokenList();
//        List<String> etf20TokenList = CoinListUtils.getEtf20TokenList();
//        List<String> kcc20TokenList = CoinListUtils.getKcc20TokenList();
//        List<String> ethw20TokenList = CoinListUtils.getEthw20TokenList();
//        List<String> ethf20TokenList = CoinListUtils.getEthf20TokenList();
//        List<String> etc20TokenList = CoinListUtils.getEtc20TokenList();
//        List<String> optimismTokenList = CoinListUtils.getOptimism20TokenList();
//        List<String> dracTokenList = CoinListUtils.getDrac20TokenList();
//        List<String> dcTokenList = CoinListUtils.getDc20TokenList();
//        List<String> mtr20TokenList = CoinListUtils.getMtr20TokenList();
//        List<String> fsc20TokenList = CoinListUtils.getFsc20TokenList();
//        List<String> frz20TokenList = CoinListUtils.getFrz20TokenList();
//        List<String> grc20TokenList = CoinListUtils.getGrc20TokenList();
//        List<String> core20TokenList = CoinListUtils.getCore20TokenList();
//        List<String> bttc20TokenList = CoinListUtils.getBttc20TokenList();
//        List<String> zkSync20TokenList = CoinListUtils.getZkSync20TokenList();
//        List<String> fvm20TokenList = CoinListUtils.getFvm20TokenList();
//        List<String> cfx20TokenList = CoinListUtils.getCfx20TokenList();
//        List<String> aurora20TokenList = CoinListUtils.getAurora20TokenList();
//        List<String> eos20TokenList = CoinListUtils.getEos20TokenList();
//        List<String> sui20TokenList = CoinListUtils.getSui20TokenList();
//        List<String> base20TokenList = CoinListUtils.getBase20TokenList();
//        List<String> linea20TokenList = CoinListUtils.getLinea20TokenList();
//        List<String> pego20TokenList = CoinListUtils.getPego20TokenList();
//        List<String> opbnb20TokenList = CoinListUtils.getOpbnb20TokenList();
//        List<String> mantle20TokenList = CoinListUtils.getMantle20TokenList();
//        List<String> ozone20TokenList = CoinListUtils.getOzone20TokenList();
//        List<String> ete20TokenList = CoinListUtils.getEte20TokenList();
//        List<String> qitmeer20TokenList = CoinListUtils.getQitmeer20TokenList();
//        List<String> patex20TokenList = CoinListUtils.getPatex20TokenList();
//        List<String> zkEVM20TokenList = CoinListUtils.getZKEVM20TokenList();
//        List<String> SCROLL20TokenList = CoinListUtils.getSCROLL20TokenList();
//
//        List<String> eosList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getEosSeriesCode();
//        List<String> ontList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getOntSeriesCode();
//        List<String> etpList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getEtpSeriesCode();
//        List<String> trxList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getTrxSeriesCode();
//        List<String> hlpList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getHlpSeriesCode();
//        List<String> ddamList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getDdamSeriesCode();
//        List<String> iotxList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getIotxSeriesCode();
//        List<String> stellarList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getStellarSeriesCode();
//        List<String> nvtNerveList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNvtNerveSeriesCode();
//        List<String> gpbList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getGpbSeriesCode();
//        List<String> algoList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getAlgoSeriesCode();
//        List<String> cruList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getCruSeriesCode();
//        List<String> nknList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNknSeriesCode();
//        List<String> dbcList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getDbcSeriesCode();
//        List<String> bxrList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getBxrSeriesCode();
//        List<String> hvhList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getHvhSeriesCode();
//
//        if(ercTokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH);
//        } else if(bscTokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_BNB_BSC);
//        } else if(xrpList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_XRP);
//        } else if(hecoTokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_HT_HECO);
//        } else if(polygonTokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_MATIC_MATIC);
//        } else if(arbList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_ARB);
//        }else if(ftmList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_FTM);
//        } else if(avaxCChain20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_AVAX_C_CHAIN);
//        }else if(xdcList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_XDC);
//        }else if(ttTokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_TT);
//        }else if(eosList.contains(coinCode) && !coinCode.equals("IOST")){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_EOS);
//        }else if(ontList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ONT);
//        }else if(etpList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETP);
//        }else if(trxList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_TRX);
//        }else if(hlpList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_HLP);
//        }else if(ddamList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_DDAM);
//        }else if(xtzList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_XTZ);
//        }else if(oktList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_OKT);
//        }else if(iotxList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_IOTX);
//        }else if(stellarList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_MOBI);
//        }else if(nulsList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_NULS);
//        }else if(nvtNerveList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_NVTNERVE);
//        } else if("UNP".contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_KPG);
//        }else if(gpbList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_GPB);
//        }else if(solList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_SOL);
//        }else if(bxrList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_BXR);
//        }else if(hvhList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_HVH);
//        }else if(dbcList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_DBC);
//        } else if(sui20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_SUI);
//        }else if(algoList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ALGO);
//        }else if(cruList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_CRU);
//        }else if(nknList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_NKN);
//        }else if(klayList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_KLAY);
//        }else if(ndauList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_NDAU);
//        }else if(orc20TokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_WONG);
//        } else if(sgb20TokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_SGB);
//        }else if(hrc20TokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ONE_HRC20);
//        }else if(hpb20TokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_HPB);
//        }else if(ame20TokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_AME);
//        }else if(cro20TokenList.contains(coinCode)) {
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_CRO);
//        }else if(ech20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ECH);
//        }else if(cube20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_CUBE);
//        }else if(gnosis20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_XDAI);
//        }else if(brise20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_BRISE);
//        }else if(kcc20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_KCS_KCC);
//        }else if(etf20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETF);
//        }else if(ethw20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETHW);
//        }else if(ethf20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETHF);
//        }else if(etc20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETC);
//        }else if(optimismTokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_OPTIMISM);
//        }else if(dracTokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_DRAC);
//        }else if(dcTokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_DOGE_DC);
//        }else if(mtr20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_MTR_MTR);
//        }else if(fsc20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_FON_FSC);
//        }else if(frz20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_FRZSS_FRZ);
//        }else if(grc20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_GPB_GRC30);
//        }else if(core20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_CORE);
//        }else if(bttc20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_BTTC);
//        }else if(zkSync20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_ZKSYNC);
//        }else if(fvm20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_FIL_FVM);
//        }else if(cfx20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_CFX_CFX);
//        }else if(aurora20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_AURORA);
//        }else if(eos20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_EOS_EVM);
//        }else if(base20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_BASE);
//        }else if(linea20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_LINEA);
//        }else if(pego20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_PG_PEGO);
//        }else if(opbnb20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_BNB_OPBNB);
//        }else if(mantle20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_MNT_MANTLE);
//        }else if(ozone20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_OZO_OZONE);
//        }else if(ete20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETE_ETRC20);
//        }else if(qitmeer20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_MEER_QITMEER);
//        }else if(patex20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_PATEX);
//        }else if(zkEVM20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_ZKEVM);
//        }else if(SCROLL20TokenList.contains(coinCode)){
//            exploreStr = managerUtils.getRedisUtil().hget(redisKey, Constants.COIN_CODE_ETH_SCROLL);
//        }

        return exploreStr;
    }
}
