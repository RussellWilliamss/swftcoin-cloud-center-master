package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.repository.UserAssetsInfoRepository;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserDomainService {



    @Autowired
    private UserAssetsInfoRepository userAssetsInfoRepository;

    @Autowired
    private ManagerUtils managerUtils;



    public Map<String, UserAssetsInfoDO> queryUserAssetsInfoMap(UserLoginDO userDO) {
        List<UserAssetsInfoDO> userAssetsInfoDOList = new ArrayList<>();

        if(!ObjectUtil.isEmpty(userDO)
                && userDO.isLogin()){

            userAssetsInfoDOList = userAssetsInfoRepository.find(userDO.getUserNo());
        }

        return userAssetsInfoDOList.stream().
                collect(Collectors.toMap(UserAssetsInfoDO::getCoinCode, Function.identity()));
    }
}
