package com.swftcoin.swap.api.service;

public interface SpringContextDubboService {


    public Object getBean(String beanName) throws InterruptedException;

    public Object getBean(String beanName, String coinCode) throws InterruptedException;

}
