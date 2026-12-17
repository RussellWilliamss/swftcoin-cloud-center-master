package com.swftcoin.swap.application.dubboservice;

import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.service.BlockChainDubboService;
import com.swftcoin.swap.api.service.ContextBeanDubboService;
import com.swftcoin.swap.infrastructure.utils.ContextBeanUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;


@Component
@DubboService(timeout = 30000, retries = 0, version = "1.0.0", interfaceClass = ContextBeanDubboService.class)
public class ContextBeanDubboServiceImpl implements ContextBeanDubboService {


    @Override
    public String formatBaseAccountMethodName(String coinName) {
        BusinessException.thorwExceptionIfEmpty(coinName);
        return ContextBeanUtils.formatBaseAccountMethodName(coinName);
    }

    @Override
    public String formatBlockChainPathBeanName(String coinName) {
        BusinessException.thorwExceptionIfEmpty(coinName);
        return ContextBeanUtils.formatBlockChainPathBeanName(coinName);
    }

    @Override
    public String revertBlockChainPathCoinCode(String coinName) {
        BusinessException.thorwExceptionIfEmpty(coinName);
        return ContextBeanUtils.revertBlockChainPathCoinCode(coinName);
    }
}
