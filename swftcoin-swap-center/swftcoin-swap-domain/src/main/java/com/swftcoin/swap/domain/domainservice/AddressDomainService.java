package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.baseWallet.BaseWalletMapper;
import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressExtPO;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressPO;
import com.swftcoin.db.dao.contractPlatformAddressInfo.ContractPlatformAddressInfoExtPO;
import com.swftcoin.db.dao.contractPlatformAddressInfo.ContractPlatformAddressInfoPO;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletMapper;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressExtPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressMapper;
import com.swftcoin.db.dao.platformAddress.PlatformAddressPO;
import com.swftcoin.db.dao.platformExAddress.PlatformExAddressExtPO;
import com.swftcoin.db.dao.platformExAddress.PlatformExAddressMapper;
import com.swftcoin.db.dao.platformExAddress.PlatformExAddressPO;
import com.swftcoin.db.dao.platformExSubAcct.PlatformExSubAcctMapper;
import com.swftcoin.db.dao.platformExSubAcct.PlatformExSubAcctPO;
import com.swftcoin.db.dao.platformNonreusableAddress.PlatformNonreusableAddressExtPO;
import com.swftcoin.db.dao.platformNonreusableAddress.PlatformNonreusableAddressMapper;
import com.swftcoin.db.dao.platformNonreusableAddress.PlatformNonreusableAddressPO;
import com.swftcoin.infrastructure.blockchain.BaseAccountId;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.btc.BTCBlockChainPath;
import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.model.btc.BtcAddressModel;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.util.*;

@Slf4j
@Service
public class AddressDomainService {
    private static final String baseMethod = "AddressDomainService";

    private static final String REDIS_LOCK_ADDRESS = "lock:swftcoin_swap_center_address:";
    private static final String REDIS_LOCK_SWAP_TYPE = "lock:swftcoin_swap_center_swap_type:";
    private static final String REDIS_LOCK_CONTRACT = "lock:swftcoin_swap_center_swap_contract:";
    private static final String REDIS_LOCK_SAVE_EX_ADDRESS = "lock_save_ex_address_";


    @Autowired
    private ExchangeDomainService exchangeDomainService;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private PlatformNonreusableAddressMapper platformNonreusableAddressMapper;

    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private PlatformExAddressMapper platformExAddressMapper;

    @Autowired
    private PlatformAddressMapper platformAddressMapper;

    @Autowired
    private NftBaseWalletMapper nftBaseWalletMapper;

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private BaseWalletMapper baseWalletMapper;

    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private PlatformExSubAcctMapper platformExSubAcctMapper;

    /**
     * 选择复用地址
     * @return
     */
    public String choosePlatformAddr(OrderDO orderDO){
        String resultAddr = "";

        try {
            //判断是否可以走合约地址, 两套策略, 方案二或者方案三
            log.info("choosePlatformAddr.checkContractSupport begin orderId: {}", orderDO.getOrderId());
            if(checkContractSupport(orderDO)){
                orderDO.setDepositModel(OrderDO.DepositModelEnum.contract);
                if (CoinListUtils.getSol20TokenList().contains(orderDO.getDepositCoinCode().getCoinCode())) {
                    return "ZfctMHBkZNTqeYGE47ekxtydgXgpo9xKJCAasjaCLTU";
                } else {
                    return baseWalletMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode()).getBridgersAddress();
                }
            }
            log.info("choosePlatformAddr.checkContractSupport end orderId: {}", orderDO.getOrderId());

            //多合约模式
            String multiContractAddress = getMultiContractAddress(orderDO);
            if(!ObjectUtil.isEmpty(multiContractAddress)){
                orderDO.setDepositModel(OrderDO.DepositModelEnum.multi_contract);
                return multiContractAddress;
            }

            //子账号复用模式
            String subCexAddress = getSubCexAddress(orderDO);
            if(!ObjectUtil.isEmpty(subCexAddress)){
                orderDO.setDepositModel(OrderDO.DepositModelEnum.sub_cex);
                return subCexAddress;
            }


            //1、执行策略，查看走哪个方式的复用地址
            // 看兑换的币种，两个币种是否都在交易所
            log.info("choosePlatformAddr.checkExSupport begin orderId: {}", orderDO.getOrderId());
            CoinDO depoCode = orderDO.getDepositCoinCode();
            List<String> supportExList = exchangeDomainService.checkExSupport(orderDO);
            if (!CollectionUtils.isEmpty(supportExList)) {
                log.info("orderId:{}, supportExname:{}", orderDO.getOrderId(), JSON.toJSONString(supportExList));
                for (String exName : supportExList) {
                    orderDO.setExName(exName);
                    // 复用地址只用一次的交易所
                    List<String> nonreuseExList = exchangeDomainService.getPlatformNonReuseExNames();
                    if (nonreuseExList != null && nonreuseExList.contains(orderDO.getExName())) {
                        // 只用一次地址
                        resultAddr = getNonreusableAvailAddr(orderDO);
                    } else {
                        resultAddr = getAvailAddr(orderDO);
                    }
                    log.info("orderId:{}, resultAddr is:{}", orderDO.getOrderId() , resultAddr);
                    if (!StringUtils.isEmpty(resultAddr)) {
                        return resultAddr;
                    }
                }
            }
            log.info("choosePlatformAddr.checkExSupport end orderId: {}", orderDO.getOrderId());

            orderDO.setExName("");
            orderDO.setSwapType("");
            resultAddr =  chooseOwnPlatformAddr(depoCode, orderDO.getOrderId());
            orderDO.setDepositModel(OrderDO.DepositModelEnum.common);
        } catch (Exception e) {
            resultAddr = "";
            log.error("[AddressDomainService Exception], orderId:{}", orderDO.getOrderId(), e);
        }
        log.info("orderId:{}, resultAddr is:{}", orderDO.getOrderId() , resultAddr);
        return resultAddr;
    }

    private String getSubCexAddress(OrderDO orderDO) {
        log.info("getSubCexAddress begin orderId: {}", orderDO.getOrderId());

        try {
//            String tmpSourceFlag = DataUtils.getConfig(Constants.PLATFORM_SUB_CEX_TMP_SOURCEFLAG);
//            if(!ObjectUtil.isEmpty(tmpSourceFlag)){
//                List<String> list = Arrays.asList(tmpSourceFlag.split(","));
//                if(ObjectUtil.isEmpty(orderDO.getSourceFlag()) || !list.contains(orderDO.getSourceFlag())){
//                    return null;
//                }
//            }
            //检查总开关
            String exEnable = DataUtils.getConfig(RedisKeyContants.PLATFORM_SUB_CEX_ENABLE, managerUtils);
            if (ObjectUtil.isEmpty(exEnable) || !exEnable.equals(Constants.FLAG_Y)) {
                return null;
            }
            //获取支持的币种
            String platformSubCexCoins = DataUtils.getConfig(RedisKeyContants.PLATFORM_SUB_CEX_COINS, managerUtils);
            if (ObjectUtil.isEmpty(platformSubCexCoins)) {
                return null;
            }
            ArrayList<String> platformSubCexCoinList = new ArrayList<>(Arrays.asList(platformSubCexCoins.split(",")));
            if(!platformSubCexCoinList.contains(orderDO.getDepositCoinCode().getCoinCode())){
                return null;
            }

            //根据渠道判断额度, 没有没配置渠道,则跳过该校验
//            if(!ObjectUtil.isEmpty(orderDO.getSourceFlag())){
//                String config = DataUtils.getConfig(Constants.PLATFORM_SUB_CEX_THIRD_AMT_USDT + orderDO.getSourceFlag());
//                if(!ObjectUtil.isEmpty(config)){
//                    Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
//                    if(ObjectUtil.isEmpty(priceMap)){
//                        log.error("hgetAllCoinPrice hash error, continue SubCex model, orderId is {}", orderDO.getOrderId());
//                        return null;
//                    }
//
//                    String usdtAmt = CoinBalanceUtils.transferCoinBalance(priceMap, orderDO.getDepositCoinCode().getCoinCode(), Constants.COIN_CODE_USDT, orderDO.getDepositCoinAmt());
//                    //如果数量为空, 或者超过了渠道限制, 则不允许使用该模式
//                    if(ObjectUtil.isEmpty(usdtAmt) || NumberValidationUtils.compare(usdtAmt, config) > 0){
//                        log.info("The redemption quantity exceeds the maximum allowed, continue SubCex model, orderId is {}, convertUsdtAmt is {}, maxAmt is {}", orderDO.getOrderId(), usdtAmt, config);
//                        return null;
//                    }
//
//                }
//            }
            String sourceConfig = DataUtils.getConfig(Constants.PLATFORM_SUB_CEX_SOURCE);
            if (!StringUtils.isEmpty(sourceConfig) && sourceConfig.contains(orderDO.getSourceFlag())) {
                return null;
            }

                //根据币种额度判断是否走该模式
                String config = DataUtils.getConfig(Constants.PLATFORM_SUB_CEX_COIN_AMT_USDT);
                if(!ObjectUtil.isEmpty(config)){
                    JSONObject jsonObject = JSONObject.parseObject(config);

                    Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
                    if(ObjectUtil.isEmpty(priceMap)){
                        log.error("hgetAllCoinPrice hash error, continue SubCex model, orderId is {}", orderDO.getOrderId());
                        return null;
                    }
                    if(!ObjectUtil.isEmpty(jsonObject.getString(orderDO.getDepositCoinCode().getCoinCode()))){
                        String usdtAmt = CoinBalanceUtils.transferCoinBalance(priceMap, orderDO.getDepositCoinCode().getCoinCode(), Constants.COIN_CODE_USDT, orderDO.getDepositCoinAmt());
                        //如果数量为空, 或者超过了数量限制, 则不允许使用该模式
                        if(ObjectUtil.isEmpty(usdtAmt) || NumberValidationUtils.compare(usdtAmt, jsonObject.getString(orderDO.getDepositCoinCode().getCoinCode())) > 0){
                            log.info("The redemption quantity exceeds the maximum allowed, continue SubCex model, orderId is {}, convertUsdtAmt is {}, maxAmt is {}", orderDO.getOrderId(), usdtAmt, jsonObject.getString(orderDO.getDepositCoinCode().getCoinCode()));
                            return null;
                        }
                    }
                }

            List<PlatformExSubAcctPO> platformExSubAcctPOS = platformExSubAcctMapper.selectAvailList();
            if(CollectionUtils.isEmpty(platformExSubAcctPOS)){
                return null;
            }

            for (PlatformExSubAcctPO platformExSubAcctPO : platformExSubAcctPOS) {
                PlatformExAddressExtPO po = new PlatformExAddressExtPO();
                po.setExName(platformExSubAcctPO.getExName());
                po.setSwapType(platformExSubAcctPO.getSwapType());
                po.setCoinCode(orderDO.getDepositCoinCode().getCoinCode());
//                po.setIsAvail(Constants.FLAG_Y);
                List<PlatformExAddressPO> platformExAddressPOS = platformExAddressMapper.selectByParams(po);
                //只能有一条数据
                if(platformExAddressPOS.size() > 1){
                    continue;
                }

                //必须是 y
                if(platformExAddressPOS.size() == 1  && !platformExAddressPOS.get(0).getIsAvail().equalsIgnoreCase("Y")){
                    continue;
                }

                //校验币种是否都开启了充提
                if (!ExchangeUtils.getDepositState(platformExSubAcctPO.getExName(), orderDO.getDepositCoinCode().getCoinCode())) {
                    return null;
                }

                String address = null;
                if(CollectionUtils.isEmpty(platformExAddressPOS)){
                    //初始化地址
                    address = initSubCexAddress(platformExSubAcctPO, orderDO.getDepositCoinAmt(), orderDO.getDepositCoinCode().getCoinCode());
                    if(!ObjectUtil.isEmpty(address)){
                        //插入db
                        saveExAddress(platformExSubAcctPO, address, orderDO.getDepositCoinCode().getCoinCode());
                    }
                }else {
                    address = platformExAddressPOS.get(0).getAddress();
                }

                if(ObjectUtil.isEmpty(address)){
                    continue;
                }

                if (!RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + "_" +  orderDO.getDepositCoinCode().getCoinCode() + "-" + orderDO.getDepositCoinAmt() + "-" + address.toLowerCase()
                        ,
                        0,
                        300)) {

                    log.error("getSubCexAddress for address:{} or swapType:{} is empty. orderId is {}", address, platformExSubAcctPO.getSwapType(), orderDO.getOrderId());
                    continue;
                }

                //赋值更新时间,每次取最久没用的
                PlatformExSubAcctPO tmpPlatformExSubAcctPO = new PlatformExSubAcctPO();
                tmpPlatformExSubAcctPO.setId(platformExSubAcctPO.getId());
                tmpPlatformExSubAcctPO.setUpdateTime(new Date());
                platformExSubAcctMapper.updateByPrimaryKeySelective(tmpPlatformExSubAcctPO);

                //检查是否有在使用的订单
                if(isHasOrder(orderDO, address)){
                    continue;
                }

                log.info("getSubCexAddress end orderId: {}", orderDO.getOrderId());
                orderDO.setExName(platformExSubAcctPO.getExName());
                orderDO.setSwapType(platformExSubAcctPO.getSwapType());
                return address;
            }

        } catch (Exception e) {
            log.error("getSubCexAddress has error ", e);
        }
        log.info("getSubCexAddress end orderId: {}", orderDO.getOrderId());
        return null;
    }

    public boolean isHasOrder(OrderDO orderDO, String address) {
        CoinOrderExtPO coinOrderExtPo = new CoinOrderExtPO();
        coinOrderExtPo.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        coinOrderExtPo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        coinOrderExtPo.setPlatformAddr(address);
        List<String> detailStateListIn = new ArrayList<>();
        detailStateListIn.add(Constants.DETAIL_STATE_wait_deposit_send);
        detailStateListIn.add(Constants.DETAIL_STATE_wait_delay);
        detailStateListIn.add(Constants.DETAIL_STATE_ERROR);
        detailStateListIn.add(Constants.STATUS_wait_exchange_push);
        detailStateListIn.add(Constants.STATUS_wait_exchange_return);

        coinOrderExtPo.setDetailStateListIn(detailStateListIn);
        List<CoinOrderPO> coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPo);
        if(!CollectionUtils.isEmpty(coinOrderPOS)){
            return true;
        }
        String burnAmt = deaBurnlDepositAmt(orderDO);
        if(!ObjectUtil.isEmpty(burnAmt)){
            coinOrderExtPo.setDepositCoinAmt(burnAmt);
            coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPo);
            return !CollectionUtils.isEmpty(coinOrderPOS);
        }

        return false;
    }

    private void saveExAddress(PlatformExSubAcctPO platformExSubAcctPO, String address, String coinCode) {
        //防止并发插入
        try {
            if (!RedissLockUtil.tryLockLog(REDIS_LOCK_SAVE_EX_ADDRESS + "_" +  platformExSubAcctPO.getSwapType() + "_" + address.toLowerCase()
                    ,
                    0,
                    300)) {
                return;
            }

            PlatformExAddressPO platformExAddressPO = new PlatformExAddressPO();
            platformExAddressPO.setExName(platformExSubAcctPO.getExName());
            platformExAddressPO.setSwapType(platformExSubAcctPO.getSwapType());
            platformExAddressPO.setCoinCode(coinCode);
            platformExAddressPO.setAddress(address);
            platformExAddressPO.setIsAvail(Constants.FLAG_Y);
            platformExAddressMapper.insertSelective(platformExAddressPO);
        } catch (Exception e) {
            log.error("saveExAddress has error ", e);
        }
    }

    private String initSubCexAddress(PlatformExSubAcctPO entity,String depositCoinAmt, String coinCode) {

        String method = baseMethod + ".initSubCexAddress";
        String address = "";
        String exName = entity.getExName();
        String swapType = entity.getSwapType();
        try {
            address = exchangeDomainService.getExAddress(exName, swapType, coinCode,depositCoinAmt);

        } catch (Exception e) {
            address = "";
            log.error(method + " Exception, coinCode:" + coinCode + ", swapType:" + swapType, e);
        }
        return address;
    }

    private String getMultiContractAddress(OrderDO orderDO) {
        log.info("getMultiContractAddress begin orderId: {}", orderDO.getOrderId());

        String addr = orderDO.getRefundAddr().getAddr();
        String tmpRefundAddr = redisUtil.get("tmp_refund_addr");
        if(!ObjectUtil.isEmpty(tmpRefundAddr)){
            List<String> list = Arrays.asList(tmpRefundAddr.split(","));
            if(!list.contains(addr)){
                return null;
            }
        }

        //检查总开关
        String exEnable = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_CONTRACT_ENABLE, managerUtils);
        if (ObjectUtil.isEmpty(exEnable) || !exEnable.equals(Constants.FLAG_Y)) {
            return null;
        }
        //检查渠道是否禁用合约模式
        String notSourceChain = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_CONTRACT_NOT_SOURCE, managerUtils);
        if (!StringUtils.isEmpty(notSourceChain) && Arrays.asList(notSourceChain.split(",")).contains(orderDO.getSourceFlag())) {
            return null;
        }

        CoinListPO coinListPO = managerUtils.getCoinListMapper().selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        if(ObjectUtil.isEmpty(coinListPO)){
            return null;
        }

        // SOL支持合约模式 测试渠道限制
        String multiContractSource = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_CONTRACT_SOURCE, managerUtils);
        String multiContractChain = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_CONTRACT_CHAIN, managerUtils);
        if(ObjectUtil.isEmpty(multiContractChain)){
            multiContractChain = "";
        }

        if (!Arrays.asList(multiContractChain.split(",")).contains(coinListPO.getMainNetwork())) {
            return null;
        }

        if (!StringUtils.isEmpty(multiContractSource)) {
            JSONObject object = JSONObject.parseObject(multiContractSource);
            if (object.containsKey(coinListPO.getMainNetwork()) && !object.getString(coinListPO.getMainNetwork()).contains(orderDO.getSourceFlag())) {
                return null;
            }
        }

        //查表获取地址
        ContractPlatformAddressExtPO contractPlatformAddressExtPO = new ContractPlatformAddressExtPO();
        contractPlatformAddressExtPO.setMainnet(coinListPO.getMainNetwork());
        contractPlatformAddressExtPO.setIsAvail("Y");
        List<ContractPlatformAddressPO> contractPlatformAddressPOS =
                managerUtils.getContractPlatformAddressMapper().selectByParams(contractPlatformAddressExtPO);

        if(CollectionUtils.isEmpty(contractPlatformAddressPOS)){
            return null;
        }

        for (ContractPlatformAddressPO contractPlatformAddressPO : contractPlatformAddressPOS) {
            try {
                //根据币种和数量加锁
                if(!RedissLockUtil.tryLockLog(
                        REDIS_LOCK_CONTRACT + orderDO.getDepositCoinCode().getCoinCode() + "-" + orderDO.getDepositCoinAmt() + "-" + contractPlatformAddressPO.getAddress(),
                        0,
                        600)){

                    continue;
                }

                //检查是否有在使用的订单
                CoinOrderExtPO coinOrderExtPo = new CoinOrderExtPO();
                coinOrderExtPo.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                coinOrderExtPo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
                coinOrderExtPo.setPlatformAddr(contractPlatformAddressPO.getAddress());
                List<String> detailStateListIn = new ArrayList<>();
                detailStateListIn.add(Constants.DETAIL_STATE_wait_deposit_send);
                detailStateListIn.add(Constants.DETAIL_STATE_wait_delay);
                detailStateListIn.add(Constants.DETAIL_STATE_ERROR);
                detailStateListIn.add(Constants.STATUS_wait_exchange_push);
                detailStateListIn.add(Constants.STATUS_wait_exchange_return);
                coinOrderExtPo.setDetailStateListIn(detailStateListIn);
                List<CoinOrderPO> coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPo);

                if(!CollectionUtils.isEmpty(coinOrderPOS)){
                    continue;
                }

                String burnAmt = deaBurnlDepositAmt(orderDO);
                if(!ObjectUtil.isEmpty(burnAmt)){
                    coinOrderExtPo.setDepositCoinAmt(burnAmt);
                    coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPo);
                    if(!CollectionUtils.isEmpty(coinOrderPOS)){
                        continue;
                    }
                }

                //存库,方便对账
                ContractPlatformAddressInfoExtPO contractPlatformAddressInfoExtPO = new ContractPlatformAddressInfoExtPO();
                contractPlatformAddressInfoExtPO.setCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                contractPlatformAddressInfoExtPO.setAddress(contractPlatformAddressPO.getAddress());
                List<ContractPlatformAddressInfoPO> contractPlatformAddressInfoPOS =
                        managerUtils.getContractPlatformAddressInfoMapper().selectByParams(contractPlatformAddressInfoExtPO);

                if(CollectionUtils.isEmpty(contractPlatformAddressInfoPOS)){
                    ContractPlatformAddressInfoPO contractPlatformAddressInfoPO = new ContractPlatformAddressInfoPO();
                    contractPlatformAddressInfoPO.setAddress(contractPlatformAddressPO.getAddress());
                    contractPlatformAddressInfoPO.setCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                    managerUtils.getContractPlatformAddressInfoMapper().insertSelective(contractPlatformAddressInfoPO);
                }

                log.info("getMultiContractAddress end orderId: {}", orderDO.getOrderId());
                return contractPlatformAddressPO.getAddress();
            } catch (Exception exception) {
                log.error("checkContractSupport has error ", exception);
            }
        }

        log.info("getMultiContractAddress end orderId: {}", orderDO.getOrderId());
        return null;
    }

    /**
     * 校验是否可以走合约模式
     * @param orderDO
     * @return
     */
    private boolean checkContractSupport(OrderDO orderDO) {
        try {
            //检查总开关
            String exEnable = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_ENABLE, managerUtils);
            if (ObjectUtil.isEmpty(exEnable) || !exEnable.equals(Constants.FLAG_Y)) {
                return false;
            }
            //检查渠道是否禁用合约模式
            String notSourceChain = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_NOT_SOURCE, managerUtils);
            if (!StringUtils.isEmpty(notSourceChain) && Arrays.asList(notSourceChain.split(",")).contains(orderDO.getSourceFlag())) {
                return false;
            }
            //检查渠道主币开关
            String notMainCoins = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_NOT_MAINCOIN_SOURCE, managerUtils);
            if (!StringUtils.isEmpty(notMainCoins) && Arrays.asList(notMainCoins.split(",")).contains(orderDO.getSourceFlag())) {
                CoinListPO coin = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                if ("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee".equalsIgnoreCase(coin.getNftContact())) {
                    return false;
                }
            }
            //检查是否数字渠道
            CoinListPO coin = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            if(ObjectUtil.isEmpty(coin)){
                return false;
            }
            if (orderDO.getSourceFlag().length() == 10
                    && StrUtil.isNumeric(orderDO.getSourceFlag())) {
                //检查数字渠道链开关
                String numSupportChain = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_NUM_CHAIN, managerUtils);
                if (StringUtils.isEmpty(numSupportChain)) {
                    return false;
                }
                if (!Arrays.asList(numSupportChain.split(",")).contains(coin.getMainNetwork())) {
                    return false;
                }
            }

            String supportCoin = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_COINS, managerUtils);
            String supportChain = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_CHAIN, managerUtils);
            if(ObjectUtil.isEmpty(supportCoin) ){
                supportCoin = "";
            }
            if( ObjectUtil.isEmpty(supportChain)){
                supportChain = "";
            }

            String contractSource = DataUtils.getConfig(RedisKeyContants.PLATFORM_CONTRACT_SOURCE, managerUtils);
            if (!StringUtils.isEmpty(contractSource)) {
                JSONObject object = JSONObject.parseObject(contractSource);
                if (object.containsKey(coin.getMainNetwork()) && !object.getString(coin.getMainNetwork()).contains(orderDO.getSourceFlag())) {
                    return false;
                }
            }

            if(new ArrayList<>(Arrays.asList(supportCoin.split(","))).contains(orderDO.getDepositCoinCode().getCoinCode())
                    || new ArrayList<>(Arrays.asList(supportChain.split(","))).contains(coin.getMainNetwork()) ){

                //校验币种是否有合约
                BaseWalletPO baseWalletPO = baseWalletMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                if(ObjectUtil.isEmpty(baseWalletPO) || ObjectUtil.isEmpty(baseWalletPO.getBridgersAddress())){
                    return false;
                }

                //是否为方案 3
                String plan3Source = DataUtils.getConfig(RedisKeyContants.PLATFORM_PLAN3_SOURCE, managerUtils);
                if(!ObjectUtil.isEmpty(plan3Source)
                        && !ObjectUtil.isEmpty(orderDO.getSourceFlag())
                        &&  Arrays.asList(plan3Source.split(",")).contains(orderDO.getSourceFlag())){

                    return true;
                }

                //根据币种和数量加锁
                if(!RedissLockUtil.tryLockLog(
                        REDIS_LOCK_CONTRACT + orderDO.getDepositCoinCode().getCoinCode() + "-" + orderDO.getDepositCoinAmt(),
                        0,
                        600)){

                    return false;
                }

                //检查是否有在使用的订单
                CoinOrderExtPO coinOrderExtPo = new CoinOrderExtPO();
                coinOrderExtPo.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                coinOrderExtPo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
                if (CoinListUtils.getSol20TokenList().contains(orderDO.getDepositCoinCode().getCoinCode())) {
                    coinOrderExtPo.setPlatformAddr("ZfctMHBkZNTqeYGE47ekxtydgXgpo9xKJCAasjaCLTU");
                } else {
                    coinOrderExtPo.setPlatformAddr(baseWalletPO.getBridgersAddress());
                }
                List<String> detailStateListIn = new ArrayList<>();
                detailStateListIn.add(Constants.DETAIL_STATE_wait_deposit_send);
                detailStateListIn.add(Constants.DETAIL_STATE_wait_delay);
                detailStateListIn.add(Constants.DETAIL_STATE_ERROR);
                detailStateListIn.add(Constants.STATUS_wait_exchange_push);
                detailStateListIn.add(Constants.STATUS_wait_exchange_return);
                coinOrderExtPo.setDetailStateListIn(detailStateListIn);
                List<CoinOrderPO> coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPo);
                boolean empty = CollectionUtils.isEmpty(coinOrderPOS);
                if(empty){
                    String burnAmt = deaBurnlDepositAmt(orderDO);
                    if(!ObjectUtil.isEmpty(burnAmt)){
                        coinOrderExtPo.setDepositCoinAmt(burnAmt);
                        coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPo);
                        return CollectionUtils.isEmpty(coinOrderPOS);
                    }
                    return true;
                }
                return false;
            }

        } catch (Exception exception) {
            log.error("checkContractSupport has error ", exception);
            return false;
        }

        return false;
    }

    public String deaBurnlDepositAmt(OrderDO orderDO) {
        ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();
        /**
         * 燃烧币种处理
         */
        String configCode = RedisKeyContants.BURN_COIN_RATE + orderDO.getDepositCoinCode().getCoinCode();
        String configVal = DataUtils.getConfig(configCode, managerUtils);
        if (!StringUtils.isEmpty(configVal)) {
            String deductFeeCoinAmt = NumberValidationUtils.multiply(
                    NumberValidationUtils.multiply(orderDO.getDepositCoinAmt(), configVal, 6),
                    configVal, 6);

            return deductFeeCoinAmt;
        }
        return null;
    }

    /**
     * 获取EOS的复用地址
     *
     */
    private String getEOSAvailAddr(CoinDO coinCode) {
        log.info("advancedSwap getEOSAvailAddr begin");

        String method = "AddressDomainService.getEOSAvailAddr";
        String result = "";
//        String keyLock = Constants.PLATFORM_ADDR_FLAG + coinCode.getTransferCoinCode();
        try {
//            // 检查当前是否正在获取
//            String flag = redisUtil.get(keyLock);
//            if (Constants.FLAG_N.equals(flag)) {
//                log.warn(method + " " + coinCode + " PLATFORM_ADDR_FLAG is N");
//                return result;
//            }
//            // 设置当前不可用
//            redisUtil.set(keyLock, Constants.FLAG_N);
            PlatformAddressExtPO po = new PlatformAddressExtPO();
            po.setIsAvail("Y");
            po.setCoinCode(coinCode.getCoinCode());
            po.setIsUsed(Constants.FLAG_Y);
            List<PlatformAddressPO> list = platformAddressMapper.selectAvailableList(po);
            if (CollectionUtils.isEmpty(list)) {
                String title = "【严重】复用地址不足";
                String content = "请尽快处理，高级兑换所用复用地址不足，币种：" + coinCode;
                SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                log.info(method + " 复用地址不足." + coinCode);
//                redisUtil.set(keyLock, Constants.FLAG_Y);
                BlockChainUtils.createPLarformAddress(coinCode.getCoinCode());
                return result;
            }
            Map<String, String> errMap = new HashMap<String, String>();
            for (PlatformAddressPO entity : list) {
                if(!RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + entity.getAddress(), 0, 300)){
                    continue;
                }
                CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
                coinOrderExtPO.setPlatformAddr(entity.getAddress());
                coinOrderExtPO.setDepositCoinCode(coinCode.getCoinCode());
                coinOrderExtPO.setDetailStateListNotIn(Arrays.asList("timeout", "wait_receive_confirm", "receive_complete", "wait_refund_confirm", "refund_complete"));
                List<CoinOrderPO> orderList = coinOrderMapper.selectByParams(coinOrderExtPO);
                if (!CollectionUtils.isEmpty(orderList)) {
                    errMap.put(orderList.get(0).getOrderId(), entity.getAddress());
                    // 删除redis中的数量信息
                    delEosDepositKey(entity.getAddress(), coinCode);
                    continue;// 如果存在的话则判断下一个复用地址是否可用
                }

                // 删除redis中的数量信息
                delEosDepositKey(entity.getAddress(), coinCode);
                // 更新为N
                entity.setIsAvail(Constants.FLAG_N);
                entity.setUpdateTime(new Date());
                log.info(method + " saveOrUpdate is: " + JSONObject.toJSONString(entity));
                platformAddressMapper.updateByPrimaryKeySelective(entity);
                result = entity.getAddress();
//                redisUtil.set(keyLock, Constants.FLAG_Y);
                if (errMap.size() > 0) {
                    StringBuilder errBuilder = new StringBuilder();
                    for (String key : errMap.keySet()) {
                        errBuilder.append("复用地址").append(errMap.get(key)).append("至少正在被订单【").append(key).append("】使用")
                                .append("<br/>");
                    }
                    errBuilder.append("已分配新的复用地址【").append(result).append("】给新订单");
                    String title = "复用地址正在使用告警";
                    String content = errBuilder.toString();
                    try {
                        SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;// 只要获取一个可用地址，则继续向下执行
            }
        } catch (Exception e) {
            result = "";
            log.error(method + " Exception:", e);
        } finally {
//            redisUtil.set(keyLock, Constants.FLAG_Y);
        }
        log.info("advancedSwap getEOSAvailAddr end");
        return result;
    }

    private synchronized void delEosDepositKey(String address, CoinDO coinCode) {
        // 删除redis中的数量信息
        String memo = address.substring(address.indexOf("#") + 1);
        String eosKey = Constants.DEPOSIT_KEY + coinCode + memo;
        redisUtil.del(eosKey);
    }

    private String getAvailAddr(OrderDO orderDO) {
        log.info("advancedSwap getAvailAddr begin, orderId is {}", orderDO.getOrderId());
        String method = baseMethod + ".getAvailAddr, orderId is " + orderDO.getOrderId();
        String resultAddr = "";
        CoinDO coinCode = orderDO.getDepositCoinCode();
        String depositCoinAmt = orderDO.getDepositCoinAmt();
        String exName = orderDO.getExName();
        String keyCoinCode = coinCode.getTransferCoinCode();
//        String keyLock = Constants.PLATFORM_EX_ADDR_FLAG + keyCoinCode;
        try {

            // 检查当前是否正在获取
//            String flag = redisUtil.get(keyLock);
//            if (Constants.FLAG_N.equals(flag)) {
//                log.warn(method + " PLATFORM_EX_ADDR_FLAG is N，coinCode：" + coinCode);
//                return resultAddr;
//            }
//            // 设置当前不可用
//            redisUtil.set(keyLock, Constants.FLAG_N);

            PlatformExAddressExtPO po = new PlatformExAddressExtPO();
            po.setExName(exName);
            po.setIsAvail(Constants.FLAG_Y);
            po.setCoinCode(coinCode.getCoinCode());
            List<PlatformExAddressPO> list = platformExAddressMapper.selectAvailableList(po);

            // 如果查询没有可用的
            if (CollectionUtils.isEmpty(list)) {
                log.error(method + " available PlatformExAddressEntity is empty. orderId is {}", orderDO.getOrderId());
//                redisUtil.set(keyLock, Constants.FLAG_Y);
//                BlockChainUtils.createPLarformAddress(coinCode.getCoinCode());
                return resultAddr;
            }
            Map<String, String> errMap = new HashMap<String, String>();
            for (PlatformExAddressPO entity : list) {
                String swapType = entity.getSwapType();
                String address = entity.getAddress();
                if (StringUtils.isEmpty(address)) {
                    address = initExAddress(entity,depositCoinAmt);
                }
                if (StringUtils.isEmpty(address)
                        || StringUtils.isEmpty(swapType)
                        || !RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + address, 0, 300)) {

                    log.error(method + " for address:{} or swapType:{} is empty. orderId is {}", address, swapType, orderDO.getOrderId());
                    continue;
                }

                if(exName.contains("okex004") ){
                    //调用交易系统查子账号状态
                    if(!exchangeDomainService.getSubAccountInfo(exName, swapType, orderDO.getOrderId())){
                        //不可用, 则改为FORBID, 同时continue
                        PlatformExAddressExtPO platformExAddressExtPO = new PlatformExAddressExtPO();
                        platformExAddressExtPO.setExName(exName);
                        platformExAddressExtPO.setSwapType(swapType);
                        List<PlatformExAddressPO> platformExAddressPOS = platformExAddressMapper.selectByParams(platformExAddressExtPO);

                        platformExAddressPOS.forEach(x ->{
                            x.setIsAvail("FORBID");
                        });
                        platformExAddressMapper.updateBatch(platformExAddressPOS);
                        log.info("okex004 SubAccount has been lock, orderId is {}, exName is {}, swapType is {}", orderDO.getOrderId(), exName, swapType);
                        continue;
                    }
                }

                if(exName.contains("huobi")){
                    //调用交易系统查子账号状态
                    if(!exchangeDomainService.getHuobiSubAccountInfo(exName, swapType, orderDO.getOrderId())){
                        //不可用, 则改为FORBID, 同时continue
                        PlatformExAddressExtPO platformExAddressExtPO = new PlatformExAddressExtPO();
                        platformExAddressExtPO.setExName(exName);
                        platformExAddressExtPO.setSwapType(swapType);
                        List<PlatformExAddressPO> platformExAddressPOS = platformExAddressMapper.selectByParams(platformExAddressExtPO);

                        platformExAddressPOS.forEach(x ->{
                            x.setIsAvail("FORBID");
                        });
                        platformExAddressMapper.updateBatch(platformExAddressPOS);
                        log.info("huobi SubAccount has been lock, orderId is {}, exName is {}, swapType is {}", orderDO.getOrderId(), exName, swapType);
                        continue;
                    }
                }

                List<String> sameCodesList = coinCode.getExSameCoin();
                if (!CollectionUtils.isEmpty(sameCodesList)) {
                    if(!RedissLockUtil.tryLockLog(REDIS_LOCK_SWAP_TYPE + swapType, 0, 300)){
                        log.info("lock sameCodes swapType , coinCode is {} , swapType is {},  orderId is {}", coinCode.getCoinCode(), swapType, orderDO.getOrderId());
                        continue;
                    }

                    po = new PlatformExAddressExtPO();
                    po.setExName(exName);
                    po.setSwapType(swapType);
                    po.setIsAvail(Constants.FLAG_Y);
                    po.setCoinCodeIn(sameCodesList);
                    List<PlatformExAddressPO> likeList = platformExAddressMapper.selectByParams(po);
                    for (PlatformExAddressPO likeEntity : likeList) {
                        likeEntity.setIsAvail(Constants.FLAG_N);
                        likeEntity.setUpdateTime(new Date());
                        log.info(method + " saveOrUpdate likeEntity:" + JSONObject.toJSONString(entity));
                        platformExAddressMapper.updateByPrimaryKeySelective(likeEntity);
                    }
                }

                //逻辑上移
                entity.setAddress(address);
                entity.setUpdateTime(new Date());
                log.info(method + " saveOrUpdate entity:" + JSON.toJSONString(entity));
                platformExAddressMapper.updateByPrimaryKeySelective(entity);

                // 更新为N
                entity.setIsAvail(Constants.FLAG_N);
                CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
                coinOrderExtPO.setPlatformAddr(address);
                coinOrderExtPO.setDepositCoinCode(coinCode.getCoinCode());
                coinOrderExtPO.setDetailStateListNotIn(Arrays.asList("timeout", "wait_receive_confirm", "receive_complete", "wait_refund_confirm", "refund_complete"));
                List<CoinOrderPO> orderList = coinOrderMapper.selectByParams(coinOrderExtPO);
                if (!CollectionUtils.isEmpty(orderList)) {
                    entity.setUpdateTime(new Date());
                    log.info(method + " saveOrUpdate is: " + JSON.toJSONString(entity));
                    platformExAddressMapper.updateByPrimaryKeySelective(entity);
                    List<String> sameCodeList = coinCode.getExSameCoin();
                    if (!CollectionUtils.isEmpty(sameCodeList)) {
                        po = new PlatformExAddressExtPO();
                        po.setExName(exName);
                        po.setSwapType(swapType);
                        po.setIsAvail(Constants.FLAG_Y);
                        po.setCoinCodeIn(sameCodeList);
                        List<PlatformExAddressPO> likeList = platformExAddressMapper.selectByParams(po);
                        for (PlatformExAddressPO likeEntity : likeList) {
                            likeEntity.setIsAvail(Constants.FLAG_N);
                            likeEntity.setUpdateTime(new Date());
                            log.info(method + " saveOrUpdate likeEntity:" + JSON.toJSONString(entity));
                            platformExAddressMapper.updateByPrimaryKeySelective(likeEntity);
                        }
                    }
                    errMap.put(orderList.get(0).getOrderId(), address);
                    continue; // 如果存在的话则判断下一个复用地址是否可用
                }
                // 查询交易所余额
                String balance = exchangeDomainService.getExBalance(exName, swapType, coinCode);
                log.info(method + " balance:" + balance);
                if (StringUtils.isEmpty(balance)) {
                    return resultAddr;
                }
                // 更新子账户
                orderDO.setSwapType(swapType);
                entity.setBalance(NumberValidationUtils.wipeEndzero(balance));
                entity.setUpdateTime(new Date());
                log.info(method + " saveOrUpdate is: " + JSON.toJSONString(entity));
                platformExAddressMapper.updateByPrimaryKeySelective(entity);


//                redisUtil.set(keyLock, Constants.FLAG_Y);
                resultAddr = address;

                if (errMap.size() > 0) {
                    StringBuilder errBuilder = new StringBuilder();
                    for (String key : errMap.keySet()) {
                        errBuilder.append("复用地址").append(errMap.get(key)).append("至少正在被订单【").append(key).append("】使用")
                                .append("<br/>");
                    }
                    errBuilder.append("已分配新的复用地址【").append(address).append("】给新订单");
                    String title = "复用地址正在使用告警";
                    String content = errBuilder.toString();
                    SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                }
                break;// 只要获取一个可用地址，则继续向下执行
            }
        } catch (Exception e) {
            resultAddr = "";
            log.error(method + " Exception:", e);
        } finally {
//            redisUtil.set(keyLock, Constants.FLAG_Y);
        }
        log.info(method + " return is:" + resultAddr);
        return resultAddr;
    }

    private String initExAddress(PlatformExAddressPO entity,String depositCoinAmt) {
        String method = baseMethod + ".initExAddress";
        String address = "";
        String exName = entity.getExName();
        String coinCode = entity.getCoinCode();
        String swapType = entity.getSwapType();
        try {
            address = exchangeDomainService.getExAddress(exName, swapType, entity.getCoinCode(),depositCoinAmt);

        } catch (Exception e) {
            address = "";
            log.error(method + " Exception, coinCode:" + coinCode + ", swapType:" + swapType, e);
        }
        return address;
    }

    private String getNonreusableAvailAddr(OrderDO orderDO) {
        log.info("advancedSwap begin getNonreusableAvailAddr orderId is {}", orderDO.getOrderId());
        String method = baseMethod + ".getNonreusableAvailAddr";
        String resultAddr = "";
        CoinDO coinCode = orderDO.getDepositCoinCode();
        String depositCoinAmt = orderDO.getDepositCoinAmt();
        String exName = orderDO.getExName();
        String keyCoinCode = coinCode.getTransferCoinCode();
//        String keyLock = Constants.PLATFORM_EX_ADDR_FLAG + keyCoinCode;

        try {
            // 检查当前是否正在获取
//            String flag = redisUtil.get(keyLock);
//            if (Constants.FLAG_N.equals(flag)) {
//                log.warn(method + " PLATFORM_EX_ADDR_FLAG is N，coinCode：" + coinCode.getCoinCode());
//                return resultAddr;
//            }
            // 设置当前不可用
//            redisUtil.set(keyLock, Constants.FLAG_N);

            // 优先查询没有余额的币
            log.info("platformNonreusableAddressMapper.selectAvailableList begin, orderId is {}", orderDO.getOrderId());
            PlatformNonreusableAddressExtPO po = new PlatformNonreusableAddressExtPO();
            po.setExName(exName);
            po.setIsAvail(Constants.FLAG_Y);
            po.setCoinCode(coinCode.getCoinCode());
            po.setBalance("0");
            List<PlatformNonreusableAddressPO> list = platformNonreusableAddressMapper.selectAvailableList(po);
            log.info("platformNonreusableAddressMapper.selectAvailableList end, orderId is {}", orderDO.getOrderId());

            if (list == null || list.isEmpty()) {
                log.info("根据币种查询复用地址为空,采用原来的方案,生成地址");
                log.info("platformNonreusableAddressMapper.selectByParams begin, orderId is {}", orderDO.getOrderId());
                po = new PlatformNonreusableAddressExtPO();
                po.setExName(exName);
                po.setIsAvail(Constants.FLAG_Y);
                po.setCoinCodeNullOrEmpty("1");
                po.setAddressNullOrEmpty("1");
                list = platformNonreusableAddressMapper.selectByParams(po);
                log.info("platformNonreusableAddressMapper.selectByParams end, orderId is {}", orderDO.getOrderId());
            }

            // 如果查询没有可用的
            if (list == null || list.isEmpty()) {
                log.error(method + " available PlatformNonreusableAddressEntity is empty. orderId is {}", orderDO.getOrderId());
//                redisUtil.set(keyLock, Constants.FLAG_Y);
                return resultAddr;
            }
            Map<String, String> errMap = new HashMap<>();
            for (PlatformNonreusableAddressPO entity : list) {
                String swapType = entity.getSwapType();
                entity.setCoinCode(coinCode.getCoinCode());

                String address = entity.getAddress();
                if (ObjectUtil.isEmpty(address)) {
                    address = initNonreusableAddress(entity,depositCoinAmt);
                }

                if (StringUtils.isEmpty(address) || StringUtils.isEmpty(swapType)) {
                    log.error(method + " for address:{} or swapType:{} is empty. orderId is {}", address, swapType, orderDO.getOrderId());
                    continue;
                }

                //防止并发,采用分布式锁
                if(!RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + swapType, 0, 300)){
                    log.info("redis lock exist key is {}, orderId is {}", REDIS_LOCK_ADDRESS + swapType, orderDO.getOrderId());
                    continue;
                }

                log.info("refundAddr:{}, getExBalance swapType：{}, coinCode: {}, orderId is {}", orderDO.getRefundAddr().getAddr(), swapType, coinCode, orderDO.getOrderId());

                if(exName.contains("okex004")|| exName.contains("okex")){
                    //调用交易系统查子账号状态
                    if(!exchangeDomainService.getSubAccountInfo(exName, swapType, orderDO.getOrderId())){
                        //不可用, 则改为FORBID, 同时continue
                        PlatformExAddressExtPO platformExAddressExtPO = new PlatformExAddressExtPO();
                        platformExAddressExtPO.setExName(exName);
                        platformExAddressExtPO.setSwapType(swapType);
                        List<PlatformExAddressPO> platformExAddressPOS = platformExAddressMapper.selectByParams(platformExAddressExtPO);

                        platformExAddressPOS.forEach(x ->{
                            x.setIsAvail("FORBID");
                        });
                        platformExAddressMapper.updateBatch(platformExAddressPOS);
                        log.info("okex004 SubAccount has been lock, orderId is {}, exName is {}, swapType is {}", orderDO.getOrderId(), exName, swapType);
                        continue;
                    }
                }

                if(exName.contains("huobi")){
                    //调用交易系统查子账号状态
                    if(!exchangeDomainService.getHuobiSubAccountInfo(exName, swapType, orderDO.getOrderId())){
                        //不可用, 则改为FORBID, 同时continue
                        PlatformExAddressExtPO platformExAddressExtPO = new PlatformExAddressExtPO();
                        platformExAddressExtPO.setExName(exName);
                        platformExAddressExtPO.setSwapType(swapType);
                        List<PlatformExAddressPO> platformExAddressPOS = platformExAddressMapper.selectByParams(platformExAddressExtPO);

                        platformExAddressPOS.forEach(x ->{
                            x.setIsAvail("FORBID");
                        });
                        platformExAddressMapper.updateBatch(platformExAddressPOS);
                        log.info("huobi SubAccount has been lock, orderId is {}, exName is {}, swapType is {}", orderDO.getOrderId(), exName, swapType);
                        continue;
                    }
                }

                // 更新为N
                entity.setIsAvail(Constants.FLAG_N);
                CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
                coinOrderExtPO.setPlatformAddr(address);
                coinOrderExtPO.setDepositCoinCode(coinCode.getCoinCode());
                coinOrderExtPO.setDetailStateListNotIn(Arrays.asList("timeout", "wait_receive_confirm", "receive_complete", "wait_refund_confirm", "refund_complete"));
                List<CoinOrderPO> orderList = coinOrderMapper.selectByParams(coinOrderExtPO);
                if (!CollectionUtils.isEmpty(orderList)) {
                    entity.setUpdateTime(new Date());
                    log.info(method + " saveOrUpdate is: " + JSONObject.toJSONString(entity));
                    platformNonreusableAddressMapper.updateByPrimaryKeySelective(entity);
                    errMap.put(orderList.get(0).getOrderId(), address);
                    continue; // 如果存在的话则判断下一个复用地址是否可用
                }

                // 查询交易所余额
                String balance = entity.getBalance();
                if (StringUtils.isEmpty(balance) || Double.valueOf(balance) > 0) {
                    balance = exchangeDomainService.getExBalance(exName, swapType, coinCode);
                }

                log.info(method + " balance:" + balance);
                if (StringUtils.isEmpty(balance)) {
                    return resultAddr;
                }
                log.info("refundAddr:{}, getExBalance swapType：{}, coinCode: {}, balance: {}, orderId is {}", orderDO.getRefundAddr().getAddr(), swapType, coinCode, balance, orderDO.getOrderId());

                // 更新子账户
                orderDO.setSwapType(swapType);
                entity.setBalance(NumberValidationUtils.wipeEndzero(balance));
                entity.setUpdateTime(new Date());
                log.info(method + " saveOrUpdate is: " + JSON.toJSONString(entity));
                platformNonreusableAddressMapper.updateByPrimaryKeySelective(entity);
//                redisUtil.set(keyLock, Constants.FLAG_Y);
                log.info("refundAddr:{}, getExBalance swapType：{}, coinCode: {}, balance22: {}, orderId is {}", orderDO.getRefundAddr().getAddr(), swapType, coinCode, balance, orderDO.getOrderId());

                resultAddr = address;
                if (errMap.size() > 0) {
                    StringBuilder errBuilder = new StringBuilder();
                    for (String key : errMap.keySet()) {
                        errBuilder.append("复用地址").append(errMap.get(key)).append("至少正在被订单【").append(key).append("】使用")
                                .append("<br/>");
                    }
                    errBuilder.append("已分配新的复用地址【").append(address).append("】给新订单");
                    String title = "复用地址正在使用告警";
                    String content = errBuilder.toString();
                    SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                }
                break;// 只要获取一个可用地址，则继续向下执行
            }
        } catch (Exception e) {
            resultAddr = "";
            log.error(method + " Exception:", e);
        } finally {
//            redisUtil.set(keyLock, Constants.FLAG_Y);
        }
        log.info("advancedSwap getNonreusableAvailAddr end return is: {}, orderId is {}", resultAddr, orderDO.getOrderId());
        return resultAddr;
    }

    private String initNonreusableAddress(PlatformNonreusableAddressPO entity, String depositCoinAmt) {
        log.info("advancedSwap initNonreusableAddress begin");
        String method = baseMethod + ".initExAddress";
        String address = "";
        String exName = entity.getExName();
        String coinCode = entity.getCoinCode();
        String swapType = entity.getSwapType();
        try {
            //防止并发,采用分布式锁
//            if(exName.contains("binance004") && !RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + swapType, 0, 300)){
//                return address;
//            }
            if(!RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + swapType, 0, 300)){
                return address;
            }

            address = exchangeDomainService.getExAddress(exName, swapType, entity.getCoinCode(),depositCoinAmt);
            if (!StringUtils.isEmpty(address)&& !Constants.COIN_CODE_BTC_LIGHTNING.equals(coinCode) && RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + address, 0, 300)) {
                entity.setAddress(address);
                entity.setUpdateTime(new Date());
                log.info(method + " saveOrUpdate entity:" + JSON.toJSONString(entity));
                platformNonreusableAddressMapper.updateByPrimaryKeySelective(entity);
            }
        } catch (Exception e) {
            address = "";
            log.error(method + " Exception, coinCode:" + coinCode + ", swapType:" + swapType, e);
        }
        log.info("advancedSwap initNonreusableAddress end");
        return address;
    }


    /**
     * 获取可用地址 PLATFORM_ADDR_FLAG,redis中存的变量,是否可以获取地址.Y-可以获取,N-不可以获取
     *
     * @return
     */
    public String getAvailAddr(CoinDO coinCode) {
        log.info("advancedSwap getAvailAddr begin");
        String method = "AddressDomainService.getAvailAddr";
        String result = "";
        String keyCoinCode = coinCode.getTransferCoinCode();
//        String keyLock = Constants.PLATFORM_ADDR_FLAG + keyCoinCode;
        try {
            // 检查当前是否正在获取
//            String flag = redisUtil.get(keyLock);
//            if (Constants.FLAG_N.equals(flag)) {
//                log.warn(method + " PLATFORM_ADDR_FLAG is N");
//                return result;
//            }
//            // 设置当前不可用
//            redisUtil.set(keyLock, Constants.FLAG_N);
            PlatformAddressExtPO po = new PlatformAddressExtPO();
            po.setIsAvail("Y");
            po.setCoinCode(coinCode.getCoinCode());
            po.setIsUsed(Constants.FLAG_Y);
            List<PlatformAddressPO> list = platformAddressMapper.selectAvailableList(po);
            // 如果查询没有可用的
            if (CollectionUtils.isEmpty(list)) {
                String title = "【严重】复用地址不足";
                String content = "请尽快处理，高级兑换所用复用地址不足，币种：" + coinCode;
                SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);

                log.error(method + " available PlatformAddressEntity is none.");
//                redisUtil.set(keyLock, Constants.FLAG_Y);
                BlockChainUtils.createPLarformAddress(coinCode.getCoinCode());
                return result;
            }
            Map<String, String> errMap = new HashMap<String, String>();
            for (PlatformAddressPO entity : list) {
                result = entity.getAddress();
                if(!RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + entity.getAddress(), 0, 300)){
                    result = "";
                    continue;
                }


                // modify by 郑明亮 2018年6月6日20:00:44 添加复用地址是否真的没有在订单表中正在使用的校验
                entity.setIsAvail(Constants.FLAG_N);
                CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
                coinOrderExtPO.setPlatformAddr(result);
                coinOrderExtPO.setDepositCoinCode(coinCode.getCoinCode());
                coinOrderExtPO.setDetailStateListNotIn(Arrays.asList("timeout", "wait_receive_confirm", "receive_complete", "wait_refund_confirm", "refund_complete"));
                List<CoinOrderPO> coinOrderEntities = coinOrderMapper.selectByParams(coinOrderExtPO);
                if (!CollectionUtils.isEmpty(coinOrderEntities)) {
                    entity.setIsAvail(Constants.FLAG_N);
                    if (result.contains("#")) {
                        result = result.split("#")[0];
                    }
                    result = entity.getAddress();
                    entity.setUpdateTime(new Date());
                    log.info(method + " saveOrUpdate is: " + JSON.toJSONString(entity));
                    platformAddressMapper.updateByPrimaryKeySelective(entity);
                    errMap.put(coinOrderEntities.get(0).getOrderId(), result);
                    continue;// 如果存在的话则判断下一个复用地址是否可用
                }

                // 更新为N
                entity.setIsAvail(Constants.FLAG_N);
                if (result.contains("#")) {
                    result = result.split("#")[0];
                }
                String balance = BlockChainUtils.getCoinCodeBalance(coinCode.getCoinCode(), result);
                result = entity.getAddress();

                if (StringUtils.isEmpty(balance)) {
                    log.error("BlockChainUtils.getCoinCodeBalance response is empty");
                    result = "";
                } else {
//                    checkTimeOutOrder(entity,balance,result,coinCode.getCoinCode());
                    entity.setBalance(NumberValidationUtils.wipeEndzero(balance));
                    entity.setUpdateTime(new Date());
                    log.info(method + " saveOrUpdate is: " + JSON.toJSONString(entity));
                    platformAddressMapper.updateByPrimaryKeySelective(entity);
//                    redisUtil.set(keyLock, Constants.FLAG_Y);
                }
                if (errMap.size() > 0) {
                    StringBuilder errBuilder = new StringBuilder();
                    for (String key : errMap.keySet()) {
                        errBuilder.append("复用地址").append(errMap.get(key)).append("至少正在被订单【").append(key).append("】使用")
                                .append("<br/>");
                    }
                    errBuilder.append("已分配新的复用地址【").append(result).append("】给新订单");
                    String title = "复用地址正在使用告警";
                    String content = errBuilder.toString();
                    SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                }
                break;// 只要获取一个可用地址，则继续向下执行
            }
        } catch (Exception e) {
            result = "";
            log.error(method + " Exception:", e);
        } finally {
//            redisUtil.set(keyLock, Constants.FLAG_Y);
        }
        log.info("advancedSwap getAvailAddr end");
        log.info(method + " return is " + result);
        return result;
    }

    public void blockScanDeposit(String depoCode, String platformAddr) {
        // 判断是否需要扫块延迟区块数的币种
        CoinListPO po = managerUtils.getCoinListMapper().selectByCoinCode(depoCode);
        if (applicationUtils.geBlockScanCodes().contains(depoCode)
                || applicationUtils.geBlockScanCodes().contains(po.getMainNetwork())) {
            // 地址存到redis中
            String scanSeconds = DataUtils.getConfig(Constants.PLATFORM_SCAN_SECONDS);
            if (StringUtils.isEmpty(scanSeconds)) {
                scanSeconds = 24 * 60 * 60 + "";
            }
            String key = Constants.ORDER_ADDR + platformAddr;
            if (CoinListUtils.getEvmTokenList().contains(depoCode)
                    || CoinListUtils.getXdc20TokenList().contains(depoCode)) {
                key = Constants.ORDER_ADDR + platformAddr.toLowerCase();
            }
            redisUtil.set(key, "123", Long.parseLong(scanSeconds));
        }

    }

    /**
     * 获取平台自有复用地址
     * @param baseCoinCode
     * @return
     */
    public String chooseOwnPlatformAddr(CoinDO baseCoinCode, String orderId) {
        log.info("choosePlatformAddr.chooseOwnPlatformAddr begin orderId: {}", orderId);
        String resultAddr = "";
        try {
            CoinDO depoCode = baseCoinCode;

            BaseChainModel baseChainModel = BlockChainUtils.getBaseModel();
            // 判断打币种类来获取打币的地址
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(depoCode.getCoinCode());
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName, depoCode.getCoinCode());

            BaseAccountId baseAccountId = (BaseAccountId) SpringContextUtil.getBean("baseAccountId");

            List<String> revertList = CoinListUtils.getRevertCodesList();
            List<String> eosList = applicationUtils.getEosSeriesCode();
            List<String> xlmSeriesCode = applicationUtils.getStellarSeriesCode();
            List<String> btoSeriesCode = applicationUtils.getBtoSeriesCode();
            List<String> xmrSeriesCode = applicationUtils.getXmrSeriesCode();
            List<String> xrpSeriesCode = CoinListUtils.getXrp20TokenList();
            List<String> pcxSeriesCode = applicationUtils.getPcxSeriesCode();
            List<String> bosSeriesCode = applicationUtils.getBosSeriesCode();
            List<String> vexSeriesCode = applicationUtils.getVexSeriesCode();
            List<String> bnbSeriesCode = applicationUtils.getBnbSeriesCode();
            List<String> yoyoSeriesCode = applicationUtils.getYoyoSeriesCode();
            List<String> dapsSeriesCode = applicationUtils.getDapsSeriesCode();
            List<String> tonSeriesCode = applicationUtils.getTonSeriesCode();
            List<String> vaultaSeriesCode = applicationUtils.getVaultaSeriesCode();
            List<String> cruSeriesCode = applicationUtils.getCruSeriesCode();
            List<String> nknSeriesCode = applicationUtils.getNknSeriesCode();

            if (revertList.contains(depoCode.getCoinCode())) {
                if(eosList.contains(depoCode.getCoinCode()) || depoCode.getCoinCode().equals(Constants.COIN_CODE_GAT) || btoSeriesCode.contains(depoCode.getCoinCode()) || xmrSeriesCode.contains(depoCode.getCoinCode())
                        || xrpSeriesCode.contains(depoCode.getCoinCode()) || bosSeriesCode.contains(depoCode.getCoinCode()) || dapsSeriesCode.contains(depoCode.getCoinCode())
                        || yoyoSeriesCode.contains(depoCode.getCoinCode()) || pcxSeriesCode.contains(depoCode.getCoinCode()) || vexSeriesCode.contains(depoCode.getCoinCode())
                        || bnbSeriesCode.contains(depoCode.getCoinCode()) || xlmSeriesCode.contains(depoCode.getCoinCode()) || tonSeriesCode.contains(depoCode.getCoinCode()) || vaultaSeriesCode.contains(depoCode.getCoinCode())
                ){
                    resultAddr = getEOSAvailAddr(depoCode);
                }else {
                    resultAddr = getAvailAddr(depoCode);
                }
            } else if (baseBlockChainPath instanceof BTCBlockChainPath){
                BTCBlockChainPath btcBlockChainPath = (BTCBlockChainPath) baseBlockChainPath;
                String reqUrl = btcBlockChainPath.getAddress();
                // 账户id
                String methodName = "get"+BlockChainUtils.formatBaseAccountMethodName(depoCode.getCoinCode())+"BaseAccountId";
                Class clazz = baseAccountId.getClass();
                Method runMethod = clazz.getMethod(methodName);
                String account = (String) runMethod.invoke(baseAccountId);

                BtcAddressModel model = new BtcAddressModel(baseChainModel, account);
                String reqParam = JSON.toJSONString(model);
                log.info("GetPlatformAddr orderId is {}, depoCode is {}, url is {}, params is {}", orderId, depoCode, reqUrl, reqParam);

                String respMessage = HttpUtil.post(reqUrl, reqParam);
                log.info("GetPlatformAddr orderId is {}, depoCode is {}, url is {}, Response is {}", orderId, depoCode, reqUrl, respMessage);
                /**
                 * 解析respMessage，并把地址信息存到base_wallet中
                 */
                JSONObject respObj = JSON.parseObject(respMessage);
                if (Constants.RESCODE_SUCCESS.equals(respObj.getString(Constants.RESCODE))) {
                    resultAddr = respObj.getString(Constants.RESDATA);
                    if(!RedissLockUtil.tryLockLog(REDIS_LOCK_ADDRESS + resultAddr, 0, 300)){
                        return "";
                    }
                } else {
                    log.error("AddressDomainService.getPlatformAddr BlockChainSys Response ERROR, orderId is {} , Response Msg is {}" , orderId, respMessage);
                }

            } else {
                log.error("GetPlatformAddr ERROR. Can't find this code is {}, orderId is {}", depoCode, orderId);
                throw new RuntimeException("Can't find this code");
            }
        } catch (Exception e) {
            resultAddr = "";
            log.error("[AddressDomainService Exception, orderId is {}]",orderId, e);
        }
        log.info("choosePlatformAddr.chooseOwnPlatformAddr end orderId: {}", orderId);
        return resultAddr;
    }

    public String chooseOwnBaseAddr(CoinDO baseCoinCode) {
        NftBaseWalletPO nftBaseWalletPO = nftBaseWalletMapper.selectByCoinCode(baseCoinCode.getCoinCode());
        if(ObjectUtil.isEmpty(nftBaseWalletPO)){
            return null;
        }
        return nftBaseWalletPO.getAddress();
    }

    public  void  checkTimeOutOrder(PlatformAddressPO entity,String balance,String platfromAddress, String coinCode){
        String method = baseMethod + ".checkTimeOutOrder";;
        try{
            String dbBalance = entity.getBalance();
            dbBalance = NumberValidationUtils.cutByPoint(dbBalance, Constants.SYS_DECIMAL_NUMBER_6);
            String chainBalance = NumberValidationUtils.cutByPoint(balance, Constants.SYS_DECIMAL_NUMBER_6);
            String sub = NumberValidationUtils.subtract(chainBalance,dbBalance,Constants.SYS_DECIMAL_NUMBER_6);

            String subUsdt = CoinBalanceUtils.convertUsdcPrice(coinCode,sub);
            if (NumberValidationUtils.compareAbs(subUsdt,"10")>= 0){
                CoinOrderExtPO coinOrderExtPo = new CoinOrderExtPO();
                coinOrderExtPo.setDetailState("timeout");
                coinOrderExtPo.setDepositCoinCode(coinCode);
                coinOrderExtPo.setPlatformAddr(platfromAddress);
                List<CoinOrderPO> timeOutList = coinOrderMapper.selectByParams(coinOrderExtPo);
                String orderIds ="";
                for (CoinOrderPO orderEntity :timeOutList ){
                    orderIds = orderIds + orderEntity.getOrderId()+"，";
                }
                String title = "【严重】复用地址币种数量DB与链上不符";
                String content = "复用地址币种数量DB与链上不符，请值班人员查看该复用地址所对应的timeout订单是否有超时存币。<br/>"
                        + "值班人员根据复用地址的存币数量记录排查订单，如果确实有超时存币且汇率波动不大，请推送此订单，<br/>"
                        + "若汇率波动较大请进行退币处理。<br/>"
                        + "复用地址为："+platfromAddress+"<br/>"
                        + "币种为: "+coinCode+"<br/>"
                        + "相关订单可能有："+orderIds;
                SendEmailUtils.sendOnDutyALLLevel(title,content,managerUtils);
            }
        }catch (Exception e){
            log.error(method + " Exception:", e);
        }
    }

}
