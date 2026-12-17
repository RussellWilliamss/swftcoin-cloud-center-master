package com.swftcoin.swap.domain.model.user;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import lombok.Data;

import java.util.Date;

/**
 * 用户资产模型
 */
@Data
public class UserAssetsInfoDO {

    private Long id;

    private String userNo;

    private CoinDO currencyType;

    private String walletType;

    private String walletAccount;

    private String currencyAddress;

    private String totalAmount;

    private String availableAmount;

    //折合 usdt 价格
    private String usdtAmount;

    //折合 usdt 价格
    private String swftcAmount;

    private String freezeAmount;

    private String label;

    private Integer flag;


    public String getCoinCode() {
        return currencyType.getCoinCode();
    }
}
