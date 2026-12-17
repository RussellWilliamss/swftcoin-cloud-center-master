package com.swftcoin.swap.application.bizFilter.swap;

import java.util.Map;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.order.MarketInfoDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.CoinBalanceUtils;
import com.swftcoin.swap.infrastructure.utils.CoinPriceUtils;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@Slf4j
@Order(1)
public class CoinMarketFilter implements SwapBizFilter<OrderDO> {

    @Autowired
    private RedisUtil redisUtil;



    @Override
    public void filter(OrderDO orderDO) {
        try {
            log.info("CoinMarketFilter.filter begin, orderId is {}", orderDO.getOrderId());
            double depAmt = Double.parseDouble(orderDO.getDepositCoinAmt());
            String depositCoinParam = orderDO.getDepositCoinCode().getTransferCoinCode();
            String receiveCoinParam = orderDO.getReceiveCoinCode().getTransferCoinCode();
            String receiveBalance = redisUtil.get(receiveCoinParam.toLowerCase() + "_eth_balance");

            //获取汇率相关
            MarketInfoDO marketInfoDO = new MarketInfoDO(orderDO, orderDO.getRefundAddr().getAddr());
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(marketInfoDO), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

            // 是否符合最大和最小值
            double limitAmt = 0;
            BusinessException.thorwExceptionIfTrue(depAmt <= 0, ResponseErrorCodeEnum.DEPOSIT_AMT_INVALID);

            double min = Double.parseDouble(marketInfoDO.getDepositMin());
            double max = Double.parseDouble(marketInfoDO.getDepositMax());

            if (depAmt < (min + limitAmt) || depAmt > max) {
                log.warn("{DepositCoinAmt is too large or too small} Param is " + orderDO);
                throw new BusinessException(ResponseErrorCodeEnum.DEPOSIT_AMT_OUT_RANGE.getCode(),
                        ResponseErrorCodeEnum.DEPOSIT_AMT_OUT_RANGE.getMsg() + "[" + (min + limitAmt) + "," + max + "]");
            }

            //判断走banncor的币是否符合深度，不符合直接停止下单操作
            if(!DataUtils.orEquals(depositCoinParam, Constants.COIN_CODE_BTC,Constants.COIN_CODE_USDT)){
                String depositBalance = redisUtil.get(depositCoinParam + "_balance");
                BusinessException.thorwExceptionIfTrue(
                        !StringUtils.isEmpty(depositBalance) && NumberValidationUtils.compare(depositBalance, orderDO.getDepositCoinAmt()) < 0,
                        ResponseErrorCodeEnum.COIN_NOT_EXIST);
            }

            if (!StringUtils.isEmpty(receiveBalance)) {
                Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
                //将收到的币种转换成可兑换成eth的数量，判断下余额是否满足下单条件
                String equalsEthAmt = CoinBalanceUtils.transferCoinBalance(priceMap, receiveCoinParam, Constants.COIN_CODE_ETH, depAmt * Double.parseDouble(marketInfoDO.getInstantRate())+"");
                BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(receiveBalance, equalsEthAmt) < 0, ResponseErrorCodeEnum.RECEIVE_COIN_NOT_SALE);
            }

            //赋值
            orderDO.setMarketInfoDO(marketInfoDO);
            log.info("CoinMarketFilter.filter end, orderId is {}", orderDO.getOrderId());
        }catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("CoinMarketValidation.verify orderId is {}, has error", orderDO.getOrderId(), e);
            throw e;
        }
    }
}
