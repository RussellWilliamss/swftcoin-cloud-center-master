package com.swftcoin.swap.domain.repository;

import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoMapper;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoPO;
import com.swftcoin.swap.domain.model.user.AccountDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.translator.UserAssetsInfoTranslator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class UserAssetsInfoRepository {

    @Autowired
    private UserAssetsInfoMapper userAssetsInfoMapper;

    @Autowired
    private UserAssetsInfoTranslator userAssetsInfoTranslator ;



    public List<UserAssetsInfoDO> find(String userNo) {

        List<UserAssetsInfoPO> userAssetsInfoPO =
                Optional.ofNullable(userAssetsInfoMapper.selectByUserNo(userNo))
                        .filter(x -> !CollectionUtils.isEmpty(x))
                        .orElseGet(ArrayList::new);


        return userAssetsInfoTranslator.translator2DO(userAssetsInfoPO);
    }

    public List<UserAssetsInfoDO> find(UserLoginDO userLoginDO) {

        List<UserAssetsInfoPO> userAssetsInfoPO =
                Optional.ofNullable(userAssetsInfoMapper.selectByUserNo(userLoginDO.getUserNo()))
                        .filter(x -> !CollectionUtils.isEmpty(x))
                        .orElseGet(ArrayList::new);

        return userAssetsInfoTranslator.translator2DO(userAssetsInfoPO);
    }
}
