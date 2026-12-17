package com.swftcoin.swap.api.service;

public interface RateDubboService {

    public boolean checkRate(String oldRate, String newRate, String num, String coinA, String coinB);

    public String getNewRate(String coinA, String coinB, String depositCoinAmt);

    public String getNewRate(String coinA, String coinB);

}
