package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.configParam.ConfigParamExtPO;
import com.swftcoin.db.dao.configParam.ConfigParamMapper;
import com.swftcoin.db.dao.configParam.ConfigParamPO;
import com.swftcoin.db.dao.userPrivate.UserPrivateMapper;
import com.swftcoin.db.dao.userPrivate.UserPrivatePO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.swap.QueryOrderWithDate;
import com.swftcoin.swap.api.vo.swap.QueryChainFeeVO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.user.UserConfigDo;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
public class ConfigDomainService {


    @Autowired
    private ConfigParamMapper configParamMapper;

    @Autowired
    private UserPrivateMapper userPrivateMapper;


    public List<ConfigParamPO> queryChainFeeList(CoinDO coinDO) {

        ConfigParamExtPO configParamExtPO = new ConfigParamExtPO();

        if(ObjectUtil.isEmpty(coinDO) || ObjectUtil.isEmpty(coinDO.getCoinCode())){
            configParamExtPO.setConfigCodeLike("FEE_AMT_MIN_%");
        }else {
            coinDO.convertUsdtOmni().checkOnline(ResponseErrorCodeEnum.COIN_NOT_EXIST);
            configParamExtPO.setConfigCode("FEE_AMT_MIN_" + coinDO.getCoinCode());
        }


        return configParamMapper.selectByParams(configParamExtPO);
    }

    public List<QueryChainFeeVO> buildQueryChainFeeVO(List<ConfigParamPO> configParamPOs) {

        List<QueryChainFeeVO> list = new ArrayList<>();
        Optional.ofNullable(configParamPOs)
                .ifPresent(configParamPOList -> configParamPOList.forEach(x ->{
                    QueryChainFeeVO vo = new QueryChainFeeVO();
                    vo.setCoinCode(x.getConfigCode().replaceAll("FEE_AMT_MIN_", ""));
                    vo.setChainFee(x.getConfigValue());
                    list.add(vo);
                }));

        return list;
    }

    public String queryChainByConfig(String source) {
        if(!source.equals("small")&&!source.equals("path")&&!source.equals("widget")&&!source.equals("")){
            throw new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_BE_EMPTY);
        }
        String sortord ="";
        if(source.equals("path")){
            ConfigParamPO pathSortord = configParamMapper.selectByConfigCode(Constants.PATH_SWAP_SUBAREA_SORTORD);
            sortord=pathSortord.getConfigValue();
        }else if (source.equals("small")) {
            ConfigParamPO smallSortord = configParamMapper.selectByConfigCode(Constants.SMALL_AMOUNT_PLATFORM_SCAN_CONFIRM);
            ConfigParamPO widgetSortord = configParamMapper.selectByConfigCode(Constants.WIDGET_PATH_SWAP_SUBAREA_SORTORD);
            JSONArray resp = new JSONArray();
            Set<String> smallKey = JSON.parseObject(smallSortord.getConfigValue()).keySet();
            JSONArray widgetObject = JSON.parseArray(widgetSortord.getConfigValue());
            for (int i = 0; i < widgetObject.size(); i++) {
                JSONObject o = widgetObject.getJSONObject(i);
                if (smallKey.contains(o.getString("chain"))) {
                    resp.add(o);
                }
            }
            sortord = resp.toJSONString();
        } else{
            ConfigParamPO widgetSortord = configParamMapper.selectByConfigCode(Constants.WIDGET_PATH_SWAP_SUBAREA_SORTORD);
            sortord = widgetSortord.getConfigValue();
        }
        return sortord;
    }

    //检验签名
    public void signatureVerification(QueryOrderWithDate req, UserLoginDO userDO) {
        boolean condition = false;
        UserPrivatePO userPrivatePO = userPrivateMapper.findByUserNo(userDO.getUserNo());
        if (userPrivatePO != null){
            condition = true;
        }

//        ConfigParamExtPO extPO = new ConfigParamExtPO();
//        extPO.setConfigCodeLike(Constants.CHANNEL_ID + "%");
//        List<ConfigParamPO> configParamPOS = configParamMapper.selectByParams(extPO);
//        List<UserConfigDo> userDos = configParamPOS.stream()
//                .map(v -> JSON.parseObject(v.getConfigValue(), UserConfigDo.class))
//                .collect(Collectors.toList());
//        for (UserConfigDo user : userDos) {
//            if (userDO.getUserNo().equals(user.getUserNo())){
//                condition = true;
//                break;
//            }
//        }

        BusinessException.thorwExceptionIfFalse(condition, ResponseErrorCodeEnum.CODE245);
    }
}
