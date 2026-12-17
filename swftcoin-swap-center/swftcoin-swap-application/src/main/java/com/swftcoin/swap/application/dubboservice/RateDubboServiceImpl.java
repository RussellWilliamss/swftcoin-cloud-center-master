package com.swftcoin.swap.application.dubboservice;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.service.ExchangeDubboService;
import com.swftcoin.swap.api.service.RateDubboService;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

@Component
@DubboService(timeout = 30000, retries = 0, version = "1.0.0", interfaceClass = RateDubboService.class)
public class RateDubboServiceImpl implements RateDubboService {


    @Override
    public boolean checkRate(String oldRate, String newRate, String num, String coinA, String coinB) {

        return RateUtils.checkRate(oldRate, newRate, num, coinA, coinB);
    }

    @Override
    public String getNewRate(String coinA, String coinB) {
        BusinessException.thorwExceptionIfEmpty(coinA, coinB);

        return RateUtils.getNewRate(coinA, coinB);
    }

    @Override
    public String getNewRate(String coinA, String coinB, String depositCoinAmt) {
        BusinessException.thorwExceptionIfEmpty(coinA, coinB, depositCoinAmt);

        return RateUtils.getNewRate(coinA, coinB, depositCoinAmt, "swft-simple");
    }
}
