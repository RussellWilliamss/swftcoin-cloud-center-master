package com.swftcoin.swap.domain.translator;

import cn.hutool.core.bean.BeanUtil;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoPO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class UserAssetsInfoTranslator {


    public List<UserAssetsInfoDO> translator2DO(List<UserAssetsInfoPO> userAssetsInfoPO) {
        List<UserAssetsInfoDO> userAssetsInfoDOList = new ArrayList<>();

        Optional.ofNullable(userAssetsInfoPO)
                .ifPresent(u ->u.forEach(x ->{
                    UserAssetsInfoDO userAssetsInfoDO = new UserAssetsInfoDO();

                    userAssetsInfoDO.setId(x.getId());
                    userAssetsInfoDO.setUserNo(x.getUserNo());
                    userAssetsInfoDO.setCurrencyType(new CoinDO(x.getCurrencyType()));
                    userAssetsInfoDO.setWalletType(x.getWalletType());
                    userAssetsInfoDO.setWalletAccount(x.getWalletAccount());
                    userAssetsInfoDO.setCurrencyAddress(x.getCurrencyAddress());
                    userAssetsInfoDO.setTotalAmount(x.getTotalAmount());
                    userAssetsInfoDO.setAvailableAmount(x.getAvailableAmount());
                    userAssetsInfoDO.setFreezeAmount(x.getFreezeAmount());
                    userAssetsInfoDO.setLabel(x.getLabel());
                    userAssetsInfoDO.setFlag(x.getFlag());
                    userAssetsInfoDOList.add(userAssetsInfoDO);
                }));
        return userAssetsInfoDOList;
    }
}
