package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressExtPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressMapper;
import com.swftcoin.db.dao.platformAddress.PlatformAddressPO;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSpareExtPO;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSpareMapper;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSparePO;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.actn.ACTNBlockChainPath;
import com.swftcoin.infrastructure.blockchain.aelf.AELFBlockChainPath;
import com.swftcoin.infrastructure.blockchain.algo.ALGOBlockChainPath;
import com.swftcoin.infrastructure.blockchain.apt.APTBlockChainPath;
import com.swftcoin.infrastructure.blockchain.blocx.BLOCXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.bnb.BNBBlockChainPath;
import com.swftcoin.infrastructure.blockchain.bos.BOSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.BTCBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.DOGEBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.UNPBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.USDTBlockChainPath;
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
import com.swftcoin.infrastructure.blockchain.model.*;
import com.swftcoin.infrastructure.blockchain.model.bos.BosSendModel;
import com.swftcoin.infrastructure.blockchain.model.btc.BtcBalanceAccountModel;
import com.swftcoin.infrastructure.blockchain.model.btc.BtcBalanceModel;
import com.swftcoin.infrastructure.blockchain.model.btc.BtcSendCoinModel;
import com.swftcoin.infrastructure.blockchain.model.btc.BtcSendCoinOfflineModel;
import com.swftcoin.infrastructure.blockchain.model.bto.BtoSendModel;
import com.swftcoin.infrastructure.blockchain.model.cru.CruSendModel;
import com.swftcoin.infrastructure.blockchain.model.dbc.DbcSendModel;
import com.swftcoin.infrastructure.blockchain.model.eos.EosSendModel;
import com.swftcoin.infrastructure.blockchain.model.gat.GatSendModel;
import com.swftcoin.infrastructure.blockchain.model.mobi.MobiusBalanceModel;
import com.swftcoin.infrastructure.blockchain.model.mobi.MobiusQueryBlockModel;
import com.swftcoin.infrastructure.blockchain.model.mobi.MobiusSendCoinModel;
import com.swftcoin.infrastructure.blockchain.model.pcx.PcxQueryConfirmModel;
import com.swftcoin.infrastructure.blockchain.model.pcx.PcxSendModel;
import com.swftcoin.infrastructure.blockchain.model.ton.TonSendModel;
import com.swftcoin.infrastructure.blockchain.model.usdt.UsdtSendCoinModel;
import com.swftcoin.infrastructure.blockchain.model.vaulta.VaultaSendModel;
import com.swftcoin.infrastructure.blockchain.model.vex.VexSendModel;
import com.swftcoin.infrastructure.blockchain.model.xrp.XrpSendModel;
import com.swftcoin.infrastructure.blockchain.model.yoyo.YoyoSendModel;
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
import com.swftcoin.infrastructure.blockchain.ton.TONBlockChainPath;
import com.swftcoin.infrastructure.blockchain.trx.TRXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.vds.VDSBlockChainPath;
import com.swftcoin.infrastructure.blockchain.vet.VETBlockChainPath;
import com.swftcoin.infrastructure.blockchain.vex.VEXBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xem.XEMBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xmr.XMRBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xqr.XQRBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xrp.XRPBlockChainPath;
import com.swftcoin.infrastructure.blockchain.xtz.XTZBlockChainPath;
import com.swftcoin.infrastructure.blockchain.yoyo.YOYOBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.infrastructure.converter.base.ApiConverterInterface;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.security.NoSuchAlgorithmException;
import java.util.*;

@Component
@Slf4j
public class BlockChainUtils {

    private static final String baseMethod = "BlockUtils";
    private static final String REDIS_LOCK_PLATFORM_ADDRESS_SPARE = "lock-platform-address-spare:";


    @Autowired
    private ApplicationUtils applicationUtils;



    /**
     * 获取币种余额
     * @param coinCode
     * @param addr
     * @return
     * @throws InterruptedException
     */
    public static String getCoinCodeBalance(String coinCode, String addr) throws InterruptedException {
        String balance = "";
        String method = baseMethod + ".getCoinCodeBalance";
        for (int j = 0; j < 3; j++) {
            try {

                String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
                BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName, ContextBeanUtils.revertBlockChainPathCoinCode(beanName));
                BaseChainModel baseModel = getBaseModel();
                String reqUrl = baseBlockChainPath.getBalance();
                String reqParam = "";
                if (baseBlockChainPath instanceof GooCoinBlockChainPath) { // GooCoin 特殊处理
                    balance = "0";
                } else if (baseBlockChainPath instanceof USDTBlockChainPath || baseBlockChainPath instanceof UNPBlockChainPath
                        || baseBlockChainPath instanceof ETHBlockChainPath || baseBlockChainPath instanceof HLPBlockChainPath
                        || baseBlockChainPath instanceof DDAMBlockChainPath || baseBlockChainPath instanceof IOTXBlockChainPath
                        || baseBlockChainPath instanceof XEMBlockChainPath || baseBlockChainPath instanceof TRXBlockChainPath
                        || baseBlockChainPath instanceof ONTBlockChainPath || baseBlockChainPath instanceof HPBBlockChainPath
                        || baseBlockChainPath instanceof ELABlockChainPath || baseBlockChainPath instanceof ETPBlockChainPath
                        || baseBlockChainPath instanceof XQRBlockChainPath || baseBlockChainPath instanceof BNBBlockChainPath
                        || baseBlockChainPath instanceof PCXBlockChainPath || baseBlockChainPath instanceof ACTNBlockChainPath
                        || baseBlockChainPath instanceof XMRBlockChainPath || baseBlockChainPath instanceof EVTBlockChainPath
                        || baseBlockChainPath instanceof NASBlockChainPath || baseBlockChainPath instanceof CRUBlockChainPath
                        || baseBlockChainPath instanceof LIBRABlockChainPath || baseBlockChainPath instanceof NULSBlockChainPath
                        || baseBlockChainPath instanceof VDSBlockChainPath || baseBlockChainPath instanceof DAPSBlockChainPath
                        || baseBlockChainPath instanceof EOSBlockChainPath || baseBlockChainPath instanceof BOSBlockChainPath
                        || baseBlockChainPath instanceof VEXBlockChainPath || baseBlockChainPath instanceof YOYOBlockChainPath
                        || baseBlockChainPath instanceof BTOBlockChainPath || baseBlockChainPath instanceof XRPBlockChainPath
                        || baseBlockChainPath instanceof GATBlockChainPath || baseBlockChainPath instanceof GPBBlockChainPath
                        || baseBlockChainPath instanceof SOLBlockChainPath || baseBlockChainPath instanceof XTZBlockChainPath
                        || baseBlockChainPath instanceof ALGOBlockChainPath || baseBlockChainPath instanceof NDAUBlockChainPath
                        || baseBlockChainPath instanceof NVTNERVEBlockChainPath ||baseBlockChainPath instanceof NKNBlockChainPath
                        || baseBlockChainPath instanceof DBCBlockChainPath || baseBlockChainPath instanceof BXRBlockChainPath
                        || baseBlockChainPath instanceof SUIBlockChainPath || baseBlockChainPath instanceof HVHBlockChainPath
                        || baseBlockChainPath instanceof BLOCXBlockChainPath || baseBlockChainPath instanceof AELFBlockChainPath
                        || baseBlockChainPath instanceof TONBlockChainPath || baseBlockChainPath instanceof KASPABlockChainPath
                        || baseBlockChainPath instanceof APTBlockChainPath || baseBlockChainPath instanceof VAULTABlockChainPath
                ) {
                    // 构造请求数据
                    CoinBalanceModel model = new CoinBalanceModel(baseModel, addr); // address、account、
                    if (baseBlockChainPath instanceof ETHBlockChainPath
                            || baseBlockChainPath instanceof NULSBlockChainPath
                            || baseBlockChainPath instanceof ALGOBlockChainPath
                            || baseBlockChainPath instanceof XRPBlockChainPath
                            || baseBlockChainPath instanceof SOLBlockChainPath
                            || baseBlockChainPath instanceof TRXBlockChainPath
                            || baseBlockChainPath instanceof SUIBlockChainPath
                            || baseBlockChainPath instanceof TONBlockChainPath) {

                        //SOL代币特殊处理
                        if (CoinListUtils.getSol20TokenList().contains(coinCode) && !coinCode.equals("SOL")) {
                            BaseWalletPO walletEntity = ServiceUtilMS.getManagerUtils().getBaseWalletMapper().selectByCoinCode(coinCode);
                            if (!ObjectUtils.isEmpty(walletEntity) && addr.equals(walletEntity.getBridgersAddress())) {
                                addr = DataUtils.getConfig(Constants.SOL_BRIDGE_ADDRESS);
                            }
                        }

                        TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
                        model = new CoinBalanceModel(baseModel, addr, contractModel);
                    }
                    reqParam = JSON.toJSONString(model);
                } else if (baseBlockChainPath instanceof BTCBlockChainPath) {
                    // 判断查询的是账户还是地址
                    BtcBalanceAccountModel model = new BtcBalanceAccountModel(baseModel, "swap_wallet_legacy" ,addr);
                    BTCBlockChainPath btcBlockChainPath = (BTCBlockChainPath) baseBlockChainPath;
                    reqUrl = btcBlockChainPath.getGetBalanceOffline();
                    reqParam = JSONObject.toJSONString(model);
                } else if (baseBlockChainPath instanceof MOBIBlockChainPath) {
                    // 构造请求数据
                    MobiusBalanceModel model = new MobiusBalanceModel(baseModel, addr);
                    model.setCurrency(coinCode);
                    // 转换币的币种
                    MOBIBlockChainPath mobiBlockChainPath = (MOBIBlockChainPath) baseBlockChainPath;
                    reqUrl = mobiBlockChainPath.getBalancebyaccountid();
                    reqParam = JSON.toJSONString(model);
                } else {
                    throw new Exception("Can't know this coin type-->" + coinCode);
                }

                if (org.apache.commons.lang3.StringUtils.isEmpty(balance)) {

                    String respMessage = HttpUtil.post(reqUrl, reqParam);
                    // 解析数据
                    JSONObject object = JSON.parseObject(respMessage);
                    if (Constants.RESCODE_SUCCESS.equals(object.getString(Constants.RESCODE))) {
                        balance = object.getString(Constants.RESDATA);
                        if (balance.startsWith(Constants.AMOUNT_0E)) {
                            balance = "0";
                        }
                    } else {
                        log.error(method + " ,Response Msg{}:" + respMessage + ",reqMsg{}:" + reqParam);
                    }
                }
            } catch (Exception e) {
                log.error(method + "coinCode:{}, addressOrAccountId:{}, Exception:{}", coinCode, addr, e);
                Thread.sleep(2000);
            }

        }

        return balance;
    }

    public static String getTransaction(String coinCode, String trxId) throws InterruptedException {
        String result = "";
        String method = baseMethod + ".getTransaction";
        try {
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName, ContextBeanUtils.revertBlockChainPathCoinCode(beanName));
            BaseChainModel baseModel = getBaseModel();
            String reqUrl = baseBlockChainPath.getTx();
            String reqParam = "";
            if (baseBlockChainPath instanceof ETHBlockChainPath) {
                // 构造请求数据
                EthTransactionModel model = new EthTransactionModel(baseModel, trxId);
                reqParam = JSON.toJSONString(model);
            } else {
                throw new Exception("Can't know this coin type-->" + coinCode);
            }
            String respMessage = HttpUtil.post(reqUrl, reqParam);
            // 解析数据
            JSONObject object = JSON.parseObject(respMessage);
            if (Constants.RESCODE_SUCCESS.equals(object.getString(Constants.RESCODE))) {
                result = object.getString(Constants.RESDATA);
            } else {
                log.error(method + " ,Response Msg{}:" + respMessage + ",reqMsg{}:" + reqParam);
            }
        } catch (Exception e) {
            log.error(method + "coinCode:{}, trxId:{}, Exception:{}", coinCode, trxId, e);
        }
        return result;
    }

    public static String getTransactionReceipt(String coinCode, String trxId) throws InterruptedException {
        String result = "";
        String method = baseMethod + ".getTransactionReceipt";
        try {
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName, ContextBeanUtils.revertBlockChainPathCoinCode(beanName));
            BaseChainModel baseModel = getBaseModel();
            String reqUrl = baseBlockChainPath.getDomain() + "/" + baseBlockChainPath.getPrefix() + "/getTransactionReceipt";
            String reqParam = "";
            if (baseBlockChainPath instanceof ETHBlockChainPath) {
                // 构造请求数据
                EthTransactionModel model = new EthTransactionModel(baseModel, trxId);
                reqParam = JSON.toJSONString(model);
            } else {
                throw new Exception("Can't know this coin type-->" + coinCode);
            }
            String respMessage = HttpUtil.post(reqUrl, reqParam);
            // 解析数据
            JSONObject object = JSON.parseObject(respMessage);
            if (Constants.RESCODE_SUCCESS.equals(object.getString(Constants.RESCODE))) {
                result = object.getString(Constants.RESDATA);
            } else {
                log.error(method + " ,Response Msg{}:" + respMessage + ",reqMsg{}:" + reqParam);
            }
        } catch (Exception e) {
            log.error(method + "coinCode:{}, trxId:{}, Exception:{}", coinCode, trxId, e);
        }
        return result;
    }

    /**
     * 获取hash详情
     * 每个链的API相关需要实现 ApiConverterInterface
     * */
    public static String getTransactionInfo(String coinCode, String trxId) {
        String transaction = "";
        String method = baseMethod + ".getTransactionInfo";
        try {
            ApiConverterInterface transactionInterface = SpringContextUtil.getApiConverterBean(coinCode);
            if (transactionInterface == null) {
                log.info("transactionInterface is null. coinCode: {}", Constants.COIN_CODE_SOL);
                return "";
            }

            transaction = transactionInterface.getTransactionById(trxId);
            if (StringUtils.isEmpty(transaction)) {
                transaction = transactionInterface.getTransactionById(trxId);
                if (StringUtils.isEmpty(transaction)) {
                    transaction = transactionInterface.getTransactionById(trxId);
                }
            }
        } catch (Exception e) {
            log.error(method + "coinCode:{}, trxId:{}, Exception:{}", coinCode, trxId, e);
        }
        return transaction;
    }

    public static String getBlockByHeight(String coinCode, String height) throws InterruptedException {
        String result = "";
        String method = baseMethod + ".getBlockByHeight";
        try {
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName, ContextBeanUtils.revertBlockChainPathCoinCode(beanName));
            BaseChainModel baseModel = getBaseModel();
            String reqUrl = baseBlockChainPath.getDomain() + "/" + baseBlockChainPath.getPrefix() + "/getBlock";
            String reqParam = "";
            if (baseBlockChainPath instanceof ETHBlockChainPath) {
                // 构造请求数据
                EthBlockModel model = new EthBlockModel(baseModel, height);
                reqParam = JSON.toJSONString(model);
            } else {
                throw new Exception("Can't know this coin type-->" + coinCode);
            }
            String respMessage = HttpUtil.post(reqUrl, reqParam);
            // 解析数据
            JSONObject object = JSON.parseObject(respMessage);
            if (Constants.RESCODE_SUCCESS.equals(object.getString(Constants.RESCODE))) {
                result = object.getString(Constants.RESDATA);
            } else {
                log.error(method + " ,Response Msg{}:" + respMessage + ",reqMsg{}:" + reqParam);
            }
        } catch (Exception e) {
            log.error(method + "coinCode:{}, height:{}, Exception:{}", coinCode, height, e);
        }
        return result;
    }

    /**
     * 基本模型
     *
     * @return
     */
    public static BaseChainModel getBaseModel() throws NoSuchAlgorithmException {
        String timeStamp = new Date().getTime() + "";
        String serialNo = ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainChannelNo() + timeStamp;
        // 生成sign
        String sign = SignatureUtil.getMD5Str(serialNo +  ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainPrivateKey());
        return new BaseChainModel(serialNo, timeStamp,  ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainChannelNo(), sign);
    }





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
        }else if(coinName.equals(Constants.COIN_CODE_USDTERC)){
            coinName = "USDTERC";
        }else if(coinName.equals(Constants.COIN_CODE_999)){
            coinName = "A999";
        }else if(coinName.equals(Constants.COIN_CODE_USDT_EOS)){
            coinName = "USDTEOS";
        }else if(coinName.equals(Constants.COIN_CODE_A_VAULTA)){
            coinName = "VAULTA";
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
        }
        String str = coinName.substring(0,1).toUpperCase() + coinName.substring(1).toLowerCase();
        return str;
    }


    /**
     * 获取确认区块数
     * @return
     */
    public static int getCoinCodeConfirmNum(String coinCode, String txId) {
        int blockNum = -1;
        String method = baseMethod + ".getCoinCodeConfirmNum";
        try {
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
            if (baseBlockChainPath instanceof XMRBlockChainPath || baseBlockChainPath instanceof VETBlockChainPath
                    || baseBlockChainPath instanceof LIBRABlockChainPath) {
                blockNum = 1;
                return blockNum;
            }

            if (baseBlockChainPath instanceof MOBIBlockChainPath) {
                // MOBI没有区块确认的数量,查询交易所在高度进行处理
                MOBIBlockChainPath mobiBlockChainPath = (MOBIBlockChainPath) baseBlockChainPath;
                MobiusQueryBlockModel model = new MobiusQueryBlockModel();
                BeanUtils.copyProperties(getBaseModel(), model);
                model.setTrxId(txId);
                String reqUrl = mobiBlockChainPath.getTransaction();
                String reqParam = JSONObject.toJSONString(model);
                log.info(method + " " + coinCode + " Request is " + reqParam);
                String respMessage = HttpUtil.post(reqUrl, reqParam, 30000);
                JSONObject respObj = JSONObject.parseObject(respMessage);
                log.info(method + " " + coinCode + " Response is " + respMessage);
                // 构造返回信息
                JSONObject returnMsg = new JSONObject();
                if (Constants.RESCODE_SUCCESS.equals(respObj.getString(Constants.RESCODE))) {
                    returnMsg.put(Constants.RESCODE, Constants.RESCODE_SUCCESS);
                    String data = JSONObject.parseObject(respObj.getString(Constants.RESDATA)).getString("ledger");
                    blockNum = Integer.valueOf(data);
                }
                return blockNum;
            }

            String reqUrl = baseBlockChainPath.getConfirm();
            PcxQueryConfirmModel model = new PcxQueryConfirmModel(getBaseModel(), txId);
            String reqParam = JSONObject.toJSONString(model);
            log.info(method + " reqUrl:{}, reqParam:{}", reqUrl, reqParam);
            String respMessage = HttpUtil.post(reqUrl, reqParam, 30000);
            log.info(method + " reqUrl:{}, respMessage:{}", reqUrl, respMessage);

            // 解析响应
            JSONObject object = JSONObject.parseObject(respMessage);
            if (Constants.RESCODE_SUCCESS.equals(object.getString(Constants.RESCODE))) {
                //hlp单独判断
                if(baseBlockChainPath instanceof HLPBlockChainPath || baseBlockChainPath instanceof XEMBlockChainPath
                        || baseBlockChainPath instanceof HPBBlockChainPath || baseBlockChainPath instanceof ELABlockChainPath
                        || baseBlockChainPath instanceof ETPBlockChainPath || baseBlockChainPath instanceof XQRBlockChainPath
                        || baseBlockChainPath instanceof BNBBlockChainPath || baseBlockChainPath instanceof ACTNBlockChainPath
                        || baseBlockChainPath instanceof VDSBlockChainPath || baseBlockChainPath instanceof XMRBlockChainPath
                        || baseBlockChainPath instanceof EVTBlockChainPath || baseBlockChainPath instanceof NASBlockChainPath
                        || baseBlockChainPath instanceof DDAMBlockChainPath
                        || baseBlockChainPath instanceof IOTXBlockChainPath
                ){
                    // 更新状态
                    if (!org.apache.commons.lang3.StringUtils.isEmpty(object.getString(Constants.RESDATA))) {
                        blockNum = 1;
                    }
                } else if(baseBlockChainPath instanceof TRXBlockChainPath) {
                    // 更新状态
                    String data = object.getString(Constants.RESDATA);
                    JSONObject json = JSONObject.parseObject(data);
                    JSONObject jsonObject = json.getJSONArray("ret").getJSONObject(0);
                    String contractRet = jsonObject.getString("contractRet");
                    if(contractRet.equals(Constants.SUCCESS)){
                        blockNum = 1;
                    }
                } else if(baseBlockChainPath instanceof ONTBlockChainPath) {
                    // 更新状态
                    if(!org.springframework.util.StringUtils.isEmpty(object.getString(Constants.RESDATA))){
                        String data = object.getString(Constants.RESDATA);
                        JSONObject json = JSONObject.parseObject(data);
                        String state = json.getString("State");
                        if (state.equals("1")){
                            blockNum = 1;
                        }
                    }
                } else {
                    if (!org.apache.commons.lang3.StringUtils.isEmpty(object.getString(Constants.RESDATA))) {
                        blockNum = object.getInteger(Constants.RESDATA); // 区块确认数量
                    }
                }
            }
        } catch (Exception e) {
            log.error(method + " Exception:" ,e);
        }
        return blockNum;
    }


    /**
     * 根据地址发币
     *
     * @param addressOrAcctId 发币地址或者账户
     * @param label 标签
     * @param targetAddr 目标地址
     * @param amount 数量
     * @return 返回交易信息
     * @throws Exception
     */
    public static String sendCoinByAddress(String coinCode, String addressOrAcctId, String label, String targetAddr, String amount, String isAllTransfer)
            throws Exception {
        String method = "BlockChainUtils.sendCoinByAddress";
        String reqParam = "";
        String respMsg = "";
        // 获取基本发送模板
        BaseChainModel chainModel = getBaseModel();
        // ERC20token币种
        List<String> evmTokenList = CoinListUtils.getEvmTokenList();
        List<String> eosList = CoinListUtils.getEosSeriesCode();
        List<String> vaultaList = CoinListUtils.getVaultaSeriesCode();
        List<String> btoList = CoinListUtils.getBtoSeriesCode();
        List<String> xmrList = CoinListUtils.getXmrSeriesCode();
        List<String> xdcList = CoinListUtils.getXdc20TokenList();
        List<String> suiList = CoinListUtils.getSui20TokenList();

        List<String> stellarList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getStellarSeriesCode();
        List<String> hlpList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getHlpSeriesCode();
        List<String> ddamList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getDdamSeriesCode();
        List<String> iotxList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getIotxSeriesCode();
        List<String> trxList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getTrxSeriesCode();
        List<String> ontList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getOntSeriesCode();
        List<String> xemList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getXemSeriesCode();
        List<String> hpbList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getHpbSeriesCode();
        List<String> elaList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getElaSeriesCode();
        List<String> etpList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getEtpSeriesCode();
        List<String> xqrList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getXqrSeriesCode();
        List<String> bnbList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getBnbSeriesCode();
        List<String> actnList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getActnSeriesCode();
        List<String> vdsList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getVdsSeriesCode();
        List<String> evtList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getEvtSeriesCode();
        List<String> nasList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNasSeriesCode();
        List<String> libraList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getLibraSeriesCode();
        List<String> nulsList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNulsSeriesCode();
        List<String> nvtNerveList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNvtNerveSeriesCode();
        List<String> solList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getSolSeriesCode();
        List<String> algoList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getAlgoSeriesCode();
        List<String> xtzList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getXtzSeriesCode();
        List<String> dapsList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getDapsSeriesCode();
        List<String> xrpList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getXrpSeriesCode();
        List<String> pcxList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getPcxSeriesCode();
        List<String> cruList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getCruSeriesCode();
        List<String> bosList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getBosSeriesCode();
        List<String> vexList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getVexSeriesCode();
        List<String> yoyoList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getYoyoSeriesCode();
        List<String> gpbList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getGpbSeriesCode();
        List<String>  nknList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getNknSeriesCode();
        List<String> dbcList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getDbcSeriesCode();
        List<String> bxrList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getBxrSeriesCode();
        List<String> hvhList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getHvhSeriesCode();
        List<String> blocxList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getBlocxSeriesCode();
        List<String> aelfList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getAelfSeriesCode();
        List<String> tonList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getTonSeriesCode();
        List<String> kaspaList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getKaspaSeriesCode();
        List<String> aptList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getAptSeriesCode();
        // 根据币种获取发币url
        String reqUrl = getSendUrl(coinCode);
        log.info(method + " reqUrl:" + reqUrl);
        // 如果是erc20Token的币
        if (evmTokenList.contains(coinCode)
                || xdcList.contains(coinCode)
                || nulsList.contains(coinCode)
                || coinCode.equals(Constants.COIN_CODE_ETC)
                || coinCode.equals(Constants.COIN_CODE_VET) || coinCode.equals(Constants.COIN_CODE_MOAC)
                || solList.contains(coinCode)
                || xtzList.contains(coinCode)
                || algoList.contains(coinCode)
                || trxList.contains(coinCode)

        ) {

            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            if (coinCode.equals(Constants.COIN_CODE_SOL) && DataUtils.getConfig(Constants.SOL_BRIDGE_ADDRESS).equals(addressOrAcctId)){
                model.setContractAddress("So11111111111111111111111111111111111111112");
            }
            model.setIsAllTransfer(isAllTransfer);
            reqParam = JSONObject.toJSONString(model);

        } else if (coinCode.equals(Constants.COIN_CODE_USDT)) {
            // USDT
            BaseChainModel baseModel = BlockChainUtils.getBaseModel();
            UsdtSendCoinModel coinModel = new UsdtSendCoinModel();
            BeanUtils.copyProperties(baseModel, coinModel);
            // 附值
            coinModel.setSourceAddress(addressOrAcctId);
            coinModel.setAmount(amount);
            coinModel.setTargetAddress(targetAddr);
            reqParam = JSONObject.toJSONString(coinModel);
        } else if (coinCode.equals(Constants.COIN_CODE_BTC)) {
            List<BaseWalletPO> baseWalletPOS = ServiceUtilMS.getManagerUtils().getBaseWalletMapper().selectByAccountId(addressOrAcctId);
            if (!baseWalletPOS.isEmpty()) {
                // BTC系列
                BaseChainModel baseModel = BlockChainUtils.getBaseModel();
                BtcSendCoinModel coinModel = new BtcSendCoinModel();
                BeanUtils.copyProperties(baseModel, coinModel);
                // 附值
                coinModel.setWalletId(addressOrAcctId);

                coinModel.setAmount(amount);
                coinModel.setTargetAddress(targetAddr);
                reqParam = JSONObject.toJSONString(coinModel);
            } else {
                String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
                BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
                BTCBlockChainPath btcBlockChainPath = (BTCBlockChainPath) baseBlockChainPath;
                reqUrl = btcBlockChainPath.getSendByPKMemo();
                String fee = ServiceUtilMS.getManagerUtils().getRedisUtil().get(Constants.BTC_SEND_COIN_FEE);
                BtcSendCoinOfflineModel model = new BtcSendCoinOfflineModel(getBaseModel(), addressOrAcctId, amount, targetAddr,label,fee,"prod","", "swap_wallet_legacy");
                reqParam = JSONObject.toJSONString(model);
            }// 请求参数
        } else if (coinCode.equals(Constants.COIN_CODE_DOGE)) {
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
            BTCBlockChainPath btcBlockChainPath = (BTCBlockChainPath) baseBlockChainPath;
            reqUrl = btcBlockChainPath.getSendByPKMemo();
            BtcSendCoinOfflineModel model = new BtcSendCoinOfflineModel(getBaseModel(), addressOrAcctId, amount, targetAddr,label,"","prod","", "swap_wallet_legacy");
            reqParam = JSONObject.toJSONString(model); // 请求参数
        } else if (stellarList.contains(coinCode)) {
            Map<String, String> maps = AccountUtils.getStellarAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memoType = Constants.STELLAR_MEMO_TYPE_none;
            String memo = maps.get("memo");
            if (!org.apache.commons.lang3.StringUtils.isEmpty(memo)) {
                if(coinCode.equals(Constants.COIN_CODE_MOBI)){
                    memoType = Constants.STELLAR_MEMO_TYPE_id;
                } else {
                    memoType = Constants.STELLAR_MEMO_TYPE_text;
                }
            }
            MobiusSendCoinModel sendCoinModel =
                    new MobiusSendCoinModel(getBaseModel(), addressOrAcctId, targetAddr, amount, label, coinCode, memoType, memo);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        } else if (eosList.contains(coinCode)) {    // EOS系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_4);
            EosSendModel sendCoinModel = new EosSendModel(getBaseModel(), addressOrAcctId, targetAddr.toLowerCase(), amount, memo);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }  else if (vaultaList.contains(coinCode)) {    // EOS系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_4);
            VaultaSendModel sendCoinModel = new VaultaSendModel(getBaseModel(), addressOrAcctId, targetAddr.toLowerCase(), amount, memo);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }  else if (tonList.contains(coinCode)) {    // TON系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            TonSendModel sendCoinModel = new TonSendModel(getBaseModel(), addressOrAcctId, targetAddr, amount, memo, contractModel);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        } else if (hlpList.contains(coinCode)) {    // HLP系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        } else if (ddamList.contains(coinCode) || iotxList.contains(coinCode)) {    // DDAM、IOTX系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);
        }else if (xemList.contains(coinCode)) {    // XEM系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (ontList.contains(coinCode)) {    // ONT系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        } else if (coinCode.equals(Constants.COIN_CODE_GAT)) {    // gat系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_4);
            GatSendModel sendCoinModel = new GatSendModel(getBaseModel(), addressOrAcctId, label, targetAddr, amount, memo);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (etpList.contains(coinCode)) {    // ETP系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            String drawAccountId = AccountUtils.getDrawAccountId("ETP");
            jsonObject.put("walletId", drawAccountId);
            reqParam = JSONObject.toJSONString(jsonObject);
        }else if (bnbList.contains(coinCode)) {    // BNB系列,发币时增加memo参数 add by zhaomk 2019-07-16

            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            jsonObject.put("memo", memo);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (actnList.contains(coinCode) || vdsList.contains(coinCode)
                || xqrList.contains(coinCode)
                || elaList.contains(coinCode) || hpbList.contains(coinCode) ) {    // ACTN系列

            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        } else if (btoList.contains(coinCode)) {    // BTO系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            BtoSendModel sendCoinModel = new BtoSendModel(getBaseModel(), addressOrAcctId, targetAddr.toLowerCase(), amount, memo);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (xmrList.contains(coinCode)) {    // XMR系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (evtList.contains(coinCode)) {    // EVT系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (nasList.contains(coinCode)) {    // NAS系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (libraList.contains(coinCode)) {    // LIBRA系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("address", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (nvtNerveList.contains(coinCode)) {    // NVT(NERVE)系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (dapsList.contains(coinCode)) {    // DAPS系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (xrpList.contains(coinCode)) {    // XRP系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            XrpSendModel sendCoinModel = new XrpSendModel(getBaseModel(), addressOrAcctId, targetAddr, amount, memo,
                    contractModel);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (pcxList.contains(coinCode)) {    // XRP系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            PcxSendModel sendCoinModel = new PcxSendModel(getBaseModel(), addressOrAcctId, label, targetAddr, amount, memo);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (cruList.contains(coinCode)) {    // CRU系列
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CruSendModel sendCoinModel = new CruSendModel(getBaseModel(), addressOrAcctId, label, targetAddr, amount);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (dbcList.contains(coinCode)) {    // DBC系列
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            DbcSendModel sendCoinModel = new DbcSendModel(getBaseModel(), addressOrAcctId, label, targetAddr, amount);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (suiList.contains(coinCode)) {    // SUI系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (bxrList.contains(coinCode)) {    // BXR系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (hvhList.contains(coinCode)) {    // HVH系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (blocxList.contains(coinCode)) {    // BLOCX系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (aelfList.contains(coinCode)) {    // AELF系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (kaspaList.contains(coinCode)) {    // KASPA系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (aptList.contains(coinCode)) {    // APT系列
            TokenContractModel contractModel = CoinListUtils.getTokenContract(coinCode);
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CoinSendModel model = new CoinSendModel(chainModel, addressOrAcctId, targetAddr, amount, label, contractModel);
            reqParam = JSONObject.toJSONString(model);
        }else if (nknList.contains(coinCode)) {    // NKN系列
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            CruSendModel sendCoinModel = new CruSendModel(getBaseModel(), addressOrAcctId, label, targetAddr, amount);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (gpbList.contains(coinCode)) {    // GPB系列
            JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(chainModel));
            jsonObject.put("sourceAddress", addressOrAcctId);
            jsonObject.put("label", label);
            jsonObject.put("targetAddress", targetAddr);
            jsonObject.put("amount", amount);
            reqParam = JSONObject.toJSONString(jsonObject);

        }else if (bosList.contains(coinCode)) {    // BOS系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_4);
            BosSendModel sendCoinModel = new BosSendModel(getBaseModel(), addressOrAcctId, targetAddr.toLowerCase(), amount, memo);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (vexList.contains(coinCode)) {    // VEX系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_4);
            VexSendModel sendCoinModel = new VexSendModel(getBaseModel(), addressOrAcctId, targetAddr.toLowerCase(), amount, memo, label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else if (yoyoList.contains(coinCode)) {    // BOS系列
            Map<String, String> maps = AccountUtils.getCommonAddrMemo(targetAddr);
            targetAddr = maps.get("address");
            String memo = maps.get("memo");
            amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_6);
            YoyoSendModel sendCoinModel = new YoyoSendModel(getBaseModel(), addressOrAcctId, targetAddr.toLowerCase(), amount, memo);
            sendCoinModel.setLabel(label);
            reqParam = JSONObject.toJSONString(sendCoinModel);
        }else {
            // BTC系列
            BaseChainModel baseModel = BlockChainUtils.getBaseModel();
            BtcSendCoinModel coinModel = new BtcSendCoinModel();
            BeanUtils.copyProperties(baseModel, coinModel);
            // 附值
            coinModel.setWalletId(addressOrAcctId);
            if(coinCode.equals(Constants.COIN_CODE_CNET) || coinCode.equals(Constants.COIN_CODE_CK_USD)){
                amount = NumberValidationUtils.cutByPoint(amount, Constants.SYS_DECIMAL_NUMBER_4);
            }
            if ((coinCode.equals(Constants.COIN_CODE_DOGE) || coinCode.equals(Constants.COIN_CODE_LTC)) && label.equals("123456")) {
                String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
                DOGEBlockChainPath baseBlockChainPath = (DOGEBlockChainPath) SpringContextUtil.getBean(beanName);
                reqUrl = baseBlockChainPath.getSendByPKMemo();
            }
            coinModel.setAmount(amount);
            coinModel.setTargetAddress(targetAddr);
            String offlineSignatureCode = ServiceUtilMS.getManagerUtils().getApplicationUtils().getOfflineSignatureCode();
            //判断是否为离线签名的币种
            if(offlineSignatureCode.contains(coinCode)){
                coinModel.setLabel(label);
                coinModel.setSourceAddress(addressOrAcctId);
            }
            reqParam = JSONObject.toJSONString(coinModel);

//            String config = DataUtils.getConfig(Constants.USER_SWAP_ACCOUNT_DIFFERENT_DEPOSIT_COIN);
//            if (!StringUtils.isEmpty(config)) {
//                List<String> btcList = new ArrayList<>(Arrays.asList(config.split(",")));
//                if (btcList.contains(coinCode)) {
//                    JSONObject object = JSONObject.parseObject(reqParam);
//                    object.put("account", "swap_wallet_legacy");
//                    reqParam = JSONObject.toJSONString(object);
//                }
//            }
        }
        log.info(method + " reqUrl:" + reqUrl + ", reqParam is:" + reqParam);
        respMsg = HttpUtil.post(reqUrl, reqParam, 300000);
        log.info(method + " reqUrl:" + reqUrl + ", respMsg is:" + respMsg);
        return respMsg;
    }


    /**
     * 根据币种获取发币URL
     *
     * @param coinCode 币种
     * @return
     */
    public static String getSendUrl(String coinCode) throws Exception {
        String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
        BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);

        String reqUrl = baseBlockChainPath.getSend();
        return reqUrl;
    }

    public static void createPLarformAddress(String coinCode){
        String method = "createPLarformAddress";
        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_PLATFORM_ADDRESS_SPARE + coinCode,
                0,
                30)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }
        try {
            PlatformAddressMapper mapper = ServiceUtilMS.getManagerUtils().getPlatformAddressMapper();
            PlatformAddressSpareMapper spareMapper = ServiceUtilMS.getManagerUtils().getPlatformAddressSpareMapper();
            PlatformAddressSpareExtPO po = new PlatformAddressSpareExtPO();
            PlatformAddressExtPO platFormExtPo = new PlatformAddressExtPO();
            List<PlatformAddressPO> list = new ArrayList<>();
            String noAddChain = DataUtils.getConfig(Constants.NO_ADD_ADDRESS_CHAIN);
            List<String> noAddChainList = Arrays.asList(noAddChain.split(","));
            CoinListPO coinListPO = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectByCoinCode(coinCode);
            if (!StringUtils.isEmpty(coinCode) && !noAddChainList.contains(coinListPO.getMainNetwork())  &&
                    (CoinListUtils.getEvmTokenList().contains(coinCode) || Constants.COIN_CODE_BTC.equals(coinCode)
                            || Constants.COIN_CODE_DOGE.equals(coinCode) || CoinListUtils.getTrx20TokenList().contains(coinCode))){
                if(CoinListUtils.getEvmTokenList().contains(coinCode)){
                    po.setCoinSeries("ETH");
                }else if(CoinListUtils.getTrx20TokenList().contains(coinCode)){
                    po.setCoinSeries("TRX");
                }else if(Constants.COIN_CODE_BTC.equals(coinCode)){
                    po.setCoinSeries("BTC");
                }else if(Constants.COIN_CODE_DOGE.equals(coinCode)){
                    po.setCoinSeries("DOGE");
                }else {
                    return;
                }

                po.setOrderBy("id ASC");
                po.setIsUsed(Constants.FLAG_Y);
                List<PlatformAddressSparePO> spareList = spareMapper.selectByList(po);

                platFormExtPo.setCoinCode(coinCode);
                platFormExtPo.setIsUsed(Constants.FLAG_Y);
                List<PlatformAddressPO> platFormExtPoList =  mapper.selectByParams(platFormExtPo);


                for (PlatformAddressSparePO sparePO: spareList ){
                    boolean  flag = false;
                    for (PlatformAddressPO platformAddressPO : platFormExtPoList){
                        if (platformAddressPO.getAddress().equalsIgnoreCase(sparePO.getAddress())){
                            flag = true;
                            break;
                        }
                    }
                    if (!flag){
                        PlatformAddressPO platFormPo = new PlatformAddressPO();
                        platFormPo.setAddress(sparePO.getAddress());
                        platFormPo.setLabel(sparePO.getLabel());
                        platFormPo.setCoinCode(coinCode);
                        platFormPo.setBalance("0");
                        platFormPo.setIsAvail("Y");
                        platFormPo.setCreateTime(new Date());
                        platFormPo.setUpdateTime(new Date());
                        platFormPo.setIsUsed(Constants.FLAG_Y);
                        list.add(platFormPo);
                    }
                    if (list.size() == 200) {
                        mapper.insertBatch(list);
                        break;
                    }
                }
            }
        }catch (Exception e){
            log.error("BlockchainUtils.createPLarformAddress has error ", e);
        }

    }

    public static String getHashByOrderId(String orderId) {
        String result = "";
        String method = baseMethod + ".getHashByOrderId";
        try {
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName("ETH");
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
            BaseChainModel baseModel = getBaseModel();
            String reqParam = "";
            if (baseBlockChainPath instanceof ETHBlockChainPath) {
                // 构造请求数据
                GetTransactionModel model = new GetTransactionModel(baseModel, orderId);
                reqParam = JSON.toJSONString(model);
            } else {
                return result;
            }
            String reqUrl = baseBlockChainPath.getDomain() + "/" + baseBlockChainPath.getPrefix() + "/getHashByOrderId";

            String respMessage = HttpUtil.post(reqUrl, reqParam);
            log.info(method + " ,reqUrl{}:" + reqUrl + ",reqParam{}:" + reqParam);
            // 解析数据
            JSONObject object = JSONObject.parseObject(respMessage);
            if (Constants.RESCODE_SUCCESS.equals(object.getString(Constants.RESCODE))) {
                result = object.getString(Constants.RESDATA);
            } else {
                log.error(method + " ,Response Msg{}:" + respMessage + ",reqMsg{}:" + reqParam);
            }
        } catch (Exception e) {
            log.error(method + " orderId:{}, Exception:{}", orderId, e);
        }
        return result;
    }

    public static String getAddressCode(String coinCode, String address) throws Exception {
        String method = baseMethod + ".getAddressCode";
        String result = "";
        String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
        ETHBlockChainPath baseBlockChainPath = (ETHBlockChainPath) SpringContextUtil.getBean(beanName);
        String reqUrl = baseBlockChainPath.getAddressCode();
        EthAddressCodeModel model = new EthAddressCodeModel(getBaseModel(), address);
        String reqParam = JSONObject.toJSONString(model);
        String respMessage = HttpUtils.sendHttpPostStr(reqUrl, reqParam, Constants.HTTP_TYPE_JSON, 2000);
        JSONObject respObject = JSONObject.parseObject(respMessage);
        if (Constants.RESCODE_SUCCESS.equals(respObject.getString(Constants.RESCODE))) {
            result = respObject.getString(Constants.RESDATA);
        } else {
            log.error(method + " ERROR,respMessage:" + respMessage);
        }
        return result;
    }

}
