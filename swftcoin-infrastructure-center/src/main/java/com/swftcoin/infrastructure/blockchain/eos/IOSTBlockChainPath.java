package com.swftcoin.infrastructure.blockchain.eos;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author 王晓正
 * @Data 2018/11/26 10:48
 */
@Component
public class IOSTBlockChainPath extends VAULTABlockChainPath{
    @Override
    @Value("${blockchain.iost.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.iost.confirm}")
    public void setConfirm(String confirm) {
        super.setConfirm(confirm);

    }

}
