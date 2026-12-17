package com.swftcoin.swap.api.service;

public interface ContextBeanDubboService {

    public String formatBaseAccountMethodName(String coinName);

    public String formatBlockChainPathBeanName(String coinName);

    public String revertBlockChainPathCoinCode(String coinName);

}
