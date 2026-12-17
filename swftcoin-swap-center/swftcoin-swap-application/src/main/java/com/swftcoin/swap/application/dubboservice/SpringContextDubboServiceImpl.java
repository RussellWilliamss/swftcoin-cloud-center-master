package com.swftcoin.swap.application.dubboservice;

import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.service.BlockChainDubboService;
import com.swftcoin.swap.api.service.SpringContextDubboService;
import com.swftcoin.swap.infrastructure.utils.SpringContextUtil;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

@Component
@DubboService(timeout = 30000, retries = 0, version = "1.0.0", interfaceClass = SpringContextDubboService.class)
public class SpringContextDubboServiceImpl implements SpringContextDubboService {


    @Override
    public Object getBean(String beanName) throws InterruptedException {
        BusinessException.thorwExceptionIfEmpty(beanName);
        return SpringContextUtil.getBean(beanName);
    }

    @Override
    public Object getBean(String beanName, String coinCode) throws InterruptedException {
        BusinessException.thorwExceptionIfEmpty(beanName, coinCode);
        return SpringContextUtil.getBean(beanName, coinCode);
    }
}
