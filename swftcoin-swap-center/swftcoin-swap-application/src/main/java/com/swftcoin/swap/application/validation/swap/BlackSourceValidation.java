package com.swftcoin.swap.application.validation.swap;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ExchangeUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
@Order(0)
public class BlackSourceValidation implements SwapValidation{

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;



    @Override
    public void verify(OrderDO orderDO) {
        log.info("BlackSourceValidation.verify begin, orderId is {}", orderDO.getOrderId());
        String sourceFlag = orderDO.getSourceFlag();
        if(!ObjectUtil.isEmpty(sourceFlag)) {
            String blackSource = swapApplicationUtils.getBlackSource();
            if (!ObjectUtil.isEmpty(blackSource)) {
                List<String> blackSourceList = Arrays.asList(blackSource.split(","));
                if (blackSourceList.contains(sourceFlag)) {
                    throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                }
            }

            // 渠道黑名单检验 支持通配符*
            String value = DataUtils.getConfig(Constants.BLACKLIST_THIRD_PARTY);
            if (!ObjectUtil.isEmpty(value)) {
                List<String> flags = Arrays.asList(value.split(","));
                for (String flag : flags) {
                    if (flag.contains("*")) {
                        String[] ps = flag.split("\\*");
                        if (flag.indexOf("*") == 0) {
                            if (sourceFlag.endsWith(ps[1])) {
                                throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                            }
                        }
                        if (flag.indexOf("*") == flag.length() - 1) {
                            if (sourceFlag.startsWith(ps[0])) {
                                throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                            }
                        }
                        if (sourceFlag.startsWith(ps[0]) && sourceFlag.endsWith(ps[1])) {
                            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                        }
                    }
                    if (flags.contains(sourceFlag)) {
                        throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                    }
                }
            }
        }
//        xrpBlackListAddress(orderDO);
        log.info("BlackSourceValidation.verify end, orderId is {}", orderDO.getOrderId());
    }

    private void xrpBlackListAddress(OrderDO orderDO){
        // 接口挂了 注释调用
        try {
            String depositCoinCode = ExchangeUtils.transferCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            String receiveCoinCode = ExchangeUtils.transferCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
            if (Constants.COIN_CODE_XRP.equals(receiveCoinCode) || Constants.COIN_CODE_XRP.equals(depositCoinCode)) {
                String xrpBlackListUrl = swapApplicationUtils.getXrpBlackListUrl();
                String xrpApiKey = swapApplicationUtils.getXrpApiKey();
                if (!StringUtils.isEmpty(xrpBlackListUrl) && !StringUtils.isEmpty(xrpApiKey)) {
                    String address = null;
                    if (Constants.COIN_CODE_XRP.equals(receiveCoinCode)) {
                        address = orderDO.getDestinationAddr().getAddr();
                    } else {
                        address = orderDO.getRefundAddr().getAddr();
                    }
                    if (address.contains("#")) {
                        String[] split = address.split("#");
                        address = split[0];
                    }
                    String result = HttpRequest.get(xrpBlackListUrl + address).header("x-api-key", xrpApiKey).timeout(500).execute().body();
                    JSONObject object = JSONObject.parseObject(result);
                    if (object.containsKey("status")) {
                        Integer status = (Integer) object.get("status");
                        if (status == 2 || status == 3) {
                            log.info("BlackSourceValidation.verify error, orderId is {}", orderDO.getOrderId());
                            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.info("BlackSourceValidation.is error, orderId is {}, Exception is {}", orderDO.getOrderId(), e.getMessage());
        }
    }
}
