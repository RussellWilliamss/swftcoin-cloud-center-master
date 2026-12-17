package com.swftcoin.infrastructure.blockchain.eos;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author 王晓正
 * @Data 2018/11/26 10:48
 */
@Component
public class UCTTBlockChainPath extends VAULTABlockChainPath{
    @Override
    @Value("${blockchain.uctt.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public static void main(String[] args) {
        System.out.println();
    }

}
