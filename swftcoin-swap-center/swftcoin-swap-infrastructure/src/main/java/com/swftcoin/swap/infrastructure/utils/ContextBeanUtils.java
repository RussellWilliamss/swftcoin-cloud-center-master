package com.swftcoin.swap.infrastructure.utils;


import com.swftcoin.infrastructure.common.Constants;

public class ContextBeanUtils {
    /**
     * 格式化Method 名称
     * 币种名称 将单词第一个字母大写其余小写
     * @param coinName
     * @return
     */
//    public static String formatMethodName(String coinName){
////        String str = coinName.substring(0,1).toUpperCase() + coinName.substring(1).toLowerCase();
//        return coinName;
//    }

    /**
     * 格式化中间Method 名称
     * 币种名称 将单词第一个字母大写其余小写
     * @param coinName
     * @return
     */
    public static String formatBaseAccountMethodName(String coinName){
        if (coinName.equals(Constants.COIN_CODE_1ST)){
            coinName = "FIRSTBLOOLD";
        } else if(coinName.equals(Constants.COIN_CODE_CK_USD)){
            coinName = "CKUSD";
        }else if(coinName.equals(Constants.COIN_CODE_KSS_E)){
            coinName = "KSS_E";
        }else if(coinName.equals(Constants.COIN_CODE_KSS_W)){
            coinName = "KSS_W";
        }else if(coinName.equals(Constants.COIN_CODE_USDT_OMNI)){
            coinName = "USDT";
        }else if(coinName.equals(Constants.COIN_CODE_PAI_ERC20)){
            coinName = "PAI";
        }else if(coinName.equals(Constants.COIN_CODE_PAI_ODEM)){
            coinName = "ODE";
        }else if(coinName.equals(Constants.COIN_CODE_USDT_ERC20)){
            coinName = "USDTE";
        }else if(coinName.equals(Constants.COIN_CODE_VOLLAR)){
            coinName = "VDS";
        }else if(coinName.equals(Constants.COIN_CODE_USDTRON)){
            coinName = "USDTRON";
        }else if(coinName.equals(Constants.COIN_CODE_USDCTRON)){
            coinName = "USDCTRON";
        }else if(coinName.equals(Constants.COIN_CODE_TUSDTRON)){
            coinName = "TUSDTRON";
        }else if(coinName.equals(Constants.COIN_CODE_WINTRON)){
            coinName = "WINTRON";
        }else if(coinName.equals(Constants.COIN_CODE_USDTERC)){
            coinName = "USDTERC";
        }else if(coinName.equals(Constants.COIN_CODE_999)){
            coinName = "A999";
        }else if(coinName.equals(Constants.COIN_CODE_USDT_EOS)){
            coinName = "USDTEOS";
        }else if(coinName.equals(Constants.COIN_CODE_IQ_EOS)){
            coinName = "IQEOS";
        }else if(coinName.equals(Constants.COIN_CODE_BNB_BSC)){
            coinName = "BNBBSC";
        }else if(coinName.equals(Constants.COIN_CODE_HT_HECO)){
            coinName = "HTHECO";
        }else if(coinName.equals(Constants.COIN_CODE_IFC_1932)) {
            coinName = "IFC";
        }else if(coinName.equals(Constants.COIN_CODE_MATIC_MATIC)) {
            coinName = "POLYGON";
        }else if(coinName.equals(Constants.COIN_CODE_NVTNERVE)) {
            coinName = "NVTNERVE";
        }else if(coinName.equals(Constants.COIN_CODE_OKT)) {
            coinName = "OKCHAIN";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_ARB)) {
            coinName = "ARB";
        }else if(coinName.equals(Constants.COIN_CODE_AVAX_C_CHAIN)) {
            coinName = "AVAXCCHAIN";
        }else if(coinName.equals(Constants.COIN_CODE_ONE_HRC20)) {
            coinName = "ONEHRC";
        }else if(coinName.equals(Constants.COIN_CODE_XDAI)) {
            coinName = "GNOSIS";
        }else if(coinName.equals(Constants.COIN_CODE_BRISE)) {
            coinName = "BRISE";
        }else if(coinName.equals(Constants.COIN_CODE_KCS_KCC)) {
            coinName = "KCC";
        }else if(coinName.equals(Constants.COIN_CODE_ETF)) {
            coinName = "ETF";
        }else if(coinName.equals(Constants.COIN_CODE_ETHW)) {
            coinName = "ETHW";
        }else if(coinName.equals(Constants.COIN_CODE_ETHF)) {
            coinName = "ETHF";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_OPTIMISM)) {
            coinName = "OPTIMISM";
        }else if(coinName.equals(Constants.COIN_CODE_DRAC)){
            coinName = "DRAC";
        }else if(coinName.equals(Constants.COIN_CODE_DOGE_DC)){
            coinName = "DC";
        }else if(coinName.equals(Constants.COIN_CODE_MTR_MTR)){
            coinName = "MTR";
        }else if(coinName.equals(Constants.COIN_CODE_FON_FSC)){
            coinName = "FON";
        }else if(coinName.equals(Constants.COIN_CODE_FRZSS_FRZ)){
            coinName = "FRZ";
        }else if(coinName.equals(Constants.COIN_CODE_GPB_GRC30)){
            coinName = "GRC";
        }else if(coinName.equals(Constants.COIN_CODE_CORE)){
            coinName = "CORE";
        }else if(coinName.equals(Constants.COIN_CODE_BTTC)){
            coinName = "BTTC";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_ZKSYNC)){
            coinName = "ZKSYNC";
        }else if(coinName.equals(Constants.COIN_CODE_FIL_FVM)){
            coinName = "FVM";
        }else if(coinName.equals(Constants.COIN_CODE_CFX_CFX)){
            coinName = "CFX";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_AURORA)){
            coinName = "AURORA";
        }else if(coinName.equals(Constants.COIN_CODE_EOS_EVM)){
            coinName = "EVM";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_BASE)){
            coinName = "BASE";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_LINEA)){
            coinName = "LINEA";
        }else if(coinName.equals(Constants.COIN_CODE_PG_PEGO)){
            coinName = "PEGO";
        }else if(coinName.equals(Constants.COIN_CODE_BNB_OPBNB)){
            coinName = "OPBNB";
        }else if(coinName.equals(Constants.COIN_CODE_MNT_MANTLE)){
            coinName = "MANTLE";
        }else if(coinName.equals(Constants.COIN_CODE_OZO_OZONE)){
            coinName = "OZONE";
        }else if(coinName.equals(Constants.COIN_CODE_ETE_ETRC20)){
            coinName = "ETE";
        }else if(coinName.equals(Constants.COIN_CODE_MEER_QITMEER)){
            coinName = "QITMEER";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_PATEX)){
            coinName = "PATEX";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_ZKEVM)){
            coinName = "ZKEVM";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_SCROLL)){
            coinName = "SCROLL";
        }else if(coinName.equals(Constants.COIN_CODE_HVH)) {
            coinName = "HVH";
        }else if(coinName.equals(Constants.COIN_CODE_BLOCX)) {
            coinName = "BLOCX";
        }else if(coinName.equals(Constants.COIN_CODE_DIS)) {
            coinName = "DIS";
        }else if(coinName.equals(Constants.COIN_CODE_METIS)) {
            coinName = "METIS";
        }else if(coinName.equals(Constants.COIN_CODE_MOONRIVER)) {
            coinName = "MOONRIVER";
        }else if(coinName.equals(Constants.COIN_CODE_MOONBEAM)) {
            coinName = "MOONBEAM";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_MANTA)) {
            coinName = "MANTA";
        }else if(coinName.equals(Constants.COIN_CODE_CMEMO)) {
            coinName = "CMEMO";
        }else if(coinName.equals(Constants.COIN_CODE_ELF_AELF)) {
            coinName = "AELF";
        }else if(coinName.equals(Constants.COIN_CODE_USDT_AELF)) {
            coinName = "USDTAELF";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_BLAST)) {
            coinName = "BLAST";
        }else if(coinName.equals(Constants.COIN_CODE_PLS_PLS)) {
            coinName = "PLS";
        }else if(coinName.equals(Constants.COIN_CODE_AREA_AREA)) {
            coinName = "AREA";
        }else if(coinName.equals(Constants.COIN_CODE_BTC_MERLIN)) {
            coinName = "MERLIN";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_FRAXTAL)) {
            coinName = "FRAXTAL";
        }else if(coinName.equals(Constants.COIN_CODE_OKB_XLAYER)) {
            coinName = "XLAYER";
        }else if(coinName.equals(Constants.COIN_CODE_VANA)) {
            coinName = "VANA";
        }else if(coinName.equals(Constants.COIN_CODE_SONIC)) {
            coinName = "SONIC";
        }else if(coinName.equals(Constants.COIN_CODE_TON)) {
            coinName = "TON";
        }else if(coinName.equals(Constants.COIN_CODE_A_VAULTA)) {
            coinName = "VAULTA";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_ONCHAIN)) {
            coinName = "ONCHAIN";
        }else if(coinName.equals(Constants.COIN_CODE_CELO)) {
            coinName = "CELO";
        }else if(coinName.equals(Constants.COIN_CODE_APE_APE)) {
            coinName = "APECHAIN";
        }else if(coinName.equals(Constants.COIN_CODE_KLAY)) {
            coinName = "KLAY";
        }else if(coinName.equals(Constants.COIN_CODE_DOGE_LAIKA)) {
            coinName = "LAIKA";
        }else if(coinName.equals(Constants.COIN_CODE_KAS)) {
            coinName = "KASPA";
        }else if(coinName.equals(Constants.COIN_CODE_APT)) {
            coinName = "APT";
        }else if(coinName.equals(Constants.COIN_CODE_BERA)) {
            coinName = "BERA";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_UNICHAIN)) {
            coinName = "UNICHAIN";
        }else if(coinName.equals(Constants.COIN_CODE_HSK_HASHKEY)) {
            coinName = "HASHKEY";
        }else if(coinName.equals(Constants.COIN_CODE_ETH_WORLDCHAIN)) {
            coinName = "WORLDCHAIN";
        }else if(coinName.equals(Constants.COIN_CODE_HYPE_HYPEREVM)) {
            coinName = "HYPEREVM";
        }else if(coinName.equals(Constants.COIN_CODE_TICS_QUBETICS)) {
            coinName = "QUBETICS";
        }
        String str = coinName.substring(0,1).toUpperCase() + coinName.substring(1).toLowerCase();
        return str;
    }

    /**
     * 格式化 BlockChainPath Bean 的名字
     * @param coinCode
     * @return
     */
    public static String formatBlockChainPathBeanName(String coinCode) {
        //1st 的bean name 是 first floold
        if (coinCode.equals(Constants.COIN_CODE_1ST)){
            coinCode = "FIRSTBLOOLD";
        } else if(coinCode.equals(Constants.COIN_CODE_CK_USD)){
            coinCode = "CKUSD";
        }else if(coinCode.equals(Constants.COIN_CODE_KSS_E)){
            coinCode = "KSS_E";
        }else if(coinCode.equals(Constants.COIN_CODE_KSS_W)){
            coinCode = "KSS_W";
        }else if(coinCode.equals(Constants.COIN_CODE_USDT_OMNI)){
            coinCode = "USDT";
        }else if(coinCode.equals(Constants.COIN_CODE_PAI_ERC20)){
            coinCode = "PAI";
        }else if(coinCode.equals(Constants.COIN_CODE_PAI_ODEM)){
            coinCode = "ODE";
        }else if(coinCode.equals(Constants.COIN_CODE_USDT_ERC20)){
            coinCode = "USDTE";
        }else if(coinCode.equals(Constants.COIN_CODE_VOLLAR)){
            coinCode = "VDS";
        }else if(coinCode.equals(Constants.COIN_CODE_USDTRON)){
            coinCode = "USDTRON";
        }else if(coinCode.equals(Constants.COIN_CODE_USDCTRON)){
            coinCode = "USDCTRON";
        }else if(coinCode.equals(Constants.COIN_CODE_TUSDTRON)){
            coinCode = "TUSDTRON";
        }else if(coinCode.equals(Constants.COIN_CODE_WINTRON)){
            coinCode = "WINTRON";
        }else if(coinCode.equals(Constants.COIN_CODE_808TA)){
            coinCode = "A808TA";
        }else if(coinCode.equals(Constants.COIN_CODE_0XD)){
            coinCode = "A0XD";
        }else if(coinCode.equals(Constants.COIN_CODE_USDTERC)){
            coinCode = "USDTERC";
        }else if(coinCode.equals(Constants.COIN_CODE_999)){
            coinCode = "A999";
        }else if(coinCode.equals(Constants.COIN_CODE_USDT_EOS)){
            coinCode = "USDTEOS";
        }else if(coinCode.equals(Constants.COIN_CODE_USDC_XLM)){
            coinCode = "USDCXLM";
        }else if(coinCode.equals(Constants.COIN_CODE_IQ_EOS)){
            coinCode = "IQEOS";
        }else if(coinCode.equals(Constants.COIN_CODE_BNB_BSC)){
            coinCode = "BNBBSC";
        }else if(coinCode.equals(Constants.COIN_CODE_HT_HECO)){
            coinCode = "HTHECO";
        }else if(coinCode.equals(Constants.COIN_CODE_IFC_1932)) {
            coinCode = "IFC";
        }else if(coinCode.equals(Constants.COIN_CODE_MATIC_MATIC)) {
            coinCode = "POLYGON";
        }else if(coinCode.equals(Constants.COIN_CODE_NVTNERVE)) {
            coinCode = "NVTNERVE";
        }else if(coinCode.equals(Constants.COIN_CODE_OKT)) {
            coinCode = "OKCHAIN";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_ARB)) {
            coinCode = "ARB";
        }else if(coinCode.equals(Constants.COIN_CODE_AVAX_C_CHAIN)) {
            coinCode = "AVAXCCHAIN";
        }else if(coinCode.equals(Constants.COIN_CODE_ONE_HRC20)) {
            coinCode = "ONEHRC";
        }else if(coinCode.equals(Constants.COIN_CODE_XDAI)) {
            coinCode = "GNOSIS";
        }else if(coinCode.equals(Constants.COIN_CODE_BRISE)) {
            coinCode = "BRISE";
        }else if(coinCode.equals(Constants.COIN_CODE_KCS_KCC)) {
            coinCode = "KCC";
        }else if(coinCode.equals(Constants.COIN_CODE_ETF)) {
            coinCode = "ETF";
        }else if(coinCode.equals(Constants.COIN_CODE_ETHW)) {
            coinCode = "ETHW";
        }else if(coinCode.equals(Constants.COIN_CODE_ETHF)) {
            coinCode = "ETHF";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_OPTIMISM)) {
            coinCode = "OPTIMISM";
        }else if(coinCode.equals(Constants.COIN_CODE_DRAC)){
            coinCode = "DRAC";
        }else if(coinCode.equals(Constants.COIN_CODE_DOGE_DC)){
            coinCode = "DC";
        }else if(coinCode.equals(Constants.COIN_CODE_MTR_MTR)){
            coinCode = "MTR";
        }else if(coinCode.equals(Constants.COIN_CODE_FON_FSC)){
            coinCode = "FON";
        }else if(coinCode.equals(Constants.COIN_CODE_FRZSS_FRZ)){
            coinCode = "FRZ";
        }else if(coinCode.equals(Constants.COIN_CODE_GPB_GRC30)){
            coinCode = "GRC";
        }else if(coinCode.equals(Constants.COIN_CODE_CORE)){
            coinCode = "CORE";
        }else if(coinCode.equals(Constants.COIN_CODE_BTTC)){
            coinCode = "BTTC";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_ZKSYNC)){
            coinCode = "ZKSYNC";
        }else if(coinCode.equals(Constants.COIN_CODE_FIL_FVM)){
            coinCode = "FVM";
        }else if(coinCode.equals(Constants.COIN_CODE_CFX_CFX)){
            coinCode = "CFX";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_AURORA)){
            coinCode = "AURORA";
        }else if(coinCode.equals(Constants.COIN_CODE_EOS_EVM)){
            coinCode = "EOSEVM";
        }else if(coinCode.equals(Constants.COIN_CODE_SSWP_SUI)){
            coinCode = "SSWPSUI";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_BASE)){
            coinCode = "BASE";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_LINEA)){
            coinCode = "LINEA";
        }else if(coinCode.equals(Constants.COIN_CODE_PG_PEGO)){
            coinCode = "PEGO";
        }else if(coinCode.equals(Constants.COIN_CODE_BNB_OPBNB)){
            coinCode = "OPBNB";
        }else if(coinCode.equals(Constants.COIN_CODE_MNT_MANTLE)){
            coinCode = "MANTLE";
        }else if(coinCode.equals(Constants.COIN_CODE_SEI)){
            coinCode = "SEI";
        }else if(coinCode.equals(Constants.COIN_CODE_OZO_OZONE)){
            coinCode = "OZONE";
        }else if(coinCode.equals(Constants.COIN_CODE_ETE_ETRC20)){
            coinCode = "ETE";
        }else if(coinCode.equals(Constants.COIN_CODE_MEER_QITMEER)){
            coinCode = "QITMEER";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_PATEX)){
            coinCode = "PATEX";
        }else if(coinCode.equals(Constants.COIN_CODE_BTC_LIGHTNING)){
            coinCode = "BTCLIGHTNING";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_ZKEVM)){
            coinCode = "ZKEVM";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_SCROLL)){
            coinCode = "SCROLL";
        }else if(coinCode.equals(Constants.COIN_CODE_USDT_DOT)){
            coinCode = "DOT";
        }else if(coinCode.equals(Constants.COIN_CODE_HVH)) {
            coinCode = "HVH";
        }else if(coinCode.equals(Constants.COIN_CODE_BLOCX)) {
            coinCode = "BLOCX";
        }else if(coinCode.equals(Constants.COIN_CODE_1000SATS)) {
            coinCode = "SATS";
        }else if(coinCode.equals(Constants.COIN_CODE_DIS)) {
            coinCode = "DIS";
        }else if(coinCode.equals(Constants.COIN_CODE_METIS)) {
            coinCode = "METIS";
        }else if(coinCode.equals(Constants.COIN_CODE_MOONRIVER)) {
            coinCode = "MOONRIVER";
        }else if(coinCode.equals(Constants.COIN_CODE_MOONBEAM)) {
            coinCode = "MOONBEAM";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_MANTA)) {
            coinCode = "MANTA";
        }else if(coinCode.equals(Constants.COIN_CODE_STRK)) {
            coinCode = "STRK";
        }else if(coinCode.equals(Constants.COIN_CODE_CMEMO)) {
            coinCode = "CMEMO";
        }else if(coinCode.equals(Constants.COIN_CODE_ELF_AELF)) {
            coinCode = "AELF";
        }else if(coinCode.equals(Constants.COIN_CODE_USDT_AELF)) {
            coinCode = "USDTAELF";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_BLAST)) {
            coinCode = "BLAST";
        }else if(coinCode.equals(Constants.COIN_CODE_PLS_PLS)) {
            coinCode = "PLS";
        }else if(coinCode.equals(Constants.COIN_CODE_AREA_AREA)) {
            coinCode = "AREA";
        }else if(coinCode.equals(Constants.COIN_CODE_BTC_MERLIN)) {
            coinCode = "MERLIN";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_FRAXTAL)) {
            coinCode = "FRAXTAL";
        }else if(coinCode.equals(Constants.COIN_CODE_OKB_XLAYER)) {
            coinCode = "XLAYER";
        }else if(coinCode.equals(Constants.COIN_CODE_VANA)) {
            coinCode = "VANA";
        }else if(coinCode.equals(Constants.COIN_CODE_SONIC)) {
            coinCode = "SONIC";
        }else if(coinCode.equals(Constants.COIN_CODE_TON)) {
            coinCode = "TON";
        }else if(coinCode.equals(Constants.COIN_CODE_A_VAULTA)) {
            coinCode = "VAULTA";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_ONCHAIN)) {
            coinCode = "ONCHAIN";
        }else if(coinCode.equals(Constants.COIN_CODE_CELO)) {
            coinCode = "CELO";
        }else if(coinCode.equals(Constants.COIN_CODE_APE_APE)) {
            coinCode = "APECHAIN";
        }else if(coinCode.equals(Constants.COIN_CODE_KLAY)) {
            coinCode = "KLAY";
        }else if(coinCode.equals(Constants.COIN_CODE_DOGE_LAIKA)) {
            coinCode = "LAIKA";
        }else if(coinCode.equals(Constants.COIN_CODE_KAS)) {
            coinCode = "KASPA";
        }else if(coinCode.equals(Constants.COIN_CODE_APT)) {
            coinCode = "APT";
        }else if(coinCode.equals(Constants.COIN_CODE_BERA)) {
            coinCode = "BERA";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_UNICHAIN)) {
            coinCode = "UNICHAIN";
        }else if(coinCode.equals(Constants.COIN_CODE_HSK_HASHKEY)) {
            coinCode = "HASHKEY";
        }else if(coinCode.equals(Constants.COIN_CODE_ETH_WORLDCHAIN)) {
            coinCode = "WORLDCHAIN";
        }else if(coinCode.equals(Constants.COIN_CODE_TICS_QUBETICS)) {
            coinCode = "QUBETICS";
        }else if(coinCode.equals(Constants.COIN_CODE_HYPE_HYPEREVM)) {
            coinCode = "HYPEREVM";
        }

        coinCode = coinCode + "BlockChainPath";
        return coinCode;
    }



    // kyc提交接口传入network转化
    public static String identityCheckBlockChainPathCoinCode(String network){
        if (network.equals("BSC")){
            network = Constants.COIN_CODE_BNB_BSC;
        } else if(network.equals("HECO")){
            network = Constants.COIN_CODE_HT_HECO;
        } else if(network.equals("IFC")){
            network = Constants.COIN_CODE_IFC_1932;
        }else if(network.equals("POLYGON")){
            network = Constants.COIN_CODE_MATIC_MATIC;
        }else if(network.equals("NVTNERVE")) {
            network = "NVTNERVE";
        }else if(network.equals("OKExChain")){
            network = Constants.COIN_CODE_OKT;
        }else if(network.equals("ARB")){
            network = Constants.COIN_CODE_ETH_ARB;
        }else if(network.equals("AVAXC")){
            network = Constants.COIN_CODE_AVAX_C_CHAIN;
        }
        return network;
    }

    /**
     * 恢复得到币种
     * @param beanName
     * @return
     */
    public static String revertBlockChainPathCoinCode(String beanName){
        String formatCode = beanName.replaceAll("BlockChainPath", "");
        if (formatCode.equals("FIRSTBLOOLD")){
            formatCode = Constants.COIN_CODE_1ST;
        } else if(formatCode.equals("CKUSD")){
            formatCode = Constants.COIN_CODE_CK_USD;
        }else if(formatCode.equals("KSS_E")){
            formatCode = Constants.COIN_CODE_KSS_E;
        }else if(formatCode.equals("KSS_W")){
            formatCode = Constants.COIN_CODE_KSS_W;
        }else if(formatCode.equals("USDT")){
            formatCode = Constants.COIN_CODE_USDT_OMNI;
        }else if(formatCode.equals("PAI")){
            formatCode = Constants.COIN_CODE_PAI_ERC20;
        }else if(formatCode.equals("ODE")){
            formatCode = Constants.COIN_CODE_PAI_ODEM;
        }else if(formatCode.equals("USDTE")){
            formatCode = Constants.COIN_CODE_USDT_ERC20;
        }else if(formatCode.equals("VDS")){
            formatCode = Constants.COIN_CODE_VOLLAR;
        }else if(formatCode.equals("USDTRON")){
            formatCode = Constants.COIN_CODE_USDTRON;
        }else if(formatCode.equals("USDCTRON")){
            formatCode = Constants.COIN_CODE_USDCTRON;
        }else if(formatCode.equals("TUSDTRON")){
            formatCode = Constants.COIN_CODE_TUSDTRON;
        }else if(formatCode.equals("WINTRON")){
            formatCode = Constants.COIN_CODE_WINTRON;
        }else if(formatCode.equals("A808TA")){
            formatCode = Constants.COIN_CODE_808TA;
        }else if(formatCode.equals("A0XD")){
            formatCode = Constants.COIN_CODE_0XD;
        }else if(formatCode.equals("USDTERC")){
            formatCode = Constants.COIN_CODE_USDTERC;
        }else if(formatCode.equals("A999")){
            formatCode = Constants.COIN_CODE_999;
        }else if(formatCode.equals("USDTEOS")){
            formatCode = Constants.COIN_CODE_USDT_EOS;
        }else if(formatCode.equals("IQEOS")){
            formatCode = Constants.COIN_CODE_IQ_EOS;
        }else if(formatCode.equals("BNBBSC")){
            formatCode = Constants.COIN_CODE_BNB_BSC;
        }else if(formatCode.equals("HTHECO")){
            formatCode = Constants.COIN_CODE_HT_HECO;
        }else if(formatCode.equals("IFC")){
            formatCode = Constants.COIN_CODE_IFC_1932;
        }else if(formatCode.equals("POLYGON")){
            formatCode = Constants.COIN_CODE_MATIC_MATIC;
        }else if(formatCode.equals("NVTNERVE")) {
            formatCode = "NVTNERVE";
        }else if(formatCode.equals("OKCHAIN")){
            formatCode = Constants.COIN_CODE_OKT;
        }else if(formatCode.equals("ARB")) {
            formatCode = Constants.COIN_CODE_ETH_ARB;
        }else if(formatCode.equals("AVAXCCHAIN")) {
            formatCode = Constants.COIN_CODE_AVAX_C_CHAIN;
        }else if(formatCode.equals("ONEHRC")) {
            formatCode = Constants.COIN_CODE_ONE_HRC20;
        }else if(formatCode.equals("GNOSIS")) {
            formatCode = Constants.COIN_CODE_XDAI;
        }else if(formatCode.equals("BRISE")) {
            formatCode = Constants.COIN_CODE_BRISE;
        }else if(formatCode.equals("KCC")) {
            formatCode = Constants.COIN_CODE_KCS_KCC;
        }else if(formatCode.equals("ETF")) {
            formatCode = Constants.COIN_CODE_ETF;
        }else if(formatCode.equals("ETHW")) {
            formatCode = Constants.COIN_CODE_ETHW;
        }else if(formatCode.equals("ETHF")) {
            formatCode = Constants.COIN_CODE_ETHF;
        }else if(formatCode.equals("OPTIMISM")){
            formatCode = Constants.COIN_CODE_ETH_OPTIMISM;
        }else if(formatCode.equals("DRAC")){
            formatCode = Constants.COIN_CODE_DRAC;
        }else if(formatCode.equals("DC")){
            formatCode = Constants.COIN_CODE_DOGE_DC;
        }else if(formatCode.equals("MTR")){
            formatCode = Constants.COIN_CODE_MTR_MTR;
        }else if(formatCode.equals("FON")){
            formatCode = Constants.COIN_CODE_FON_FSC;
        }else if(formatCode.equals("FRZ")){
            formatCode = Constants.COIN_CODE_FRZSS_FRZ;
        }else if(formatCode.equals("GRC")){
            formatCode = Constants.COIN_CODE_GPB_GRC30;
        }else if(formatCode.equals("CORE")){
            formatCode = Constants.COIN_CODE_CORE;
        }else if(formatCode.equals("BTTC")){
            formatCode = Constants.COIN_CODE_BTTC;
        }else if(formatCode.equals("ZKSYNC")){
            formatCode = Constants.COIN_CODE_ETH_ZKSYNC;
        }else if(formatCode.equals("FVM")){
            formatCode = Constants.COIN_CODE_FIL_FVM;
        }else if(formatCode.equals("CFX")){
            formatCode = Constants.COIN_CODE_CFX_CFX;
        }else if(formatCode.equals("AURORA")){
            formatCode = Constants.COIN_CODE_ETH_AURORA;
        }else if(formatCode.equals("EVM")){
            formatCode = Constants.COIN_CODE_EOS_EVM;
        }else if(formatCode.equals("BASE")){
            formatCode = Constants.COIN_CODE_ETH_BASE;
        }else if(formatCode.equals("LINEA")){
            formatCode = Constants.COIN_CODE_ETH_LINEA;
        }else if(formatCode.equals("PEGO")){
            formatCode = Constants.COIN_CODE_PG_PEGO;
        }else if(formatCode.equals("OPBNB")){
            formatCode = Constants.COIN_CODE_BNB_OPBNB;
        }else if(formatCode.equals("MANTLE")){
            formatCode = Constants.COIN_CODE_MNT_MANTLE;
        }else if(formatCode.equals("OZONE")){
            formatCode = Constants.COIN_CODE_OZO_OZONE;
        }else if(formatCode.equals("ETE")){
            formatCode = Constants.COIN_CODE_ETE_ETRC20;
        }else if(formatCode.equals("QITMEER")){
            formatCode = Constants.COIN_CODE_MEER_QITMEER;
        }else if(formatCode.equals("PATEX")){
            formatCode = Constants.COIN_CODE_ETH_PATEX;
        }else if(formatCode.equals("ZKEVM")){
            formatCode = Constants.COIN_CODE_ETH_ZKEVM;
        }else if(formatCode.equals("SCROLL")){
            formatCode = Constants.COIN_CODE_ETH_SCROLL;
        }else if(formatCode.equals("HVH")){
            formatCode = Constants.COIN_CODE_HVH;
        }else if(formatCode.equals("BLOCX")){
            formatCode = Constants.COIN_CODE_BLOCX;
        }else if(formatCode.equals("SATS")){
            formatCode = Constants.COIN_CODE_1000SATS;
        }else if(formatCode.equals("SSWPSUI")){
            formatCode = Constants.COIN_CODE_SSWP_SUI;
        }else if(formatCode.equals("DIS")){
            formatCode = Constants.COIN_CODE_DIS;
        }else if(formatCode.equals("METIS")) {
            formatCode = Constants.COIN_CODE_METIS;
        }else if(formatCode.equals("MOONRIVER")) {
            formatCode = Constants.COIN_CODE_MOONRIVER;
        }else if(formatCode.equals("MOONBEAM")) {
            formatCode = Constants.COIN_CODE_MOONBEAM;
        }else if(formatCode.equals("MANTA")) {
            formatCode = Constants.COIN_CODE_ETH_MANTA;
        }else if(formatCode.equals("CMEMO")) {
            formatCode = Constants.COIN_CODE_CMEMO;
        }else if(formatCode.equals("AELF")) {
            formatCode = Constants.COIN_CODE_ELF_AELF;
        }else if(formatCode.equals("USDTAELF")) {
            formatCode = Constants.COIN_CODE_USDT_AELF;
        }else if(formatCode.equals("BLAST")) {
            formatCode = Constants.COIN_CODE_ETH_BLAST;
        }else if(formatCode.equals("PLS")) {
            formatCode = Constants.COIN_CODE_PLS_PLS;
        }else if(formatCode.equals("AREA")) {
            formatCode = Constants.COIN_CODE_AREA_AREA;
        }else if(formatCode.equals("MERLIN")) {
            formatCode = Constants.COIN_CODE_BTC_MERLIN;
        }else if(formatCode.equals("FRAXTAL")) {
            formatCode = Constants.COIN_CODE_ETH_FRAXTAL;
        }else if(formatCode.equals("XLAYER")) {
            formatCode = Constants.COIN_CODE_OKB_XLAYER;
        }else if(formatCode.equals("VANA")) {
            formatCode = Constants.COIN_CODE_VANA;
        }else if(formatCode.equals("SONIC")) {
            formatCode = Constants.COIN_CODE_SONIC;
        }else if(formatCode.equals("TON")) {
            formatCode = Constants.COIN_CODE_TON;
        }else if(formatCode.equals("VAULTA")) {
            formatCode = Constants.COIN_CODE_A_VAULTA;
        }else if(formatCode.equals("ONCHAIN")) {
            formatCode = Constants.COIN_CODE_ETH_ONCHAIN;
        }else if(formatCode.equals("CELO")) {
            formatCode = Constants.COIN_CODE_CELO;
        }else if(formatCode.equals("APECHAIN")) {
            formatCode = Constants.COIN_CODE_APE_APE;
        }else if(formatCode.equals("KLAY")) {
            formatCode = Constants.COIN_CODE_KLAY;
        }else if(formatCode.equals("LAIKA")) {
            formatCode = Constants.COIN_CODE_DOGE_LAIKA;
        }else if(formatCode.equals("KASPA")) {
            formatCode = Constants.COIN_CODE_KAS;
        }else if(formatCode.equals("APT")) {
            formatCode = Constants.COIN_CODE_APT;
        }else if(formatCode.equals("BERA")) {
            formatCode = Constants.COIN_CODE_BERA;
        }else if(formatCode.equals("UNICHAIN")) {
            formatCode = Constants.COIN_CODE_ETH_UNICHAIN;
        }else if(formatCode.equals("HASHKEY")) {
            formatCode = Constants.COIN_CODE_HSK_HASHKEY;
        }else if(formatCode.equals("WORLDCHAIN")) {
            formatCode = Constants.COIN_CODE_ETH_WORLDCHAIN;
        }else if(formatCode.equals("QUBETICS")) {
            formatCode = Constants.COIN_CODE_TICS_QUBETICS;
        }else if(formatCode.equals("HYPEREVM")) {
            formatCode = Constants.COIN_CODE_HYPE_HYPEREVM;
        }
        return formatCode;
    }
}
