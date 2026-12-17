package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.actn.ACTNBlockChainPath;
import com.swftcoin.infrastructure.blockchain.aelf.AELFBlockChainPath;
import com.swftcoin.infrastructure.blockchain.algo.ALGOBlockChainPath;
import com.swftcoin.infrastructure.blockchain.apt.APTBlockChainPath;
import com.swftcoin.infrastructure.blockchain.blocx.BLOCXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.bnb.BNBBlockChainPath;
import com.swftcoin.infrastructure.blockchain.bos.BOSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.BTCBlockChainPath;
import com.swftcoin.infrastructure.blockchain.bto.BTOBlockChainPath;
import com.swftcoin.infrastructure.blockchain.bxr.BXRBlockChainPath;
import com.swftcoin.infrastructure.blockchain.daps.DAPSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.dbc.DBCBlockChainPath;
import com.swftcoin.infrastructure.blockchain.ddam.DDAMBlockChainPath;
import com.swftcoin.infrastructure.blockchain.ela.ELABlockChainPath;
import com.swftcoin.infrastructure.blockchain.eos.EOSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.eos.VAULTABlockChainPath;
import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import com.swftcoin.infrastructure.blockchain.eth.erc20.GooCoinBlockChainPath;
import com.swftcoin.infrastructure.blockchain.eth.xdc.XDCBlockChainPath;
import com.swftcoin.infrastructure.blockchain.etp.ETPBlockChainPath;
import com.swftcoin.infrastructure.blockchain.evt.EVTBlockChainPath;
import com.swftcoin.infrastructure.blockchain.gat.GATBlockChainPath;
import com.swftcoin.infrastructure.blockchain.gpb.GPBBlockChainPath;
import com.swftcoin.infrastructure.blockchain.hlp.HLPBlockChainPath;
import com.swftcoin.infrastructure.blockchain.hpb.HPBBlockChainPath;
import com.swftcoin.infrastructure.blockchain.hvh.HVHBlockChainPath;
import com.swftcoin.infrastructure.blockchain.iotx.IOTXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.kaspa.KASPABlockChainPath;
import com.swftcoin.infrastructure.blockchain.libra.LIBRABlockChainPath;
import com.swftcoin.infrastructure.blockchain.mobi.MOBIBlockChainPath;
import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.model.btc.BtcCheckAddressModel;
import com.swftcoin.infrastructure.blockchain.model.gat.GatValidateModel;
import com.swftcoin.infrastructure.blockchain.nadu.NDAUBlockChainPath;
import com.swftcoin.infrastructure.blockchain.nas.NASBlockChainPath;
import com.swftcoin.infrastructure.blockchain.nerve.NVTNERVEBlockChainPath;
import com.swftcoin.infrastructure.blockchain.nkn.NKNBlockChainPath;
import com.swftcoin.infrastructure.blockchain.nuls.NULSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.ont.ONTBlockChainPath;
import com.swftcoin.infrastructure.blockchain.pcx.CRUBlockChainPath;
import com.swftcoin.infrastructure.blockchain.pcx.PCXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.sol.SOLBlockChainPath;
import com.swftcoin.infrastructure.blockchain.sui.SUIBlockChainPath;
import com.swftcoin.infrastructure.blockchain.swap.SWAPBlockChainPath;
import com.swftcoin.infrastructure.blockchain.ton.TONBlockChainPath;
import com.swftcoin.infrastructure.blockchain.trx.TRXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.vds.VDSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.vex.VEXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xmr.XMRBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xqr.XQRBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xrp.XRPBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xtz.XTZBlockChainPath;
import com.swftcoin.infrastructure.blockchain.yoyo.YOYOBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Slf4j
public class VerifyUtils {

    /**
     * 校验ETH地址是否合法 (1)0x开头(2)总长度是42(3)除去前两位,后面40位符合0-9,a-f,A-F
     */
    private static final String REGEX_ETH = "^0x[0-9a-fA-F]{40}$";

    /**
     * 查看ETH地址是否合法
     *
     * @param ethAddr
     * @return
     */
    public static boolean checkETHAddr(String ethAddr) {
        return Pattern.compile(REGEX_ETH).matcher(ethAddr).matches();
    }

    private static final String REGEX_MOBI = "^[a-zA-Z0-9]{56}$";
    private static final String REGEX_TRX = "^T[a-zA-Z0-9]{33}$";
    private static final String REGEX_NAS = "^n[a-zA-Z0-9]{34}$";
    private static final String REGEX_EVT = "^EVT[a-zA-Z0-9]{50}$";
    private static final String REGEX_VDS = "^Vc[a-zA-Z0-9]{33}$";
    private static final String REGEX_XQR = "^Q[a-zA-Z0-9]{33}$";
    private static final String REGEX_BNB = "^bnb[a-zA-Z0-9]{39}$";
    private static final String REGEX_ACTN = "^ACTN[a-zA-Z0-9-]{21}$";
    private static final String REGEX_ELA = "^E[a-zA-Z0-9-]{33}$";
    private static final String REGEX_ETP = "^M[a-zA-Z0-9-]{33}$";
    private static final String REGEX_ONT = "^A[a-zA-Z0-9-]{33}$";
    private static final String REGEX_DDAM = "^DD[a-zA-Z0-9-]{64}$";
    private static final String REGEX_IOTX = "^io[a-zA-Z0-9-]{39}$"; // io106xh9pg7fudtx96nldwqpe2ssahhd99uudyrn8
    private static final String REGEX_BCH = "^[1][a-km-zA-HJ-NP-Z1-9]{25,34}$|^[0-9a-z]{42,42}$";
    private static final String REGEX_GPB = "^gpb[a-z0-9]{39}$";
    public static final String REGEXP_YOYO_ADDR = "^[0-9]{5,20}$$";
    private static final String REGEX_ALGO = "^[A-Z1-9]{58}$";
    private static final String REGEX_CRU = "^cT[a-zA-Z0-9]{47}$";
    private static final String REGEX_XTZ = "^tz[1-9a-zA-Z]{34}$";
    private static final String REGEXP_TON_ADDR = "^(UQ|EQ)[a-zA-Z0-9_-]{46}$";

    private static final String REGEX_SOL = "^[1-9A-HJ-NP-Za-km-z]{43,44}$";

    private static final String REGEX_XDC = "^xdc[0-9a-fA-F]{40}$";

    private static final String REGEX_PCX_memo = "^[a-zA-Z0-9]{1,40}$";
    private static final String REGEX_DOGE = "^(D|A|9)[a-km-zA-HJ-NP-Z1-9]{33,34}$";
    private static final String REGEX_LTC = "^(L|M|3)[A-Za-z0-9]{33}$|^(ltc1)[0-9A-Za-z]{39}$";
    private static final String REGEX_NDAU = "^nd[a-z0-9]{46}$";
    private static final String REGEX_NULS = "^NULS[1-9a-zA-Z]{33}$";
    private static final String REGEX_NERVE = "^NERVE[1-9a-zA-Z]{33}$";
    private static final String REGEX_XRP = "^r[1-9A-HJ-NP-Za-km-z]{25,34}$";
    private static final String REGEX_BTC = "^[13][a-km-zA-HJ-NP-Z1-9]{25,34}$|^(bc1)[0-9A-Za-z]{39,59}$";
    private static final String REGEX_GRLC = "^M[a-zA-Z0-9-]{33}$";
    private static final String REGEX_DGB = "^[DS][a-km-zA-HJ-NP-Z1-9]{25,34}$|^(dgb1)[0-9A-Za-z]{39,59}$";
    private static final String REGEX_IFC = "^i[a-zA-Z0-9]{33}$";
    private static final String REGEX_BCD = "^[13][a-km-zA-HJ-NP-Z1-9]{25,34}$";

    private static final String HASH_REGEX_EVM = "^0x[0-9a-fA-F]{64}$";
    private static final String HASH_REGEX_NOT_EVM = "^[0-9a-zA-Z]{10,}$";
    private static final String REGEX_DBC = "^5[a-zA-Z0-9]{47}$";
    private static final String REGEX_BXR = "^BXR[A-Z0-9]{36}$";
    private static final String REGEX_SUI = "^0x[0-9a-f]{64}$";
    private static final String REGEX_HVH = "^(hx|cx)[a-zA-Z0-9]{40}$";
    private static final String REGEX_BLOCX = "^B[a-zA-Z0-9]{33}$";
    private static final String REGEX_AELF = "^[0-9A-Za-z_]{49,}$";
    private static final String REGEX_UTM_SOURCE = "^[a-zA-Z0-9-_]{1,30}$";
    private static final String REGEX_TNULS = "^NULS[0-9A-Za-z]{33,34}$";
    private static final String REGEX_KASPA = "^kaspa:[a-zA-Z0-9]{61}$";
    private static final String REGEX_APT = "^(0x)[a-zA-Z0-9]{64}$";
    /**
     * 校验地址是否合法
     * @param address
     * @param coinCode
     */
    public static boolean verifyAddressByCode(String address, String coinCode) throws Exception {
        String method = "VerifyUtils.verifyAddressByCode";
        boolean flag = false;
        String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
        BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName, coinCode);

        if (baseBlockChainPath instanceof BTCBlockChainPath){
            if (coinCode.equals(Constants.COIN_CODE_BCH) || coinCode.equals(Constants.COIN_CODE_BSV)) {
                return VerifyUtils.checkBCHAddr(address);
            }else if (coinCode.equals(Constants.COIN_CODE_DOGE)) {
                return VerifyUtils.checkDOGEAddr(address);
            } else if (coinCode.equals(Constants.COIN_CODE_LTC)) {
                return VerifyUtils.checkLTCAddr(address);
            }else if (coinCode.equals(Constants.COIN_CODE_GRLC)) {
                return VerifyUtils.checkGRLCAddr(address);
            }else if (coinCode.equals(Constants.COIN_CODE_DGB)) {
                return VerifyUtils.checkDGBAddr(address);
            }else if (coinCode.equals(Constants.COIN_CODE_BCD)) {
                return VerifyUtils.checkBCDAddr(address);
            }
            else if (coinCode.equals(Constants.COIN_CODE_IFC)) {
                return VerifyUtils.checkIfcAddr(address);
            }
            if(!VerifyUtils.isBTCTypeAddress(coinCode,address, beanName)){
                return flag;
            }
            if (coinCode.equals(Constants.COIN_CODE_USDT_OMNI) && address.startsWith("bc1")) {
                // USDT(OMNI) 不支持BTC隔离原生地址
                return flag;
            }
        }else if (baseBlockChainPath instanceof XDCBlockChainPath){
            if(!VerifyUtils.checkXdcAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof ETHBlockChainPath){
            //GooCoin单独校验
            if (baseBlockChainPath instanceof GooCoinBlockChainPath){
                if(!VerifyUtils.checkGooCoinAddr(address)){
                    return flag;
                }
            }else {
                if(!VerifyUtils.checkETHAddr(address)){
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof MOBIBlockChainPath){
            Map<String, String> maps = VerifyUtils.getStellarAddrMemo(address);
            String mobiAddress = maps.get("address");
            String memo = maps.get("memo");
            if(StringUtils.isEmpty(mobiAddress) || !VerifyUtils.isMOBITypeAddress(coinCode,mobiAddress, beanName)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + mobiAddress);
                return flag;
            }
            if(address.contains(Constants.STELLAR_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32
                        || !NumberValidationUtils.isPositiveInteger(memo)){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof EOSBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String eosAddress = maps.get("address");
            String memo = maps.get("memo");

            if(coinCode.equals("IOST")){
                if(eosAddress.length() < 5 || eosAddress.length() > 11){
                    return flag;
                }
            }else {
                if(StringUtils.isEmpty(eosAddress) || !VerifyUtils.isEOSTypeAddress(coinCode,eosAddress)){
                    log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + eosAddress);
                    return flag;
                }
                if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                    if(StringUtils.isEmpty(memo) || memo.length() > 32){
                        log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                        return flag;
                    }
                }
            }

        }else if (baseBlockChainPath instanceof VAULTABlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String eosAddress = maps.get("address");
            String memo = maps.get("memo");

            if(coinCode.equals("IOST")){
                if(eosAddress.length() < 5 || eosAddress.length() > 11){
                    return flag;
                }
            }else {
                if(StringUtils.isEmpty(eosAddress) || !VerifyUtils.isEOSTypeAddress(coinCode,eosAddress)){
                    log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + eosAddress);
                    return flag;
                }
                if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                    if(StringUtils.isEmpty(memo) || memo.length() > 32){
                        log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                        return flag;
                    }
                }
            }

        }else if (baseBlockChainPath instanceof GATBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String gatAddress = maps.get("address");
            String memo = maps.get("memo");
            if(StringUtils.isEmpty(gatAddress) || !VerifyUtils.isGATAccount(gatAddress, beanName, coinCode)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + gatAddress);
                return flag;
            }
            if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof HLPBlockChainPath){
            if(!VerifyUtils.checkHLPAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof DDAMBlockChainPath){
            if(!VerifyUtils.checkDDAMAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof IOTXBlockChainPath){
            if(!VerifyUtils.checkIOTXAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof TRXBlockChainPath){
            if(!VerifyUtils.checkTRXAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof ONTBlockChainPath){
            if(!VerifyUtils.checkONTAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof HPBBlockChainPath){
            if(!VerifyUtils.checkHPBAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof ELABlockChainPath){
            if(!VerifyUtils.checkELAAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof ETPBlockChainPath){
            if(!VerifyUtils.checkETPAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof XQRBlockChainPath){
            if(!VerifyUtils.checkXQRAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof BNBBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String bnbAddress = maps.get("address");
            String memo = maps.get("memo");
            if(StringUtils.isEmpty(bnbAddress) || !VerifyUtils.checkBNBAddr(bnbAddress)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + bnbAddress);
                return flag;
            }
            if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof ACTNBlockChainPath){
            if(!VerifyUtils.checkACTNAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof VDSBlockChainPath){
            if(!VerifyUtils.checkVDSAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof BTOBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String btoAddress = maps.get("address");
            String memo = maps.get("memo");
            if(StringUtils.isEmpty(btoAddress) || !VerifyUtils.isBTOTypeAddress(coinCode,btoAddress)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + btoAddress);
                return flag;
            }
            if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof XMRBlockChainPath){
            if(!VerifyUtils.checkXMRAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof EVTBlockChainPath){
            if(!VerifyUtils.checkEVTAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof NASBlockChainPath){
            if(!VerifyUtils.checkNASAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof LIBRABlockChainPath){
            if(!VerifyUtils.checkLibraAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof NULSBlockChainPath){
            if(!VerifyUtils.isNulsTypeAddress(coinCode,address, beanName)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof GPBBlockChainPath){
            if(!VerifyUtils.checkGpbAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof NVTNERVEBlockChainPath){
            if(!VerifyUtils.isNvtNerveTypeAddress(coinCode, address, beanName)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof SOLBlockChainPath){
            if(!VerifyUtils.checkSOLAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof XTZBlockChainPath){
            if(!VerifyUtils.checkXTZAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof ALGOBlockChainPath){
            if(!VerifyUtils.checkALGOAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof DAPSBlockChainPath){
            if(!VerifyUtils.checkDapsAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof XRPBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String xrpAddress = maps.get("address");
            String memo = maps.get("memo");
            if(StringUtils.isEmpty(xrpAddress) || !VerifyUtils.isXrpAccount(xrpAddress, beanName, coinCode)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + xrpAddress);
                return flag;
            }

            if(!StringUtils.isEmpty(memo)){
                return isInteger(memo);
            }

        }else if (baseBlockChainPath instanceof PCXBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String toAddress = maps.get("address");
            String memo = maps.get("memo");
            if(StringUtils.isEmpty(toAddress) || !VerifyUtils.isPcxAddress(toAddress, beanName, coinCode)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + toAddress);
                return flag;
            }

            if (!StringUtils.isEmpty(memo)) {
                return VerifyUtils.checkPCXmemo(memo);
            }

        }else if (baseBlockChainPath instanceof CRUBlockChainPath){
            if(!VerifyUtils.checkCRUAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof DBCBlockChainPath){
            if(!VerifyUtils.checkDBCAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof SUIBlockChainPath){
            if(!VerifyUtils.checkSUIAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof BXRBlockChainPath){
            if(!VerifyUtils.checkBXRAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof HVHBlockChainPath){
            if(!VerifyUtils.checkHVHAddr(address)) {
                return flag;
            }
        }else if (baseBlockChainPath instanceof BLOCXBlockChainPath){
            if(!VerifyUtils.checkBLOCXAddr(address)) {
                return flag;
            }
        }else if (baseBlockChainPath instanceof AELFBlockChainPath){
            if(!VerifyUtils.checkAELFAddr(address)) {
                return flag;
            }
        }else if (baseBlockChainPath instanceof KASPABlockChainPath){
            if(!VerifyUtils.checkKASPAAddr(address)) {
                return flag;
            }
        }else if (baseBlockChainPath instanceof APTBlockChainPath){
            if(!VerifyUtils.checkAPTAddr(address)) {
                return flag;
            }
        }else if (baseBlockChainPath instanceof NKNBlockChainPath){
            if(!VerifyUtils.checkNKNAddr(coinCode, address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof NDAUBlockChainPath){
            if(!VerifyUtils.checkNdauAddr(address)){
                return flag;
            }
        }else if (baseBlockChainPath instanceof BOSBlockChainPath || baseBlockChainPath instanceof VEXBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String eosAddress = maps.get("address");
            String memo = maps.get("memo");


            if(StringUtils.isEmpty(eosAddress) || !VerifyUtils.isEOSTypeAddress(coinCode,eosAddress)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + eosAddress);
                return flag;
            }
            if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }


        }else if (baseBlockChainPath instanceof YOYOBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String eosAddress = maps.get("address");
            String memo = maps.get("memo");


            if(StringUtils.isEmpty(eosAddress) || !VerifyUtils.isYOYOTypeAddress(coinCode,eosAddress)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + eosAddress);
                return flag;
            }
            if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof TONBlockChainPath){
            Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
            String eosAddress = maps.get("address");
            String memo = maps.get("memo");


            if(StringUtils.isEmpty(eosAddress) || !VerifyUtils.isTONTypeAddress(coinCode,eosAddress)){
                log.error(method + " coinCode:" + coinCode + " address is illegal.address:" + eosAddress);
                return flag;
            }
            if(address.contains(Constants.COMMON_ADDRESS_SYMBOL)){
                if(StringUtils.isEmpty(memo) || memo.length() > 32){
                    log.error(method + " coinCode:" + coinCode + " memo is illegal.memo:" + memo);
                    return flag;
                }
            }
        }else if (baseBlockChainPath instanceof SWAPBlockChainPath) {
            SWAPBlockChainPath swapBlockChainPath = (SWAPBlockChainPath) baseBlockChainPath;
            String addressRegex = swapBlockChainPath.getAddressRegex();
            log.info(method + " coinCode:{}, addressRegex:{}", swapBlockChainPath.getType(), addressRegex);
            if (ServiceUtilMS.getManagerUtils().getApplicationUtils().getMemoCodes().contains(coinCode)) {
                Map<String, String> maps = VerifyUtils.getCommonAddrMemo(address);
                String toAddress = maps.get("address");
                if (StringUtils.isEmpty(toAddress)) {
                    return false;
                }
                return Pattern.compile(addressRegex).matcher(toAddress).matches();
            } else {
                return Pattern.compile(addressRegex).matcher(address).matches();
            }
        }else{
            log.error("verifyAddressByCode---Can't know this coin-->" + coinCode);
            return flag;
        }
        flag = true;
        return flag;
    }

    private static boolean checkGRLCAddr(String address) {
        return Pattern.compile(REGEX_GRLC).matcher(address).matches();

    }
    private static boolean checkDGBAddr(String address) {
        return Pattern.compile(REGEX_DGB).matcher(address).matches();

    }

    private static boolean checkIfcAddr(String address) {
        return Pattern.compile(REGEX_IFC).matcher(address).matches();

    }
    private static boolean checkBCDAddr(String address) {
        return Pattern.compile(REGEX_BCD).matcher(address).matches();

    }

    private static boolean checkNKNAddr(String coinCode, String address) throws Exception {
        boolean flag = false;

        // 渠道号
        String channelNo = ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainChannelNo();
        // 私钥
        String privateKey = ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainPrivateKey();
        // 时间戳
        String timeStamp = new Date().getTime() + "";
        // 获取序列号
        String serialNo = channelNo + timeStamp;
        // 签名
        String sign = SignatureUtil.getMD5Str(serialNo + privateKey);
        // 请求地址
        String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
        NKNBlockChainPath nknBlockChainPath = (NKNBlockChainPath) SpringContextUtil.getBean(beanName);

        String reqUrl = nknBlockChainPath.getValidateAddress();
        BtcCheckAddressModel model = new BtcCheckAddressModel(serialNo, timeStamp, channelNo, sign, address);
        String reqParam = JSONObject.toJSONString(model);
        log.info("BlockChainUtils.is " + coinCode + " type Address BlockChainSys Request Data: " + reqParam);
        String respMessage = HttpUtil.post(reqUrl, reqParam, 30000);
        JSONObject respObj = JSONObject.parseObject(respMessage);
        if (Constants.RESCODE_SUCCESS.equals(respObj.getString(Constants.RESCODE))) {
            String returnData = respObj.getString(Constants.RESDATA);
            if (returnData.equals("true")) {
                flag = true;
            }
        } else {
            log.error("BlockChainUtils.is " + coinCode + " type Address BlockChainSys Response ERROR,Response Msg{}:" + respMessage);
        }
        return flag;
    }

    /**
     * 校验BCH地址
     */
    public static boolean checkBCHAddr(String address) {
        //return Pattern.compile(REGEX_BCH).matcher(address.replace("bitcoincash:", "")).matches(); 币安提币不支持 bitcoincash: 这种地址
        return Pattern.compile(REGEX_BCH).matcher(address).matches();
    }
    /**
     * 校验HPB地址
     * @param address
     * @return
     */
    public static boolean checkHPBAddr(String address) {
        return Pattern.compile(REGEX_ETH).matcher(address).matches();
    }

    private static boolean checkDOGEAddr(String address) {
        return Pattern.compile(REGEX_DOGE).matcher(address).matches();
    }
    private static boolean checkLTCAddr(String address) {
        return Pattern.compile(REGEX_LTC).matcher(address).matches();
    }

    /**
     * 校验TRX地址
     * @param address
     * @return
     */
    public static boolean checkTRXAddr(String address) {
        return Pattern.compile(REGEX_TRX).matcher(address).matches();
    }

    /**
     * 校验YOC地址
     * @param address
     * @return
     */
    public static boolean checkYocAddr(String address) {
        return Pattern.compile(REGEX_ETH).matcher(address).matches();
    }
    /**
     * 校验HLP地址
     * @param address
     * @return
     */
    public static boolean checkHLPAddr(String address) {
        boolean flag = false;
        if(address.length() == 35){
            flag = true;
            return flag;
        }

        return flag;
    }

    public static boolean isInteger(String str) {
        Pattern pattern = Pattern.compile("^[-\\+]?[\\d]*$");
        return pattern.matcher(str).matches();
    }

    public static boolean checkDDAMAddr(String address) {
        // DDd8c6a6ef1a340e189458082c4f3fad65f73d97c2f0b5e921c7b2f4f99f05556a
        return Pattern.compile(REGEX_DDAM).matcher(address).matches();
    }

    public static boolean checkIOTXAddr(String address) {
        return Pattern.compile(REGEX_IOTX).matcher(address).matches();
    }

    /**
     * 校验XMR地址
     * @param address
     * @return
     */
    public static boolean checkXMRAddr(String address) {
        boolean flag = false;
        if(address.length() == 95 || address.length() == 106){
            flag = true;
            return flag;
        }

        return flag;
    }

    /**
     * PCX-memo
     * @param memo
     * @return
     */
    public static boolean checkPCXmemo(String memo) {
        return Pattern.compile(REGEX_PCX_memo).matcher(memo).matches();
    }

    /**
     * 判断指定的字符串是否为NULL
     * @param str
     * @return
     */
    public static boolean isNull(String str) {

        return StringUtils.isEmpty(str) || str.equalsIgnoreCase("null");
    }
    /**
     * 校验GPB地址
     */
    public static boolean checkGpbAddr(String address) {
        return Pattern.compile(REGEX_GPB).matcher(address).matches();
    }

    /**
     * 校验SOL地址
     */
    public static boolean checkSOLAddr(String address) {
        return Pattern.compile(REGEX_SOL).matcher(address).matches();
    }

    /**
     * 校验XDC地址
     */
    public static boolean checkXdcAddr(String address) {
        return Pattern.compile(REGEX_XDC).matcher(address).matches();
    }

    /**
     * 校验EVT地址
     * @param address
     * @return
     */
    public static boolean checkEVTAddr(String address) {
        // EVT6nmgmyppqu6Whk42zPDJmo6Ma4hEVFjtbQGApMEWy8XdzV23iq
        return Pattern.compile(REGEX_EVT).matcher(address).matches();
    }

    /**
     * 校验VDS地址
     * @param address
     * @return
     */
    public static boolean checkVDSAddr(String address) {
        // Vcm6oFceJJVRFx6poFBfQos93CaLSPxC3KZ
        return Pattern.compile(REGEX_VDS).matcher(address).matches();
    }


    /**
     * 校验XQR地址
     * @param address
     * @return
     */
    public static boolean checkXQRAddr(String address) {
        // QgRi38HFFbqmdSRVovvvQauSJYfPmDAzUA
        return Pattern.compile(REGEX_XQR).matcher(address).matches();
    }
    /**
     * 校验BNB地址
     * @param address
     * @return
     */
    public static boolean checkBNBAddr(String address) {
        return Pattern.compile(REGEX_BNB).matcher(address).matches();
    }

    /**
     * 校验NDAU地址
     */
    private static boolean checkNdauAddr(String address) {
        return Pattern.compile(REGEX_NDAU).matcher(address).matches();
    }
    /**
     * 校验ACTN地址
     * @param address
     * @return
     */
    public static boolean checkACTNAddr(String address) {
        // ACTN-HB2C-3D72-U6CG-FXNLT
        return Pattern.compile(REGEX_ACTN).matcher(address).matches();
    }
    /**
     * 校验ELA地址
     * @param address
     * @return
     */
    public static boolean checkELAAddr(String address) {
        // ESqkHLtkbiTqxkouk6TVy6RRuH6f79zHh9
        return Pattern.compile(REGEX_ELA).matcher(address).matches();
    }

    /**
     * 校验ETP地址
     * @param address
     * @return
     */
    public static boolean checkETPAddr(String address) {
        // MFfTgWABcxZiyHpuYir3ZtM2RWvT6ZY2Uh
        return Pattern.compile(REGEX_ETP).matcher(address).matches();
    }

    /**
     * 校验ONT地址
     * @param address
     * @return
     */
    public static boolean checkONTAddr(String address) {
        // AcUyjgT3gEq8TA43C7e1kLbBv46fbi8afH
        return Pattern.compile(REGEX_ONT).matcher(address).matches();
    }

    /**
     * 校验LIBRA地址
     * @param address
     * @return
     */
    public static boolean checkLibraAddr(String address) {
        boolean flag = false;
        if(address.length() == 64){
            flag = true;
            return flag;
        }
        return flag;
    }

    /**
     * 校验nas地址
     * @param address
     * @return
     */
    public static boolean checkNASAddr(String address) {
        return Pattern.compile(REGEX_NAS).matcher(address).matches();
    }


    /**
     * 校验XMR地址
     * @param address
     * @return
     */
    public static boolean checkDapsAddr(String address) {
        boolean flag = false;
        if(address.length() == 99 || address.length() == 110 ){
            flag = true;
            return flag;
        }

        return flag;
    }

    /**
     * 验证是否是BTC类型地址
     *
     * @param coinCode
     * @param coinAddress
     * @return
     * @throws NoSuchAlgorithmException
     * @throws Exception
     */
    public static boolean isBTCTypeAddress(String coinCode, String coinAddress, String beanName) {
        return Pattern.compile(REGEX_BTC).matcher(coinAddress).matches();
    }

    public static boolean checkGooCoinAddr(String address) {
        boolean flag = false;
        String[] split = address.split("#",2);
        address = split[0];
        if (address.startsWith("1") && (address.length()== 33 || address.length()== 34)){
            flag = true;
        }
        return flag;
    }

    // 处理memo地址
    public static Map<String, String> getStellarAddrMemo(String addressMemo) {
        Map<String, String> maps = new HashMap<>();
        String address = "";
        String memo = "";
        int index = addressMemo.indexOf(Constants.STELLAR_ADDRESS_SYMBOL);
        if (index == -1) {
            address = addressMemo;
        } else {
            address = addressMemo.substring(0, index);
            memo = addressMemo.substring(index + 1);
        }
        maps.put("address", address);
        maps.put("memo", memo);
        return maps;
    }

    /**
     * 验证是否为MOBI类型地址
     *
     * @param coinCode
     * @param coinAddress
     * @return
     * @throws Exception
     */
    public static boolean isMOBITypeAddress(String coinCode, String coinAddress, String beanName)  {
        return Pattern.compile(REGEX_MOBI).matcher(coinAddress).matches();
    }


    /**
     * 基本模型
     *
     * @return
     */
    public static BaseChainModel getBaseModel() throws NoSuchAlgorithmException {
        String channelNo = ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainChannelNo();
        String timeStamp = new Date().getTime() + "";
        String privateKey = ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainPrivateKey();
        String serialNo = channelNo + timeStamp;
        // 生成sign
        String sign = SignatureUtil.getMD5Str(serialNo + privateKey);
        return new BaseChainModel(serialNo, timeStamp, channelNo, sign);
    }

    /**
     * 处理eos地址
     */
    public static Map<String, String> getCommonAddrMemo(String addressMemo) {
        Map<String, String> maps = new HashMap<String, String>();
        String address = "";
        String memo = "";
        int index = addressMemo.indexOf(Constants.STELLAR_ADDRESS_SYMBOL);
        if (index == -1) {
            address = addressMemo;
        } else {
            address = addressMemo.substring(0, index);
            memo = addressMemo.substring(index + 1);
        }
        maps.put("address", address);
        maps.put("memo", memo);
        return maps;
    }

    public static boolean isEOSTypeAddress(String coinCode, String coinAddress) throws Exception {
        boolean flag = false;
        if(ObjectUtil.isEmpty(coinAddress) || !Pattern.matches(Constants.REGEXP_EOS_ADDR, coinAddress)){
            return false;
        }
        flag = true;
        return flag;
    }

    public static boolean isGATAccount(String account, String beanName, String coinCode) throws Exception {
        boolean flag = false;
        String method = "VerifyUtils.isGATAccount";
        BaseChainModel chainModel = getBaseModel();
        GatValidateModel model = new GatValidateModel(chainModel, account);
        String reqParam = JSON.toJSONString(model);

        GATBlockChainPath blockChainPath = (GATBlockChainPath) SpringContextUtil.getBean(beanName, coinCode);
        String reqUrl = blockChainPath.getValidateAcctName();

        log.info(method + " Request is " + reqParam);
        String respMessage = HttpUtil.post(reqUrl, reqParam);
        log.info(method + " Response is " + respMessage);
        JSONObject respObj = JSONObject.parseObject(respMessage);
        if (Constants.RESCODE_SUCCESS.equals(respObj.getString(Constants.RESCODE))) {
            String returnData = respObj.getString(Constants.RESDATA);
            if (returnData.equals("true")) {
                flag = true;
            }
        } else {
            log.error(method + " BlockChainSys Response ERROR,Response Msg{}:" + respMessage);
        }
        return flag;
    }

    public static boolean isBTOTypeAddress(String coinCode, String coinAddress) throws Exception {
        boolean flag = false;
        if(ObjectUtil.isEmpty(coinAddress) || coinAddress.length() > 12){
            return false;
        }
        flag = true;
        return flag;
    }

    /**
     * 验证是否是NULS类型地址
     *
     * @param coinCode
     * @param coinAddress
     * @return
     * @throws NoSuchAlgorithmException
     * @throws Exception
     */
    public static boolean isNulsTypeAddress(String coinCode, String coinAddress, String beanName )  {
        return Pattern.compile(REGEX_NULS).matcher(coinAddress).matches();
    }

    public static boolean isTNulsTypeAddress(String coinAddress)  {
        return Pattern.compile(REGEX_TNULS).matcher(coinAddress).matches();
    }

    public static boolean isNvtNerveTypeAddress(String coinCode, String address, String beanName)  {
        return Pattern.compile(REGEX_NERVE).matcher(address).matches();
    }

    public static boolean isXrpAccount(String address, String beanName, String coinCode)  {
        return Pattern.compile(REGEX_XRP).matcher(address).matches();
    }

    public static boolean isPcxAddress(String address, String beanName, String coinCode)  {
        return Pattern.compile(REGEX_PCX_memo).matcher(address).matches();
    }

    public static boolean isYOYOTypeAddress(String coinCode, String coinAddress) {
        boolean flag = false;
        if(ObjectUtil.isEmpty(coinAddress) || !Pattern.matches(REGEXP_YOYO_ADDR, coinAddress)){
            return false;
        }
        flag = true;
        return flag;
    }

    public static boolean isTONTypeAddress(String coinCode, String coinAddress) {
        boolean flag = false;
        if(ObjectUtil.isEmpty(coinAddress) || !Pattern.matches(REGEXP_TON_ADDR, coinAddress)){
            return false;
        }
        flag = true;
        return flag;
    }

    /**
     * 校验SOL地址
     */
    public static boolean checkALGOAddr(String address) {
        return Pattern.compile(REGEX_ALGO).matcher(address).matches();
    }

    /**
     * CRU-memo
     * @param memo
     * @return
     */
    public static boolean checkCRUAddr(String memo) {
        return Pattern.compile(REGEX_CRU).matcher(memo).matches();
    }
    /**
     * 校验DBC地址
     */
    public static boolean checkDBCAddr(String memo) {
        return Pattern.compile(REGEX_DBC).matcher(memo).matches();
    }
    /**
     * 校验SUI地址
     */
    public static boolean checkSUIAddr(String memo) {
        return Pattern.compile(REGEX_SUI).matcher(memo).matches();
    }
    /**
     * 校验BXR地址
     */
    public static boolean checkBXRAddr(String memo) {
        return Pattern.compile(REGEX_BXR).matcher(memo).matches();
    }
    /**
     * 校验HVH地址
     */
    public static boolean checkHVHAddr(String memo) {
        return Pattern.compile(REGEX_HVH).matcher(memo).matches();
    }
    /**
     * 校验BLOCX地址
     */
    public static boolean checkBLOCXAddr(String memo) {
        return Pattern.compile(REGEX_BLOCX).matcher(memo).matches();
    }
    /**
     * 校验AELF地址
     */
    public static boolean checkAELFAddr(String memo) {
        return Pattern.compile(REGEX_AELF).matcher(memo).matches();
    }
    /**
     * 校验XTZ地址
     */
    public static boolean checkXTZAddr(String address) {
        return Pattern.compile(REGEX_XTZ).matcher(address).matches();
    }
    public static boolean checkKASPAAddr(String memo) {
        return Pattern.compile(REGEX_KASPA).matcher(memo).matches();
    }
    public static boolean checkAPTAddr(String memo) {
        return Pattern.compile(REGEX_APT).matcher(memo).matches();
    }

    /**
     * 校验交易hash是否合法
     * @param hash
     * @param coinCode
     */
    public static boolean verifyHashByCode(String hash, String coinCode){
        if (CoinListUtils.getEvmTokenList().contains(coinCode)) {
            return checkEvmHash(hash);
        }else {
            return checkNotEvmHash(hash);
        }
    }
    /**
     * 校验evm链hash
     */
    public static boolean checkEvmHash(String hash) {
        return Pattern.compile(HASH_REGEX_EVM).matcher(hash).matches();
    }

    /**
     * 校验非evm链hash
     */
    public static boolean checkNotEvmHash(String hash) {
        return Pattern.compile(HASH_REGEX_NOT_EVM).matcher(hash).matches();
    }

    /**
     * 校验 utm_source
     */
    public static boolean checkUtmSource(String utmSource) {
        return Pattern.compile(REGEX_UTM_SOURCE).matcher(utmSource).matches();
    }
}
