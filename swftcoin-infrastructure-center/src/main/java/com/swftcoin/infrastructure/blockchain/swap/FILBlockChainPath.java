package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

/**
 * @author hk
 * @date 2021/1/18
 *                  FIL--新币开通交易所模式
 **/
@Component
public class FILBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType(){
        return "FIL";
    }
    @Override
    public String getAddressRegex(){
        //FIL 的地址规则-及时处理公司binance-coininfo-正则-中可以找到
        return "^f[1-4][a-z0-9]+$";
    }
}
