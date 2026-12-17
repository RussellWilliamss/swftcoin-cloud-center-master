package com.swftcoin.swap.infrastructure.converter.base;


import com.swftcoin.infrastructure.common.CoinTypeEnum;



public interface ApiConverterInterface {

    CoinTypeEnum getCoinType();


    /**
     * 获取hash详情
     * @param hash
     * @return
     * @throws Exception
     */
    String getTransactionById(String hash);

}
