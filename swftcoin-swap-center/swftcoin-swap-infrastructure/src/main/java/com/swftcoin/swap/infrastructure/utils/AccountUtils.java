package com.swftcoin.swap.infrastructure.utils;

import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.infrastructure.blockchain.BaseAccountId;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.DrawAccount;
import com.swftcoin.infrastructure.blockchain.xrp.XRPBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class AccountUtils {

    // 处理memo地址
    public static Map<String, String> getStellarAddrMemo(String addressMemo) {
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


    // 处理eos地址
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

    /**
     * 获取BTC系列的AccountId
     * @param coinCode
     * @return
     */
    public static String getDrawAccountId(String coinCode) {
        String accountId = "";
        try {
            BaseAccountId baseAccountId = (BaseAccountId) SpringContextUtil.getBean("baseAccountId");
            String methodName = "get"+ContextBeanUtils.formatBaseAccountMethodName(coinCode)+"BaseAccountId";
            Class clazz = baseAccountId.getClass();
            Method runMethod = clazz.getMethod(methodName);
            accountId = (String) runMethod.invoke(baseAccountId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return accountId;
    }

    /**
     * 获取提币基本户地址
     *
     * @param coinCode
     * @return
     */
    public static Map<String, String> getDrawBaseAddr(String coinCode) {
        String method = "getDrawBaseAddr";
        Map<String, String> maps = new HashMap<String, String>();
        String baseAddr = "";
        String label = "";
        try {
            if (CoinListUtils.getEvmTokenList().contains(coinCode)
                    || AccountUtils.getSolSeriesCode().contains(coinCode)
                    || AccountUtils.getXtzSeriesCode().contains(coinCode)
                    || AccountUtils.getAlgoSeriesCode().contains(coinCode)
                    || AccountUtils.getXdcSeriesCode().contains(coinCode)
            ) {
                BaseWalletPO baseWallet = ServiceUtilMS.getManagerUtils().getBaseWalletMapper().selectByCoinCode( coinCode);
                baseAddr = baseWallet.getAddress();
                label = baseWallet.getLabel();
            } else {
                String beanName = ContextBeanUtils.formatBlockChainPathBeanName(coinCode);
                BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
                String drawAcctCode = coinCode;
                if (baseBlockChainPath instanceof XRPBlockChainPath) {
                    drawAcctCode = Constants.COIN_CODE_XRP;
                }
                String addressMethodName = "getDraw" + ContextBeanUtils.formatBaseAccountMethodName(coinCode) + "Address";
                String labelMethodName = "getDraw" + ContextBeanUtils.formatBaseAccountMethodName(coinCode) + "Label";

                DrawAccount drawAccount = (DrawAccount) SpringContextUtil.getBean("drawAccount");

                Class clazz = drawAccount.getClass();
                Method addressMethod = clazz.getMethod(addressMethodName);
                Method labelMethod = clazz.getMethod(labelMethodName);

                baseAddr = (String) addressMethod.invoke(drawAccount);
                label = (String) labelMethod.invoke(drawAccount);
            }

            maps.put("address", baseAddr);
            maps.put("label", label);
        } catch (Exception e) {
            log.error(method + " Exception:", e);
        }
        return maps;
    }

    /**
     * SOLANA系列
     *
     * @return
     */
    public static List<String> getSolSeriesCode() {
        return CoinListUtils.getSol20TokenList();
    }

    /**
     * XTZ系列
     *
     * @return
     */
    public static List<String> getXtzSeriesCode() {
        return CoinListUtils.getXtz20TokenList();
    }

    /**
     * SOLANA系列
     *
     * @return
     */
    public static List<String> getAlgoSeriesCode() {
        return CoinListUtils.getAlgoSeriesCode();
    }
    /**
     * XMR系列
     *
     * @return
     */
    public static List<String> getXmrSeriesCode() {
        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getXmrSeriesCode();
    }

    public static List<String> getDapsSeriesCode() {
        return ServiceUtilMS.getManagerUtils().getApplicationUtils().getDapsSeriesCode();
    }

    public static List<String> getXdcSeriesCode() {
        return CoinListUtils.getXdc20TokenList();
    }

}
