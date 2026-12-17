package com.swftcoin.swap.application.dubboservice;

import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.service.ContextBeanDubboService;
import com.swftcoin.swap.api.service.ExchangeDubboService;
import com.swftcoin.swap.infrastructure.utils.ExchangeUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;


@Component
@DubboService(timeout = 30000, retries = 0, version = "1.0.0", interfaceClass = ExchangeDubboService.class)
public class ExchangeDubboServiceImpl implements ExchangeDubboService {


    @Override
    public String transferCoinCode(String coinCode) {
        BusinessException.thorwExceptionIfEmpty(coinCode);
        return ExchangeUtils.transferCoinCode(coinCode);
    }
}
