package com.swftcoin.swap.domain.translator;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.Page;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.order.OrderListDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class CoinOrderTranslator {

    @Autowired
    private ManagerUtils managerUtils;



    public CoinOrderExtPO translator2PO(OrderDO orderDO) {
        CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
        BeanUtils.copyProperties(orderDO, coinOrderExtPO);
        if(!ObjectUtil.isEmpty(orderDO.getChangeType())){
            coinOrderExtPO.setChangeType(orderDO.getChangeType().getCode());
        }
        if(!ObjectUtil.isEmpty(orderDO.getUserDO())){
            coinOrderExtPO.setEquipmentNo(orderDO.getUserDO().getEquipmentNo());
            UserLoginDO.SourceTypeEnum sourceType = orderDO.getUserDO().getSourceType();
            coinOrderExtPO.setSourceType(ObjectUtil.isEmpty(sourceType) ? null : sourceType.getCode());
            coinOrderExtPO.setUserNo(orderDO.getUserDO().getUserNo());
            coinOrderExtPO.setIp(orderDO.getUserDO().getIp());
            coinOrderExtPO.setIpCountry(orderDO.getIpCountry());
            Integer port = orderDO.getUserDO().getPort();
            coinOrderExtPO.setPort(ObjectUtil.isEmpty(port) ? null : String.valueOf(port));
            coinOrderExtPO.setIpAddress(orderDO.getUserDO().getIp());
        }
        if(!ObjectUtil.isEmpty(orderDO.getMarketInfoDO())){
            coinOrderExtPO.setInstantRate(orderDO.getMarketInfoDO().getInstantRate());
            coinOrderExtPO.setDepositMin(orderDO.getMarketInfoDO().getDepositMin());
            coinOrderExtPO.setMinerFee(orderDO.getMarketInfoDO().getMinerFee());
            coinOrderExtPO.setDepositMax(orderDO.getMarketInfoDO().getDepositMax());
        }
        if(orderDO.isNoGas()){
            coinOrderExtPO.setFeeModel(Constants.NO_GAS);
        }
        coinOrderExtPO.setOrderId(orderDO.getOrderId());
        coinOrderExtPO.setDestinationAddr(orderDO.getDestinationAddr().getAddr());
        coinOrderExtPO.setRefundAddr(orderDO.getRefundAddr().getAddr());
        coinOrderExtPO.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        coinOrderExtPO.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        coinOrderExtPO.setReceiveCoinAmt(orderDO.getReceiveCoinAmt());
        coinOrderExtPO.setReceiveCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
        coinOrderExtPO.setExName(orderDO.getExName());
        coinOrderExtPO.setSwapType(orderDO.getSwapType());
        coinOrderExtPO.setDetailState(orderDO.getDetailState().getCode());
        coinOrderExtPO.setReceiveSwftAmt(orderDO.getReceiveSwftAmt());
        coinOrderExtPO.setPlatformAddr(orderDO.getPlatformAddr().getAddr());
        coinOrderExtPO.setOrderState(orderDO.getOrderState());
        coinOrderExtPO.setRefundDepositTxid(orderDO.getRefundDepositTxid());
        coinOrderExtPO.setCreateTime(orderDO.getCreateTime());
        coinOrderExtPO.setUpdateTime(orderDO.getUpdateTime());
        coinOrderExtPO.setChoiseFeeType(orderDO.getChoiseFeeType().getCode());
        coinOrderExtPO.setDepositCoinState(orderDO.getDepositCoinState());
        coinOrderExtPO.setDepositCoinFeeRate(orderDO.getDepositCoinFeeRate());
        coinOrderExtPO.setDepositCoinFeeAmt(orderDO.getDepositCoinFeeAmt());
        coinOrderExtPO.setSwftCoinFeeRate(orderDO.getSwftCoinFeeRate());
        coinOrderExtPO.setSourceFlag(orderDO.getSourceFlag());
        coinOrderExtPO.setDeveloperId(orderDO.getDeveloperId());
        coinOrderExtPO.setPlatformSource(orderDO.getPlatformSource());
        coinOrderExtPO.setFeeUsdtAmt(orderDO.getFeeUsdtAmt());
        coinOrderExtPO.setSwapUsdtAmt(orderDO.getSwapUsdtAmt());
        coinOrderExtPO.setFlag(orderDO.getFlag());
        coinOrderExtPO.setMaxCreateTime(orderDO.getEndTime());
        coinOrderExtPO.setMinCreateTime(orderDO.getStartTime());
        coinOrderExtPO.setDepositModel(orderDO.getDepositModel().getCode());
        coinOrderExtPO.setThirdPlatformId(orderDO.getThirdPlatformId());
        coinOrderExtPO.setFeeDetails(orderDO.getFeeDetails());
        coinOrderExtPO.setSlippage(orderDO.getAdvancedSlippage());
        coinOrderExtPO.setSlowmistRefundScore(orderDO.getSlowmistRefundScore());
        coinOrderExtPO.setSlowmistToScore(orderDO.getSlowmistToScore());
        if (!StringUtils.isEmpty(orderDO.getUtmSource())){
            coinOrderExtPO.setUtmSource(orderDO.getUtmSource());
        }
        return coinOrderExtPO;
    }

    public PageInfo<OrderListDO> translator2PageDO(Page<CoinOrderPO> page) {
        PageInfo<OrderListDO> pageOrderListDO = new PageInfo<>();
        pageOrderListDO.setPageNo(page.getPageNum());
        pageOrderListDO.setPageSize(page.getPageSize());
        pageOrderListDO.setTotalCount(page.getTotal());
        pageOrderListDO.setTotalPage(page.getPages());
        pageOrderListDO.setPageContent(translator2DO(page.getResult()));
        return pageOrderListDO;
    }

    public OrderListDO translator2DO(List<CoinOrderPO> coinOrderPOList) {
        OrderListDO orderListDO = new OrderListDO();
        List<OrderDO> orderDOList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(coinOrderPOList)){
            coinOrderPOList.forEach(x ->{
                OrderDO orderDO = translator2DO(x);
                orderDOList.add(orderDO);
            });
            orderListDO.setOrderDOList(orderDOList);
        }
        return orderListDO;
    }

    public OrderDO  translator2DO(CoinOrderPO x) {
        OrderDO orderDO = new OrderDO();
        if(!ObjectUtil.isEmpty(x)){
            BeanUtils.copyProperties(x, orderDO);
            orderDO.setUserDO(new UserLoginDO(x.getUserNo(), x.getEquipmentNo(), x.getSourceType(), x.getIp(), x.getPort()));
            orderDO.setChangeType(OrderDO.ChangeTypeEnum.getEnumByCode(x.getChangeType()));
            orderDO.setDetailState(OrderDO.DetailStateEnum.getEnumByCode(x.getDetailState()));
            orderDO.setChoiseFeeType(OrderDO.ChoiseFeeTypeEnum.getEnumByCode(x.getChoiseFeeType()));
            String chainFeeAmt = DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + x.getReceiveCoinCode(), managerUtils);
            orderDO.setChainFeeAmt(chainFeeAmt == null ? "0" : chainFeeAmt );
            orderDO.setFromCoinCode(new CoinDO(x.getDepositCoinCode(), x.getRefundAddr()));
            orderDO.setToCoinCode((new CoinDO(x.getReceiveCoinCode(), x.getDestinationAddr())));
            orderDO.setDepositCoinCode(new CoinDO(x.getDepositCoinCode(), x.getRefundAddr()));
            orderDO.setReceiveCoinCode(new CoinDO(x.getReceiveCoinCode(), x.getDestinationAddr()));
            orderDO.setInstantRate(x.getInstantRate());
            orderDO.setDepositTxid(x.getDepositTxid());
            orderDO.setId(x.getId());
            orderDO.setReceiveCoinAmt(x.getReceiveCoinAmt());
            orderDO.setDepositCoinFeeRate(x.getDepositCoinFeeRate());
            orderDO.setDealReceiveCoinAmt(NumberValidationUtils.add(StringUtils.isEmpty(orderDO.getReceiveCoinAmt()) ? "0" : orderDO.getReceiveCoinAmt(), StringUtils.isEmpty(orderDO.getChainFeeAmt()) ? "0" : orderDO.getChainFeeAmt() , Constants.SYS_DECIMAL_NUMBER_6));
            orderDO.setRefundDepositTxid(x.getRefundDepositTxid());
            orderDO.setDealFinishTime(x.getDealFinishTime());
            orderDO.setRefundAddr(new AddressDO(x.getRefundAddr()));
            orderDO.setDestinationAddr(new AddressDO(x.getDestinationAddr()));
            orderDO.setPlatformAddr(new AddressDO(x.getPlatformAddr()));
            orderDO.setDepositCoinState(x.getDepositCoinState());
            orderDO.setPartialSuccess(x.getPartialSuccess());
            orderDO.setDepositModel(OrderDO.DepositModelEnum.getEnumByCode(x.getDepositModel()));
            orderDO.setFeeModel(x.getFeeModel());
            //设置兑换百分比
            int count = 0;
            String limitCount = managerUtils.getRedisUtil().get(RedisKeyContants.COIN_RANGE_MAX_LIMIT);
            if(StringUtils.isEmpty(limitCount)){
                limitCount = "5";
            }
            orderDO.setPercentChange(countPercentChange(orderDO, count, limitCount));
            //设置 nft 相关
            String name = "";
            if(!ObjectUtil.isEmpty(x.getRemark())
                    && JSONUtil.isJsonObj(x.getRemark())){
                JSONObject remarkInfo = JSON.parseObject(x.getRemark());
                orderDO.setNftUrl(remarkInfo.getString("url"));
                orderDO.setPayTokenUrl(remarkInfo.getString("payTokenUrl"));
                name = remarkInfo.getString("name");
            }

            if (x.getReceiveCoinCode().equals("NFT")) {
                orderDO.setIsNft("buy");
                orderDO.setToCoinCode(new CoinDO(name));
                orderDO.setReceiveCoinCode(new CoinDO(name));
            } else if (x.getDepositCoinCode().equals("NFT")) {
                orderDO.setIsNft("sell");
                orderDO.setFromCoinCode(new CoinDO(name));
                orderDO.setDepositCoinCode(new CoinDO(name));
            }

            Optional.ofNullable(x.getChoiseFeeType())
                    .ifPresent(s -> {
                        if (s.equals(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_3.getCode())) {
                            orderDO.setFeeCoinCode(orderDO.getFromCoinCode());
                            orderDO.setFeeCoinAmt(x.getDepositCoinFeeAmt());
                        } else {
                            orderDO.setFeeCoinCode(new CoinDO(Constants.COIN_CODE_SWFTC));
                            orderDO.setFeeCoinAmt(x.getReceiveSwftAmt());
                        }
                    });

           return orderDO;
        }
        return orderDO;
    }

    private String countPercentChange(OrderDO orderDO, int count, String limitCount) {
        try {
            if (Constants.DETAIL_STATE_receive_complete.equals(orderDO.getDetailState().getCode()) && count <= Integer.valueOf(limitCount)) {
                count++;
                String receiveCoinCode = orderDO.getReceiveCoinCode().getTransferCoinCode();
                String depositCoinCode =  orderDO.getDepositCoinCode().getTransferCoinCode();
                String rate = "1";
                if (!receiveCoinCode.equals(depositCoinCode)) {
                    rate = getRate(receiveCoinCode, depositCoinCode);
                }
                if (!StringUtils.isEmpty(rate)) {
                    BigDecimal multiply = new BigDecimal(orderDO.getInstantRate()).multiply(new BigDecimal(rate));
                    List<String> notPushList = managerUtils.getApplicationUtils().getNotPushCodes();
                    if(notPushList.contains(orderDO.getDepositCoinCode().getCoinCode()) || notPushList.contains(orderDO.getReceiveCoinCode().getCoinCode())){
                        String notPushCode = orderDO.getReceiveCoinCode().getCoinCode();
                        if(notPushList.contains(orderDO.getDepositCoinCode().getCoinCode())){
                            notPushCode = orderDO.getDepositCoinCode().getCoinCode();
                        }
                        String deductRate = managerUtils.getRedisUtil().get(Constants.TRADE_DEDUCT_FEE_PRE + notPushCode);
                        if(StringUtils.isEmpty(deductRate)){
                            deductRate = "0.05";
                        }
                        multiply =  multiply.multiply(new BigDecimal((1-Double.valueOf(deductRate))));
                    }
                    String percentRate = (multiply.subtract(new BigDecimal("1"))).multiply(new BigDecimal("100")).setScale(2, RoundingMode.CEILING).toPlainString();
                    return percentRate;
                } else {
                    count--;
                }
            }
        } catch (Exception e) {
            log.error("countPercentChange has error", e);
        }
        return "";
    }

    private String getRate(String receiveCoinCode, String depositCoinCode) {
        String key = receiveCoinCode + "to" + depositCoinCode;
        String redisVal = managerUtils.getRedisUtil().get(key);
        //新汇率
        String newRate = RateUtils.getNewRate(
                receiveCoinCode,
                depositCoinCode
        );
        if(RateUtils.checkRate(redisVal, newRate, "0.05", receiveCoinCode, depositCoinCode)){
            redisVal = newRate;
        }
        if (StringUtils.isEmpty(redisVal)) {
            return "0";
        }
        JSONObject depth = JSON.parseObject(redisVal).getJSONObject("depth");
        String dealKey = managerUtils.getRedisUtil().get(RedisKeyContants.DEAL_BATCH_NO);
        if(StringUtils.isEmpty(dealKey)){
            dealKey = "3";
        }

        //modify by 郑明亮 2018年10月29日17:22:46  单个币种深度覆盖全局深度
        String depositCoinDepthKey = managerUtils.getRedisUtil().get(RedisKeyContants.DEAL_BATCH_NO+receiveCoinCode);
        if(!StringUtils.isEmpty(depositCoinDepthKey)){
            dealKey = depositCoinDepthKey;
        }
        // 汇率
        return depth == null ?"0":depth.getJSONArray(dealKey).getString(1);
    }

}
