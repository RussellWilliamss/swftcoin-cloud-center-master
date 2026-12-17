package com.swftcoin.swap.application.validation.swap;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.baseWallet.BaseWalletMapper;
import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.db.dao.blacklist.BlacklistMapper;
import com.swftcoin.db.dao.blacklist.BlacklistPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressExtPO;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressPO;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.eth.xdc.XDCBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.DBConstants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.coin.CoinListDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.repository.CoinListRepository;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.common.utils.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.*;

@Component
@Slf4j
@Order(1)
public class AddressValidation implements SwapValidation{

    @Autowired
    private CoinListRepository coinListRepository;

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private BaseWalletMapper baseWalletMapper;
    @Autowired
    private CoinListMapper coinListMapper;
    @Autowired
    private BlacklistMapper blacklistMapper;

    @SneakyThrows
    @Override
    public void verify(OrderDO orderDO) {
        try {
            log.info("AddressValidation.verify begin, orderId is {}", orderDO.getOrderId());
            String sourceFlag = orderDO.getSourceFlag();
//            if(ObjectUtil.isEmpty(sourceFlag) ||sourceFlag.equals("swftc")){
//                orderDO.setSourceFlag("swft-ad");
//            }
            // XDC特殊处理，兼容evm的币
            log.info("AddressValidation.verify 1 begin, orderId is {}", orderDO.getOrderId());
            String beanName = ContextBeanUtils.formatBlockChainPathBeanName(orderDO.getDepositCoinCode().getCoinCode());
            BaseBlockChainPath baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
            if (baseBlockChainPath instanceof XDCBlockChainPath && orderDO.getRefundAddr().getAddr().startsWith("0x")) {
                String refundAddrString = "xdc" + orderDO.getRefundAddr().getAddr().substring(2);
                orderDO.setRefundAddr(new AddressDO(orderDO.getDepositCoinCode().getCoinCode(), refundAddrString));
            }
            beanName = ContextBeanUtils.formatBlockChainPathBeanName(orderDO.getReceiveCoinCode().getCoinCode());
            baseBlockChainPath = (BaseBlockChainPath) SpringContextUtil.getBean(beanName);
            if (baseBlockChainPath instanceof XDCBlockChainPath && orderDO.getDestinationAddr().getAddr().startsWith("0x")) {
                String destinationAddrString = "xdc" + orderDO.getDestinationAddr().getAddr().substring(2);
                orderDO.setDestinationAddr(new AddressDO(orderDO.getReceiveCoinCode().getCoinCode(), destinationAddrString));
            }


            String data = WthdrawCheckUtils.withdrawCheck(orderDO.getReceiveCoinCode().getCoinCode(),orderDO.getDestinationAddr().getAddr());
            String data2 = WthdrawCheckUtils.withdrawCheck(orderDO.getDepositCoinCode().getCoinCode(),orderDO.getRefundAddr().getAddr());
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(data) || ObjectUtil.isEmpty(data2), ResponseErrorCodeEnum.NOT_ACTIVATE_COIN);

            String xrplBalance = WthdrawCheckUtils.balanceCheck(orderDO.getReceiveCoinCode().getCoinCode(), orderDO.getDestinationAddr().getAddr());
            BusinessException.thorwExceptionIfTrue(!StringUtils.isEmpty(xrplBalance) && NumberValidationUtils.compare(xrplBalance, orderDO.getReceiveCoinAmt()) < 0, ResponseErrorCodeEnum.NOT_ACTIVATE_COIN);

            log.info("AddressValidation.verify 2 begin, orderId is {}", orderDO.getOrderId());

            //校验目标地址类型
            BusinessException.thorwExceptionIfTrue(
                    !orderDO.getDestinationAddr().verifyAddressByCode(), ResponseErrorCodeEnum.DESTINATION_ADDR_INVALID);
            //校验退币地址类型
            BusinessException.thorwExceptionIfTrue(
                    !orderDO.getRefundAddr().verifyAddressByCode(), ResponseErrorCodeEnum.REFUND_ADDR_INVALID);

            // 校验地址不能是币种合约地址
            CoinListPO depositCoinCode = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            CoinListPO receiveCoinCode = coinListMapper.selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
            // 新增根据链查询币种合约地址
            String depositMainNetwork = "";
            String receiveMainNetwork = "";

            if (!ObjectUtils.isEmpty(depositCoinCode) && !ObjectUtils.isEmpty(receiveCoinCode)){
                depositMainNetwork = depositCoinCode.getMainNetwork();
                receiveMainNetwork = receiveCoinCode.getMainNetwork();
            }

            CoinDO coinDO = new CoinDO();
            coinDO.setContact(orderDO.getDestinationAddr().getAddr());
            coinDO.setMainNetwork(receiveMainNetwork);
            CoinDO coinDO2 = new CoinDO();
            coinDO2.setContact(orderDO.getRefundAddr().getAddr());
            coinDO2.setMainNetwork(depositMainNetwork);
            BusinessException.thorwExceptionIfTrue(!CollectionUtils.isEmpty(coinListRepository.find(coinDO).getCoinDOList()),
                    ResponseErrorCodeEnum.DESTINATION_ADDR_INVALID);
            BusinessException.thorwExceptionIfTrue(!CollectionUtils.isEmpty(coinListRepository.find(coinDO2).getCoinDOList()),
                    ResponseErrorCodeEnum.REFUND_ADDR_INVALID);
            //校验不能是我们的合约地址
            List<BaseWalletPO> baseWalletPO1 = baseWalletMapper.selectByContact(orderDO.getRefundAddr().getAddr());
            List<BaseWalletPO> baseWalletPO2 = baseWalletMapper.selectByContact(orderDO.getDestinationAddr().getAddr());
            BusinessException.thorwExceptionIfTrue(!CollectionUtils.isEmpty(baseWalletPO1), ResponseErrorCodeEnum.REFUND_ADDR_INVALID);

            BusinessException.thorwExceptionIfTrue(!CollectionUtils.isEmpty(baseWalletPO2)
                    && !("tronify_swap_equipment_no007".equals(orderDO.getUserDO().getEquipmentNo()) && "TD74QLHWar5AvRUy56T8yzQS7bxNNAmiZy".equals(orderDO.getDestinationAddr().getAddr())), ResponseErrorCodeEnum.DESTINATION_ADDR_INVALID);

            // 退币地址不能是SOL合约地址
            String solBrAddress = DataUtils.getConfig(Constants.SOL_BRIDGE_ADDRESS);
            BusinessException.thorwExceptionIfTrue(orderDO.getRefundAddr().getAddr().equals(solBrAddress), ResponseErrorCodeEnum.REFUND_ADDR_INVALID);

            log.info("AddressValidation.verify 3 begin, orderId is {}", orderDO.getOrderId());

            //针对特殊渠道 退币地址不能是合约地址
            String refundContractSourceConfig = DataUtils.getConfig(Constants.REFUND_CONTRACT_SOURCE);
            if (!StringUtils.isEmpty(refundContractSourceConfig)) {
                List<String> sourceFlagList = new ArrayList<>(Arrays.asList(refundContractSourceConfig.split(",")));
                List<String> evmTokenList = CoinListUtils.getEvmTokenList();
                if (sourceFlagList.contains(orderDO.getSourceFlag()) && evmTokenList.contains(orderDO.getDepositCoinCode().getCoinCode())) {
                    // 获取主币
                    CoinListPO mainCode = coinListMapper.selectMainCode(depositCoinCode.getMainNetwork());
                    String addressCode = "";
                    if (!ObjectUtils.isEmpty(mainCode) && !StringUtils.isEmpty(mainCode.getMainNetwork())) {
                        addressCode = BlockChainUtils.getAddressCode(mainCode.getCoinCode(), orderDO.getRefundAddr().getAddr());
                    }
                    if (!StringUtils.isEmpty(addressCode) && addressCode.equals("contract")) {
                        throw new BusinessException(ResponseErrorCodeEnum.REFUND_ADDR_INVALID);
                    }
                }
            }

            List<String> addressList = new ArrayList<>();
            addressList.add(orderDO.getRefundAddr().getAddr());
            addressList.add(orderDO.getDestinationAddr().getAddr());
            ContractPlatformAddressExtPO contractPlatformAddressExtPO = new ContractPlatformAddressExtPO();
            contractPlatformAddressExtPO.setAddressListIn(addressList);
            List<ContractPlatformAddressPO> contractPlatformAddressPOS = managerUtils.getContractPlatformAddressMapper().selectByParams(contractPlatformAddressExtPO);
            BusinessException.thorwExceptionIfTrue(!CollectionUtils.isEmpty(contractPlatformAddressPOS), ResponseErrorCodeEnum.ADDRESS_INVALID);



            //判断币种是否支持高级兑换
            String depositCoin = orderDO.getDepositCoinCode().getCoinCode();
            CoinListExtPO coinListPO = new CoinListExtPO();
            coinListPO.setCoinCodeIn(Arrays.asList(depositCoin, orderDO.getReceiveCoinCode().getCoinCode()));
            coinListPO.setIsSupportAdvanced(Constants.FLAG_Y);
            BusinessException.thorwExceptionIfTrue(
                    CollectionUtils.isEmpty(coinListMapper.selectByParams(coinListPO)),
                    ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
            );

            log.info("AddressValidation.verify 4 begin, orderId is {}", orderDO.getOrderId());

            //校验黑名单,
            if (BlacklistUtils.checkAddr(orderDO.getDestinationAddr().getAddr(), managerUtils)
                    || BlacklistUtils.checkAddr(orderDO.getRefundAddr().getAddr(), managerUtils)) {

                List<BlacklistPO> pos = new ArrayList<>();

                BlacklistPO po = new BlacklistPO();
                po.setContent(orderDO.getDestinationAddr().getAddr());
                BlacklistPO po2 = new BlacklistPO();
                po2.setContent(orderDO.getRefundAddr().getAddr());

                pos.add(po);
                pos.add(po2);
                List<BlacklistPO> blacklistPOS = managerUtils.getBlacklistMapper().selectByLikeParams(pos);
                for (BlacklistPO blacklistPO : blacklistPOS) {
                    if ("BLACK-Binance".equals(blacklistPO.getAddType())) {
                        throw new BusinessException(ResponseErrorCodeEnum.SYSTEM_PROCESSING_EXCEPTION);
                    }
                }
                throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
            }


            if (
                    BlacklistUtils.checkIp(orderDO.getUserDO().getIp(), managerUtils)
                    || BlacklistUtils.checkEquip(orderDO.getUserDO().getEquipmentNo(), managerUtils)
                    // aml 校验
                    || checkAmlAddr(orderDO.getDepositCoinCode().getCoinCode(), orderDO.getRefundAddr().getAddr(), managerUtils, orderDO, true)
                    || checkAmlAddr(orderDO.getReceiveCoinCode().getCoinCode(), orderDO.getDestinationAddr().getAddr(), managerUtils, orderDO, false)
            ) {

                throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
            }

            String source = DataUtils.getConfig(Constants.WEB_BLACK_RISK_SOURCE);
            if (!StringUtils.isEmpty(source)) {
                List<String> sourceFlagList = new ArrayList<>(Arrays.asList(source.split(",")));
                for (String flags : sourceFlagList) {
                    if (flags.equals(sourceFlag) || (flags.contains("*") && BlacklistUtils.match(flags, sourceFlag))) {
                        if (BlacklistUtils.checkAddrRisk(orderDO.getDestinationAddr().getAddr(), managerUtils)
                                || BlacklistUtils.checkAddrRisk(orderDO.getRefundAddr().getAddr(), managerUtils)) {
                            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
                        }
                    }
                }
            }
            log.info("AddressValidation.verify 5 begin, orderId is {}", orderDO.getOrderId());

            boolean flag = false;
            // 黑名单接口查询
            List<String> whiteSourceFlag = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.WEB_BLACK_SUPPORT_WHITE_SOURCE).split(",")));
            String blackSwitch = DataUtils.getConfig(Constants.WEB_BLACK_SUPPORT_ENABLE);
            String blackTimeOut = DataUtils.getConfig(Constants.WEB_BLACK_TIMEOUT);
            String blackSupportChain = DataUtils.getConfig(Constants.WEB_BLACK_SUPPORT_CHAIN);
            String blackSupportChainCoins = DataUtils.getConfig(Constants.WEB_BLACK_SUPPORT_CHAIN_COINS);
            String blackSpiderTransRisk = DataUtils.getConfig(Constants.BLACK_SPIDER_TRANS_RISK);
            String blackTimeOutSource = DataUtils.getConfig(Constants.WEB_BLACK_TIMEOUT_SOURCE);
            if (StringUtils.isEmpty(blackTimeOut)) {
                blackTimeOut = "2";
            }
            //根据渠道配置超时时间
            if (!ObjectUtil.isEmpty(blackTimeOutSource) && JSONObject.parseObject(blackTimeOutSource).containsKey(sourceFlag)) {
                String timeout = JSONObject.parseObject(blackTimeOutSource).getString(sourceFlag);
                if(NumberValidationUtils.compare(timeout, "0") > 0){
                    blackTimeOut = timeout;
                }
            }

            if (!"N".equals(blackSwitch) && !whiteSourceFlag.contains(sourceFlag) && !StringUtils.isEmpty(blackSupportChain) && !StringUtils.isEmpty(blackSupportChainCoins)) {
                JSONObject object = JSONObject.parseObject(blackSupportChainCoins);
                String coinCode = object.getString(depositMainNetwork);

                if (!StringUtils.isEmpty(coinCode)) {
                    List<String> coins = new ArrayList<>(Arrays.asList(coinCode.split(",")));
                    if (coins.contains(depositCoinCode.getCoinCode())) {
                        flag = true;
                    }
                } else {
                    List<String> chains = new ArrayList<>(Arrays.asList(blackSupportChain.split(",")));
                    if (chains.contains(depositMainNetwork)) {
                        flag = true;
                    }
                }

                // BTC配置小于额度 不去调用风控接口
                if (!StringUtils.isEmpty(blackSpiderTransRisk)) {
                    JSONObject btcObject = JSONObject.parseObject(blackSpiderTransRisk);
                    if (!StringUtils.isEmpty(btcObject) && btcObject.containsKey(depositCoinCode.getCoinCode())) {
                        JSONObject configObject = btcObject.getJSONObject(depositCoinCode.getCoinCode());
                        String amtUSD = configObject.getString("amtUSD");
                        // 判断存币额度
                        String depositAmtUsdt = CoinBalanceUtils.transferCoinBalance(depositCoinCode.getCoinCode(), "USDT", orderDO.getDepositCoinAmt());
                        if (NumberValidationUtils.compare(depositAmtUsdt, amtUSD) < 0) {
                            flag = false;
                        }
                    }
                }

                if (flag) {
                    String size = "0";
                    String times = "0";
                    // 原币折合U
                    String depositAmtUsdt = CoinBalanceUtils.transferCoinBalance(depositCoinCode.getCoinCode(), "USDT", orderDO.getDepositCoinAmt());
                    String blackAmtRule = DataUtils.getConfig(Constants.WEB_BLACK_AMT_RULE);

                    JSONArray jsonArray = JSON.parseArray(blackAmtRule);
                    for (int i = 0; i < jsonArray.size(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String[] amtUS = jsonObject.getString("amtU").split(",");
                        if (NumberValidationUtils.isWithinInterval(depositAmtUsdt, amtUS[0], amtUS[1])) {
                            size = jsonObject.getString("size");
                            times = jsonObject.getString("times");
                            break;
                        }
                    }
                    String blackResult = BlacklistUtils.spiderQueryAddress(orderDO.getRefundAddr().getAddr(), depositMainNetwork, size, times, blackTimeOut);
                    if (!StringUtils.isEmpty(blackResult)) {
                        throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
                    }
                }
            }

            log.info("AddressValidation.verify end, orderId is {}", orderDO.getOrderId());
        }catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("AddressValidation.verify has error", e);
           throw e;
        }

    }

    public static boolean checkAmlAddr(String coinCode, String address, ManagerUtils managerUtils, OrderDO orderDO, boolean flag) {
        try {
            String config = DataUtils.getConfig(DBConstants.MIST_TRACK_AML_INTERCEPTION_SCORE);
            if(ObjectUtils.isEmpty(config) || NumberValidationUtils.compare(config, "100") >= 0){
                return false;
            }

            String coins = DataUtils.getConfig(DBConstants.MIST_TRACK_AML_COIN);
            CoinListPO coinListPO = managerUtils.getCoinListMapper().selectByCoinCode(coinCode);
            if(ObjectUtils.isEmpty(coinListPO) || ObjectUtils.isEmpty(coins)){
                return false;
            }
            String mainCoin = JSON.parseObject(coins).getString(coinListPO.getMainNetwork());
            if(ObjectUtils.isEmpty(mainCoin)){
                return false;
            }


            JSONObject params = new JSONObject();
            params.put("coin", mainCoin);
            params.put("address", address);
            params.put("api_key", "opExAKUXYrC6Vj8dHBS9vDTGcgQ37JwL");
            String result = HttpUtil.get("https://openapi.misttrack.io/v1/risk_score", params, 500);
            return Optional.ofNullable(result)
                    .map(JSON::parseObject)
                    .filter(x -> x.getBoolean("success").equals(true) && !ObjectUtils.isEmpty(x.getJSONObject("data")))
                    .map(x -> x.getJSONObject("data"))
                    .map(x -> {
                        Integer score = x.getInteger("score");
                        if(flag){
                            orderDO.setSlowmistRefundScore(String.valueOf(score));
                        }else {
                            orderDO.setSlowmistToScore(String.valueOf(score));
                        }

                        boolean b = NumberValidationUtils.compare(String.valueOf(score), config) >= 0;
                        if(b){
                            BlacklistPO record = new BlacklistPO();
                            record.setContent(address);
                            record.setType("address");
                            record.setAddTime(new Date());
                            record.setTag("评分高于" + config);
                            record.setDetail("集成aml");
                            record.setAddType("BLACK-SlowMist-AML");
                            record.setIsIntercept("Y");
                            record.setCreateTime(new Date());
                            record.setUpdateTime(new Date());
                            managerUtils.getBlacklistMapper().insertSelective(record);
                        }
                        return b;
                    }).orElse(false);

        } catch (Exception e) {
            log.error("BlacklistUtils.checkAmlAddr has error, address is {}", address, e);
            return false;
        }
    }
}
