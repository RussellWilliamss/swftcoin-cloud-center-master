package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

/**
 * @author hk
 * @date 2021/1/18
 * THETA---在咱们的软件中，找不到的一些新的币，
 **/
@Component
public class THETABlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType(){
        return "THETA";
    }
    @Override
    public String getAddressRegex(){
        //THETA 的地址规则-及时处理公司binance-coininfo-正则-中可以找到
        return "^(0x)[0-9A-Fa-f]{40}$";
    }
}
