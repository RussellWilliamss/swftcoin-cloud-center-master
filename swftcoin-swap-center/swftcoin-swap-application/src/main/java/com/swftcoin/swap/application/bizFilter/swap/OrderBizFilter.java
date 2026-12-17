package com.swftcoin.swap.application.bizFilter.swap;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.configParam.ConfigParamPO;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoMapper;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.domainservice.AddressDomainService;
import com.swftcoin.swap.domain.domainservice.ExchangeDomainService;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.client.changenow.ChangenowClient;
import com.swftcoin.swap.infrastructure.client.changenow.model.responce.TxItem;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;

@Component
@Slf4j
@Order(2)
public class OrderBizFilter implements SwapBizFilter<OrderDO> {


    @Autowired
    private AddressDomainService addressDomainService;

    @Autowired
    private ExchangeDomainService exchangeDomainService;

    @Autowired
    private UserAssetsInfoMapper userAssetsInfoMapper;

    @Autowired
    private ManagerUtils managerUtils;



    @Override
    public void filter(OrderDO orderDO) {
        log.info("OrderBizFilter.filter begin, orderId is {}", orderDO.getOrderId());
        //小数位数超过8位的截取处理
        orderDO.setDepositCoinAmt(NumberValidationUtils.cutByPoint(orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_6));

        //重新计算数量
        orderDO.setReceiveCoinAmt(NumberValidationUtils.cutByPoint((
                Double.parseDouble(orderDO.getDepositCoinAmt())) * (Double.parseDouble(orderDO.getMarketInfoDO().getInstantRate())) + "",
                Constants.SYS_DECIMAL_NUMBER_6)
        );
        orderDO.setReceiveSwftAmt(NumberValidationUtils.cutByPoint(
                (Double.parseDouble(orderDO.getDepositCoinAmt())) * (Double.parseDouble(orderDO.getMarketInfoDO().getMinerFee())) + "",
                Constants.SYS_DECIMAL_NUMBER_2)
        );

        // 添加接收数量是0的判断
        BusinessException.thorwExceptionIfTrue(orderDO.getReceiveCoinAmt().equals("0") || Double.parseDouble(orderDO.getReceiveCoinAmt()) <= 0, ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
        // 判断目标数量是否小于链上矿工费
        String coinCode = orderDO.getReceiveCoinCode().getCoinCode();
        String chainFee = DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + coinCode, ServiceUtilMS.getManagerUtils());
        if (!StringUtils.isEmpty(chainFee)){
            if (NumberValidationUtils.compare(chainFee, orderDO.getReceiveCoinAmt()) >= 0) {
                String title = "订单接收数量小于链上矿工费,请检查币种下限配置";
                String content = "币种:" + orderDO.getReceiveCoinCode().getCoinCode()  + "链上矿工费数量:" + chainFee;
                SendEmailUtils.sendOnDutyALLLevel(title, content, managerUtils);
                throw new BusinessException(ResponseErrorCodeEnum.CODE216);
            }
        }

        orderDO.setChoiseFeeType(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_3);

        //判断是否为xmr币
        if (OrderDO.isXmr(orderDO)){
            orderDO.setDepositModel(OrderDO.DepositModelEnum.changenow);
            Map<String, String> changenowCoinMap = CoinListUtils.getChangenowCoins();
            BusinessException.thorwExceptionIfTrue(changenowCoinMap.isEmpty(), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue(!changenowCoinMap.containsKey(orderDO.getDepositCoinCode().getCoinCode()) ||
                    !changenowCoinMap.containsKey(orderDO.getReceiveCoinCode().getCoinCode()), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            String changenowFrom = changenowCoinMap.get(orderDO.getDepositCoinCode().getCoinCode());
            String changenowTo = changenowCoinMap.get(orderDO.getReceiveCoinCode().getCoinCode());
            TxItem txItem = ChangenowClient.createTx(changenowFrom, changenowTo, orderDO.getDestinationAddr().getAddr(),
                    orderDO.getDepositCoinAmt(), DataUtils.getConfig(Constants.CHANGENOW_KEY));
            BusinessException.thorwExceptionIfTrue(txItem == null, ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue("not_valid_address".equals(txItem.getError()), ResponseErrorCodeEnum.ADDRESS_INVALID);
            BusinessException.thorwExceptionIfTrue(StrUtil.isNotEmpty(txItem.getError()), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            orderDO.setThirdPlatformId(txItem.getId());
            orderDO.setChangeType(OrderDO.ChangeTypeEnum.advanced); // 兑换方式
            orderDO.setPlatformAddr(new AddressDO(txItem.getPayinAddress())); // 存入地址
            orderDO.setDepositCoinState(Constants.STATE_WAIT_SEND); // 存币状态
            orderDO.setOrderState(Constants.ORDER_STATE_DEPOSITS); // 订单状态-存币
            orderDO.setDetailState(OrderDO.DetailStateEnum.DETAIL_STATE_wait_deposit_send); // 详情状态
            exchangeDomainService.originalMode(orderDO);
            log.info("OrderBizFilter.filter end orderId is {}, returnMsg is {}",orderDO.getOrderId(), JSON.toJSONString(orderDO.toString()));
            return;
        }

        //是否callDex模式
        String platformAddr = "";
        if(ObjectUtil.isEmpty(orderDO.getDepositModel())
                || ObjectUtil.isEmpty(orderDO.getDepositModel().getCode())
                || (!orderDO.getDepositModel().getCode().equals(OrderDO.DepositModelEnum.frontcalldata.getCode()) && !orderDO.getDepositModel().getCode().equals(OrderDO.DepositModelEnum.call_data.getCode()))
        ){
            // 获取存入地址
            platformAddr = addressDomainService.choosePlatformAddr(orderDO);
            //如果获取的地址为空,返回
            try {
                if (StringUtils.isEmpty(platformAddr) || !VerifyUtils.verifyAddressByCode(platformAddr, orderDO.getDepositCoinCode().getCoinCode())) {
                    log.error("[IP:" + orderDO.getUserDO().getIp() + " visit OrderBizFilter.filter ERROR:address is empty]{platformAddr:" + platformAddr + "}");
                    throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
                }

                //加入到 redis
                if (StringUtils.isEmpty(orderDO.getSwapType())) {
                    addressDomainService.blockScanDeposit(orderDO.getDepositCoinCode().getCoinCode(), platformAddr);
                }
            } catch (Exception e) {
                log.error("[IP:" + orderDO.getUserDO().getIp() + "visit OrderBizFilter.filter [VerifyUtils.verifyAddressByCode] hash error ", e);
                throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            }
        }

        CoinDO receiveCoinCode = orderDO.getReceiveCoinCode().convertUsdtOmni();
        //判断是否为rpd项目方 modify by wxz
        String config = DataUtils.getConfig(Constants.SUPPORT_COIN_FEE + receiveCoinCode.getCoinCode());
        JSONArray supportCoinCodeFee = null;
        if(!StringUtils.isEmpty(orderDO.getSourceFlag()) && !StringUtils.isEmpty(config) ){
            JSONObject jsonObject = JSON.parseObject(config);
            supportCoinCodeFee = jsonObject.getJSONArray(receiveCoinCode.getCoinCode());
        }

        if(!CollectionUtils.isEmpty(supportCoinCodeFee) && supportCoinCodeFee.size() == 2 && supportCoinCodeFee.getString(0).equals(orderDO.getSourceFlag()) ){
            orderDO.setDealDepositCoinAmt(orderDO.getDepositCoinAmt());
            orderDO.setChoiseFeeType(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_5);
        }else {
            //统一使用原币作为手续费
            exchangeDomainService.originalMode(orderDO);

//            // 判断是否登陆
//            if(!orderDO.getUserDO().isLogin()){
//                // 未登录情况下,手续费方式直接是原币
//                exchangeDomainService.originalMode(orderDO);
//            } else {
//                // 登陆情况下,判断用户账户手续费
//                String userNo = orderDO.getUserDO().getUserNo();
//                String feeCoinCode = "";
//                String compareSwftAmt = orderDO.getReceiveSwftAmt(); // 应该需要的账户SWFTC数量
//                String configVal = DataUtils.getConfig(Constants.EX_SAME_COIN_ + Constants.COIN_CODE_SWFTC);
//                String[] configList = configVal.split(",");
//                for (String configCoin : configList) {
//                    UserAssetsInfoPO depoEntity = userAssetsInfoMapper.selectByUserNoAndCoin(userNo, configCoin);
//                    String swftAvailAmt = "0";
//                    if(!ObjectUtil.isEmpty(depoEntity)){
//                        swftAvailAmt = depoEntity.getAvailableAmount();
//                    }
//                    if (orderDO.getDepositCoinCode().getCoinCode().equals(configCoin)) {
//                        compareSwftAmt = NumberValidationUtils.add(orderDO.getDepositCoinAmt(), compareSwftAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                    }
//                    // 判断账户余额是否够手续费
//                    if (NumberValidationUtils.compare(swftAvailAmt, compareSwftAmt) >= 0) {
//                        // 账户余额够手续费, 速币方式
//                        feeCoinCode = configCoin; // 手续费的币种
//                        orderDO.setDealDepositCoinAmt(orderDO.getDepositCoinAmt());
//                        orderDO.setSwftCoinState(Constants.STATE_WAIT_SEND); // 等待确认
//                        orderDO.setChoiseFeeType(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_4);
//                        orderDO.setDepositCoinFeeRate(Constants.RateDepositCoinFee);
//                        break;
//                    }
//                }
//                // 手续费币种为空，swftc方式
//                if (StringUtils.isEmpty(feeCoinCode)) {
//                    orderDO.setChoiseFeeType(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_3);
//                    // 账户余额不足,原币方式
//                    exchangeDomainService.originalMode(orderDO);
//                }
//            }
        }

        String utmSource = orderDO.getUtmSource();
        if (ObjectUtil.isEmpty(utmSource) || !VerifyUtils.checkUtmSource(utmSource)){
            orderDO.setUtmSource("");
        }

        //订单信息赋值
        orderDO.setChangeType(OrderDO.ChangeTypeEnum.advanced); // 兑换方式
        orderDO.setPlatformAddr(new AddressDO(platformAddr)); // 存入地址
        orderDO.setDepositCoinState(Constants.STATE_WAIT_SEND); // 存币状态
        orderDO.setOrderState(Constants.ORDER_STATE_DEPOSITS); // 订单状态-存币
        orderDO.setDetailState(OrderDO.DetailStateEnum.DETAIL_STATE_wait_deposit_send); // 详情状态
        log.info("OrderBizFilter.filter end orderId is {}, returnMsg is {}",orderDO.getOrderId(), JSON.toJSONString(orderDO.toString()));

    }
}
