package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.utils.ExceptionUtils;
import com.swftcoin.swap.infrastructure.converter.base.ApiConverterInterface;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 *
 * 获取spring容器，以访问容器中定义的其他bean
 */
@Component
@Slf4j
public class SpringContextUtil implements ApplicationContextAware {
    // Spring应用上下文环境
    private static ApplicationContext applicationContext;

    /**
     * 实现ApplicationContextAware接口的回调方法，设置上下文环境
     *
     * @param applicationContext
     */
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        SpringContextUtil.applicationContext = applicationContext;
    }

    /**
     * @return ApplicationContext
     */
    public static ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    /**
     * 获取对象
     * 这里重写了bean方法，起主要作用
     * @param beanName
     * @return Object 一个以所给名字注册的bean的实例
     * @throws Exception
     */
    public static Object getBean(String beanName) throws InterruptedException {

        return getBean(beanName, ContextBeanUtils.revertBlockChainPathCoinCode(beanName));
    }
    /**
     * 获取对象
     * 这里重写了bean方法，起主要作用
     * @param beanName
     * @return Object 一个以所给名字注册的bean的实例
     * @throws Exception
     */
    public static Object getBean(String beanName, String coinCode) throws InterruptedException {
        String method = "getBean";
        Object obj;
        try{
            List<String> erc20Token = CoinListUtils.getErc20TokenList();
            List<String> bsc20Token = CoinListUtils.getBsc20tokenList();
            List<String> heco20Token = CoinListUtils.getHeco20tokenList();
            List<String> polygon20Token = CoinListUtils.getPolygon20TokenList();
            List<String> okt20Token = CoinListUtils.getOkt20TokenList();
            List<String> tt20Token = CoinListUtils.getTt20TokenList();
            List<String> arb20Token = CoinListUtils.getArb20TokenList();
            List<String> ftm20Token = CoinListUtils.getFtm20TokenList();
            List<String> avaxCChain20Token = CoinListUtils.getAvaxCChain20TokenList();
            List<String> xdc20Token = CoinListUtils.getXdc20TokenList();
            List<String> sol20Token = CoinListUtils.getSol20TokenList();
            List<String> bxr20Token = CoinListUtils.getBxr20TokenList();
            List<String> xrp20Token = CoinListUtils.getXrp20TokenList();
            List<String> klay20Token = CoinListUtils.getKlay20TokenList();
            List<String> nuls20Token = CoinListUtils.getNuls20TokenList();
            List<String> xtz20Token = CoinListUtils.getXtz20TokenList();
            List<String> trx20Token = CoinListUtils.getTrx20TokenList();
            List<String> orc20Token = CoinListUtils.getOrc20TokenList();
            List<String> sgb20Token = CoinListUtils.getSgb20TokenList();
            List<String> hrc20Token = CoinListUtils.getHrc20TokenList();
            List<String> hpb20Token = CoinListUtils.getHpb20TokenList();
            List<String> ame20Token = CoinListUtils.getAme20TokenList();
            List<String> cro20Token = CoinListUtils.getCro20TokenList();
            List<String> ech20Token = CoinListUtils.getEch20TokenList();
            List<String> cube20Token = CoinListUtils.getCube20TokenList();
            List<String> gnosis20Token = CoinListUtils.getGnosis20TokenList();
            List<String> brise20Token = CoinListUtils.getBrise20TokenList();
            List<String> kcc20Token = CoinListUtils.getKcc20TokenList();
            List<String> etf20Token = CoinListUtils.getEtf20TokenList();
            List<String> ethw20Token = CoinListUtils.getEthw20TokenList();
            List<String> ethf20Token = CoinListUtils.getEthf20TokenList();
            List<String> etc20Token = CoinListUtils.getEtc20TokenList();
            List<String> optimism20Token = CoinListUtils.getOptimism20TokenList();
            List<String> drac20Token = CoinListUtils.getDrac20TokenList();
            List<String> dc20Token = CoinListUtils.getDc20TokenList();
            List<String> mtr20Token = CoinListUtils.getMtr20TokenList();
            List<String> algo20Token = ServiceUtilMS.getManagerUtils().getApplicationUtils().getAlgoSeriesCode();
            List<String> fsc20Token = CoinListUtils.getFsc20TokenList();
            List<String> frz20Token = CoinListUtils.getFrz20TokenList();
            List<String> grc20Token = CoinListUtils.getGrc20TokenList();
            List<String> core20Token = CoinListUtils.getCore20TokenList();
            List<String> bttc20Token = CoinListUtils.getBttc20TokenList();
            List<String> zkSync20Token = CoinListUtils.getZkSync20TokenList();
            List<String> fvm20Token = CoinListUtils.getFvm20TokenList();
            List<String> cfx20Token = CoinListUtils.getCfx20TokenList();
            List<String> aurora20Token = CoinListUtils.getAurora20TokenList();
            List<String> eos20Token = CoinListUtils.getEos20TokenList();
            List<String> base20Token = CoinListUtils.getBase20TokenList();
            List<String> linea20Token = CoinListUtils.getLinea20TokenList();
            List<String> pego20Token = CoinListUtils.getPego20TokenList();
            List<String> opbnb20Token = CoinListUtils.getOpbnb20TokenList();
            List<String> mantle20Token = CoinListUtils.getMantle20TokenList();
            List<String> ozone20Token = CoinListUtils.getOzone20TokenList();
            List<String> ete20Token = CoinListUtils.getEte20TokenList();
            List<String> qitmeer20Token = CoinListUtils.getQitmeer20TokenList();
            List<String> patex20Token = CoinListUtils.getPatex20TokenList();
            List<String> zkEVM20Token = CoinListUtils.getZKEVM20TokenList();
            List<String> SCROLL20Token = CoinListUtils.getSCROLL20TokenList();
            List<String> sui20Token = CoinListUtils.getSui20TokenList();
            List<String> dis20Token = CoinListUtils.getDis20TokenList();
            List<String> metis20Token = CoinListUtils.getMetis20TokenList();
            List<String> moonriver20Token = CoinListUtils.getMoonriver20TokenList();
            List<String> moonbeam20Token = CoinListUtils.getMoonbeam20TokenList();
            List<String> manta20Token = CoinListUtils.getMANTA20TokenList();
            List<String> cmemo20Token = CoinListUtils.getCMEMO20TokenList();
            List<String> blast20Token = CoinListUtils.getBLAST20TokenList();
            List<String> pls20Token = CoinListUtils.getPLS20TokenList();
            List<String> area20Token = CoinListUtils.getAREA20TokenList();
            List<String> merlin20Token = CoinListUtils.getMerlin20TokenList();
            List<String> fraxtal20Token = CoinListUtils.getFraxtal20TokenList();
            List<String> xlayer20Token = CoinListUtils.getXLAYER20TokenList();
            List<String> vana20Token = CoinListUtils.getVANA20TokenList();
            List<String> sonic20Token = CoinListUtils.getSONIC20TokenList();
            List<String> ton20Token = CoinListUtils.getTON20TokenList();
            List<String> onchain20Token = CoinListUtils.getONCHAIN20TokenList();
            List<String> celo20Token = CoinListUtils.getCELO20TokenList();
            List<String> ape20Token = CoinListUtils.getAPE20TokenList();
            List<String> laika20Token = CoinListUtils.getLAIKA20TokenList();
            List<String> kaspa20Token = CoinListUtils.getKASPA20TokenList();
            List<String> bera20Token = CoinListUtils.getBERA20TokenList();
            List<String> unichain20Token = CoinListUtils.getUNICHAIN20TokenList();
            List<String> hashkey20Token = CoinListUtils.getHASHKEY20TokenList();
            List<String> worldchain20Token = CoinListUtils.getWORLDCHAIN20TokenList();
            List<String> apt20Token = CoinListUtils.getApt20TokenList();
            List<String> qubetics20Token = CoinListUtils.getQUBETICS20TokenList();
            List<String> hyperevm20Token = CoinListUtils.getHYPEREVM20TokenList();

            erc20Token.remove(Constants.COIN_CODE_ETH);
            bsc20Token.remove(Constants.COIN_CODE_BNB_BSC);
            heco20Token.remove(Constants.COIN_CODE_HT_HECO);
            polygon20Token.remove(Constants.COIN_CODE_MATIC_MATIC);
            okt20Token.remove(Constants.COIN_CODE_OKT);
            nuls20Token.remove(Constants.COIN_CODE_NULS);
            tt20Token.remove(Constants.COIN_CODE_TT);
            arb20Token.remove(Constants.COIN_CODE_ETH_ARB);
            ftm20Token.remove(Constants.COIN_CODE_FTM);
            avaxCChain20Token.remove(Constants.COIN_CODE_AVAX_C_CHAIN);
            xdc20Token.remove(Constants.COIN_CODE_XDC);
            sol20Token.remove(Constants.COIN_CODE_SOL);
            bxr20Token.remove(Constants.COIN_CODE_BXR);
            algo20Token.remove(Constants.COIN_CODE_ALGO);
            xrp20Token.remove(Constants.COIN_CODE_XRP);
            klay20Token.remove(Constants.COIN_CODE_KLAY);
            xtz20Token.remove(Constants.COIN_CODE_XTZ);
            trx20Token.remove(Constants.COIN_CODE_TRX);
            orc20Token.remove(Constants.COIN_CODE_WONG);
            sgb20Token.remove(Constants.COIN_CODE_SGB);
            hrc20Token.remove(Constants.COIN_CODE_ONE_HRC20);
            hpb20Token.remove(Constants.COIN_CODE_HPB);
            ame20Token.remove(Constants.COIN_CODE_AME);
            cro20Token.remove(Constants.COIN_CODE_CRO);
            ech20Token.remove(Constants.COIN_CODE_ECH);
            cube20Token.remove(Constants.COIN_CODE_CUBE);
            gnosis20Token.remove(Constants.COIN_CODE_XDAI);
            brise20Token.remove(Constants.COIN_CODE_BRISE);
            kcc20Token.remove(Constants.COIN_CODE_KCS_KCC);
            etf20Token.remove(Constants.COIN_CODE_ETF);
            ethw20Token.remove(Constants.COIN_CODE_ETHW);
            ethf20Token.remove(Constants.COIN_CODE_ETHF);
            etc20Token.remove(Constants.COIN_CODE_ETC);
            optimism20Token.remove(Constants.COIN_CODE_ETH_OPTIMISM);
            drac20Token.remove(Constants.COIN_CODE_DRAC);
            dc20Token.remove(Constants.COIN_CODE_DOGE_DC);
            mtr20Token.remove(Constants.COIN_CODE_MTR_MTR);
            fsc20Token.remove(Constants.COIN_CODE_FON_FSC);
            frz20Token.remove(Constants.COIN_CODE_FRZSS_FRZ);
            grc20Token.remove(Constants.COIN_CODE_GPB_GRC30);
            core20Token.remove(Constants.COIN_CODE_CORE);
            bttc20Token.remove(Constants.COIN_CODE_BTTC);
            zkSync20Token.remove(Constants.COIN_CODE_ETH_ZKSYNC);
            fvm20Token.remove(Constants.COIN_CODE_FIL_FVM);
            cfx20Token.remove(Constants.COIN_CODE_CFX_CFX);
            eos20Token.remove(Constants.COIN_CODE_EOS_EVM);
            aurora20Token.remove(Constants.COIN_CODE_ETH_AURORA);
            base20Token.remove(Constants.COIN_CODE_ETH_BASE);
            linea20Token.remove(Constants.COIN_CODE_ETH_LINEA);
            pego20Token.remove(Constants.COIN_CODE_PG_PEGO);
            opbnb20Token.remove(Constants.COIN_CODE_BNB_OPBNB);
            mantle20Token.remove(Constants.COIN_CODE_MNT_MANTLE);
            ozone20Token.remove(Constants.COIN_CODE_OZO_OZONE);
            ete20Token.remove(Constants.COIN_CODE_ETE_ETRC20);
            qitmeer20Token.remove(Constants.COIN_CODE_MEER_QITMEER);
            patex20Token.remove(Constants.COIN_CODE_ETH_PATEX);
            zkEVM20Token.remove(Constants.COIN_CODE_ETH_ZKEVM);
            SCROLL20Token.remove(Constants.COIN_CODE_ETH_SCROLL);
            sui20Token.remove(Constants.COIN_CODE_SUI);
            dis20Token.remove(Constants.COIN_CODE_DIS);
            metis20Token.remove(Constants.COIN_CODE_METIS);
            moonbeam20Token.remove(Constants.COIN_CODE_MOONBEAM);
            moonriver20Token.remove(Constants.COIN_CODE_MOONRIVER);
            manta20Token.remove(Constants.COIN_CODE_ETH_MANTA);
            blast20Token.remove(Constants.COIN_CODE_ETH_BLAST);
            cmemo20Token.remove(Constants.COIN_CODE_CMEMO);
            pls20Token.remove(Constants.COIN_CODE_PLS_PLS);
            area20Token.remove(Constants.COIN_CODE_AREA_AREA);
            merlin20Token.remove(Constants.COIN_CODE_BTC_MERLIN);
            fraxtal20Token.remove(Constants.COIN_CODE_ETH_FRAXTAL);
            xlayer20Token.remove(Constants.COIN_CODE_OKB_XLAYER);
            vana20Token.remove(Constants.COIN_CODE_VANA);
            sonic20Token.remove(Constants.COIN_CODE_SONIC);
            bera20Token.remove(Constants.COIN_CODE_BERA);
            unichain20Token.remove(Constants.COIN_CODE_ETH_UNICHAIN);
            onchain20Token.remove(Constants.COIN_CODE_ETH_ONCHAIN);
            ton20Token.remove(Constants.COIN_CODE_TON);
            celo20Token.remove(Constants.COIN_CODE_CELO);
            ape20Token.remove(Constants.COIN_CODE_APE_APE);
            laika20Token.remove(Constants.COIN_CODE_DOGE_LAIKA);
            kaspa20Token.remove(Constants.COIN_CODE_KAS);
            hashkey20Token.remove(Constants.COIN_CODE_HSK_HASHKEY);
            worldchain20Token.remove(Constants.COIN_CODE_ETH_WORLDCHAIN);
            apt20Token.remove(Constants.COIN_CODE_APT);
            qubetics20Token.remove(Constants.COIN_CODE_TICS_QUBETICS);
            hyperevm20Token.remove(Constants.COIN_CODE_HYPE_HYPEREVM);

            if (!applicationContext.containsBean(beanName) && erc20Token.contains(coinCode)) {
                return applicationContext.getBean("ERC20BlockChainPath");

            } else if (!applicationContext.containsBean(beanName) && bsc20Token.contains(coinCode)) {
                return applicationContext.getBean("BSC20BlockChainPath");

            } else if (!applicationContext.containsBean(beanName) && heco20Token.contains(coinCode)) {
                return applicationContext.getBean("HECO20BlockChainPath");

            } else if (!applicationContext.containsBean(beanName) && polygon20Token.contains(coinCode)) {
                return applicationContext.getBean("POLYGON20BlockChainPath");

            } else if (!applicationContext.containsBean(beanName) && okt20Token.contains(coinCode)) {
                return applicationContext.getBean("OKCHAIN20BlockChainPath");

            }else if (!applicationContext.containsBean(beanName) && nuls20Token.contains(coinCode)) {
                return applicationContext.getBean("NULS20BlockChainPath");

            } else if (!applicationContext.containsBean(beanName) && tt20Token.contains(coinCode)) {
                return applicationContext.getBean("TT20BlockChainPath");

            } else if (!applicationContext.containsBean(beanName) && arb20Token.contains(coinCode)) {
                return applicationContext.getBean("ARB20BlockChainPath");

            }else if (!applicationContext.containsBean(beanName) && ftm20Token.contains(coinCode)) {
                return applicationContext.getBean("FTM20BlockChainPath");

            }else if (!applicationContext.containsBean(beanName) && avaxCChain20Token.contains(coinCode)) {
                return applicationContext.getBean("AVAXCCHAIN20BlockChainPath");

            }else if (!applicationContext.containsBean(beanName) && xdc20Token.contains(coinCode)) {
                return applicationContext.getBean("XDC20BlockChainPath");

            }else if (!applicationContext.containsBean(beanName) && xtz20Token.contains(coinCode)) {
                return applicationContext.getBean("XTZ20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && sol20Token.contains(coinCode)) {
                return applicationContext.getBean("SOL20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && bxr20Token.contains(coinCode)) {
                return applicationContext.getBean("BXR20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && algo20Token.contains(coinCode)) {
                return applicationContext.getBean("ALGO20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && xrp20Token.contains(coinCode)) {
                return applicationContext.getBean("XRP20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && klay20Token.contains(coinCode)) {
                return applicationContext.getBean("KLAY20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && trx20Token.contains(coinCode)) {
                return applicationContext.getBean("TRX20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && orc20Token.contains(coinCode)) {
                return applicationContext.getBean("ORC20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && sgb20Token.contains(coinCode)) {
                return applicationContext.getBean("SGB20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && hrc20Token.contains(coinCode)) {
                return applicationContext.getBean("ONEHRC20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && hpb20Token.contains(coinCode)) {
                return applicationContext.getBean("HPB20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && ame20Token.contains(coinCode)) {
                return applicationContext.getBean("AME20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && cro20Token.contains(coinCode)) {
                return applicationContext.getBean("CRO20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && ech20Token.contains(coinCode)) {
                return applicationContext.getBean("ECH20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && cube20Token.contains(coinCode)) {
                return applicationContext.getBean("CUBE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && gnosis20Token.contains(coinCode)){
                return applicationContext.getBean("GNOSIS20BlockChainPath");
            } else if(!applicationContext.containsBean(beanName) && brise20Token.contains(coinCode)){
                return applicationContext.getBean("BRISE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && kcc20Token.contains(coinCode)){
                return applicationContext.getBean("KCC20BlockChainPath");
            } else if(!applicationContext.containsBean(beanName) && etf20Token.contains(coinCode)){
                return applicationContext.getBean("ETF20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && ethw20Token.contains(coinCode)){
                return applicationContext.getBean("ETHW20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && ethf20Token.contains(coinCode)){
                return applicationContext.getBean("ETHF20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && etc20Token.contains(coinCode)){
                return applicationContext.getBean("ETC20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && optimism20Token.contains(coinCode)){
                return applicationContext.getBean("OPTIMISM20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && drac20Token.contains(coinCode)){
                return applicationContext.getBean("DRAC20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && dc20Token.contains(coinCode)){
                return applicationContext.getBean("DC20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && mtr20Token.contains(coinCode)){
                return applicationContext.getBean("MTR20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && fsc20Token.contains(coinCode)){
                return applicationContext.getBean("FON20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && frz20Token.contains(coinCode)){
                return applicationContext.getBean("FRZ20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && grc20Token.contains(coinCode)){
                return applicationContext.getBean("GRC20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && core20Token.contains(coinCode)){
                return applicationContext.getBean("CORE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && bttc20Token.contains(coinCode)){
                return applicationContext.getBean("BTTC20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && zkSync20Token.contains(coinCode)){
                return applicationContext.getBean("ZKSYNC20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && fvm20Token.contains(coinCode)){
                return applicationContext.getBean("FVM20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && cfx20Token.contains(coinCode)){
                return applicationContext.getBean("CFX20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && aurora20Token.contains(coinCode)){
                return applicationContext.getBean("AURORA20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && eos20Token.contains(coinCode)){
                return applicationContext.getBean("EOSEVM20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && base20Token.contains(coinCode)){
                return applicationContext.getBean("BASE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && linea20Token.contains(coinCode)){
                return applicationContext.getBean("LINEA20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && pego20Token.contains(coinCode)){
                return applicationContext.getBean("PEGO20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && opbnb20Token.contains(coinCode)){
                return applicationContext.getBean("OPBNB20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && mantle20Token.contains(coinCode)){
                return applicationContext.getBean("MANTLE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && ozone20Token.contains(coinCode)){
                return applicationContext.getBean("OZONE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && ete20Token.contains(coinCode)){
                return applicationContext.getBean("ETE20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && qitmeer20Token.contains(coinCode)){
                return applicationContext.getBean("QITMEER20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && patex20Token.contains(coinCode)){
                return applicationContext.getBean("PATEX20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && zkEVM20Token.contains(coinCode)){
                return applicationContext.getBean("ZKEVM20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && SCROLL20Token.contains(coinCode)){
                return applicationContext.getBean("SCROLL20BlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && sui20Token.contains(coinCode)){
                return applicationContext.getBean("SUIBlockChainPath");
            }else if(!applicationContext.containsBean(beanName) && dis20Token.contains(coinCode)){
                return applicationContext.getBean("DIS20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && metis20Token.contains(coinCode)) {
                return applicationContext.getBean("METIS20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && moonbeam20Token.contains(coinCode)) {
                return applicationContext.getBean("MOONBEAM20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && moonriver20Token.contains(coinCode)) {
                return applicationContext.getBean("MOONRIVER20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && manta20Token.contains(coinCode)) {
                return applicationContext.getBean("MANTA20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && blast20Token.contains(coinCode)) {
                return applicationContext.getBean("BLAST20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && cmemo20Token.contains(coinCode)) {
                return applicationContext.getBean("CMEMO20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && pls20Token.contains(coinCode)) {
                return applicationContext.getBean("PLS20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && area20Token.contains(coinCode)) {
                return applicationContext.getBean("AREA20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && merlin20Token.contains(coinCode)) {
                return applicationContext.getBean("MERLIN20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && fraxtal20Token.contains(coinCode)) {
                return applicationContext.getBean("FRAXTAL20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && xlayer20Token.contains(coinCode)) {
                return applicationContext.getBean("XLAYER20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && vana20Token.contains(coinCode)) {
                return applicationContext.getBean("VANA20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && sonic20Token.contains(coinCode)) {
                return applicationContext.getBean("SONIC20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && ton20Token.contains(coinCode)) {
                return applicationContext.getBean("TON20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && kaspa20Token.contains(coinCode)) {
                return applicationContext.getBean("KASPA20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && apt20Token.contains(coinCode)) {
                return applicationContext.getBean("APT20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && onchain20Token.contains(coinCode)) {
                return applicationContext.getBean("ONCHAIN20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && celo20Token.contains(coinCode)) {
                return applicationContext.getBean("CELO20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && ape20Token.contains(coinCode)) {
                return applicationContext.getBean("APECHAIN20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && laika20Token.contains(coinCode)) {
                return applicationContext.getBean("LAIKA20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && bera20Token.contains(coinCode)) {
                return applicationContext.getBean("BERA20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && unichain20Token.contains(coinCode)) {
                return applicationContext.getBean("UNICHAIN20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && hashkey20Token.contains(coinCode)) {
                return applicationContext.getBean("HASHKEY20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && worldchain20Token.contains(coinCode)) {
                return applicationContext.getBean("WORLDCHAIN20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && qubetics20Token.contains(coinCode)) {
                return applicationContext.getBean("QUBETICS20BlockChainPath");
            }else if (!applicationContext.containsBean(beanName) && hyperevm20Token.contains(coinCode)) {
                return applicationContext.getBean("HYPEREVM20BlockChainPath");
            }else {
                obj = applicationContext.getBean(beanName);
            }
        } catch (BeansException e) {
            log.error(method + "params {} BeansException:", beanName, e );
            Thread.sleep(5000);
            obj = applicationContext.getBean(beanName);
            if (ObjectUtil.isEmpty(obj) ){
                log.error(method + " Spring getBean Error null->" + beanName);
            }
        }
        return obj;
    }

    public static ApiConverterInterface getApiConverterBean(String coinCode) {
        String method = "getContractTransactionBean";
        ApiConverterInterface obj = null;
        try {
            if (AccountUtils.getSolSeriesCode().contains(coinCode)) {
                return (ApiConverterInterface) applicationContext.getBean("SolApiConverter");
            }
        } catch (BeansException e) {
            log.error(method + " BeansException:" + ExceptionUtils.getExceptionMsg(e) + " " + coinCode);
        }
        return obj;
    }

}
