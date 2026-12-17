package com.swftcoin.swap.init;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.assetsCmcInfo.AssetsCmcInfoMapper;
import com.swftcoin.db.dao.assetsCmcInfo.AssetsCmcInfoPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.marketCmcCoinInfo.MarketCmcCoinInfoExtPO;
import com.swftcoin.db.dao.marketCmcCoinInfo.MarketCmcCoinInfoPO;
import com.swftcoin.db.dao.marketCoinInfo.MarketCoinInfoExtPO;
import com.swftcoin.db.dao.marketCoinInfo.MarketCoinInfoPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressExtPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressMapper;
import com.swftcoin.db.dao.platformAddress.PlatformAddressPO;
import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.swap.infrastructure.utils.BlockChainUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.starter.SwftcoinSwapStarterApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
public class InitPlatform {


    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private PlatformAddressMapper platformAddressMapper;



//    @Test
    public void initPlatformAddress() throws Exception {

        for (int i = 0; i < 200; i++) {
            BaseChainModel baseModel = BlockChainUtils.getBaseModel();
            String url = "http://cloud1.swftc.net:8788/tronApi/getNewAddress";
            String label = UUID.randomUUID().toString();
            JSONObject params = new JSONObject();
            params.put("serialNo", baseModel.getSerialNo());
            params.put("timeStamp", baseModel.getTimeStamp());
            params.put("channelNo", baseModel.getChannelNo());
            params.put("sign", baseModel.getSign());
            params.put("tradeType", baseModel.getTradeType());
            params.put("account", label);
            params.put("label", label);
            String result = HttpUtil.post(url, params.toJSONString());
            JSONObject jsonObject = JSON.parseObject(result);

            if(!ObjectUtil.isEmpty(jsonObject) && !ObjectUtil.isEmpty(jsonObject.getString("data")) ){
                PlatformAddressPO platformAddressPO = new PlatformAddressPO();
                platformAddressPO.setCoinCode("USDT(TRON)");
                platformAddressPO.setLabel(label);
                platformAddressPO.setAddress(jsonObject.getString("data"));
                platformAddressPO.setBalance("0");
                platformAddressPO.setIsAvail("Y");
                platformAddressPO.setIsUsed("Y");
                platformAddressPO.setCreateTime(new Date());
                platformAddressPO.setUpdateTime(new Date());
                platformAddressMapper.insertSelective(platformAddressPO);
                System.out.println(i);
            }
        }

    }


//    @Test
    public void test2() throws Exception {



        PlatformAddressExtPO po = new PlatformAddressExtPO();
        po.setCoinCode("DYDX(ERC20)");
        po.setIsUsed("Y");
        List<PlatformAddressPO> platformAddressPOS = platformAddressMapper.selectByParams(po);
        for (PlatformAddressPO platformAddressPO : platformAddressPOS) {
            PlatformAddressPO params = new PlatformAddressPO();
            params.setId(platformAddressPO.getId());
            params.setIsUsed("N");
            platformAddressMapper.updateByPrimaryKeySelective(params);
        }


        for (int i = 0; i < 100; i++) {
            BaseChainModel baseModel = BlockChainUtils.getBaseModel();
            String url = "http://cloud1.swftc.net:8788/ethApi/getNewAddress";
            String label = UUID.randomUUID().toString();
            JSONObject params = new JSONObject();
            params.put("serialNo", baseModel.getSerialNo());
            params.put("timeStamp", baseModel.getTimeStamp());
            params.put("channelNo", baseModel.getChannelNo());
            params.put("sign", baseModel.getSign());
            params.put("tradeType", baseModel.getTradeType());
            params.put("account", label);
            params.put("label", label);
            String result = HttpUtil.post(url, params.toJSONString());
            JSONObject jsonObject = JSON.parseObject(result);

            if(!ObjectUtil.isEmpty(jsonObject) && !ObjectUtil.isEmpty(jsonObject.getString("data")) ){
                PlatformAddressPO platformAddressPO = new PlatformAddressPO();
                platformAddressPO.setCoinCode("DYDX(ERC20)");
                platformAddressPO.setLabel(label);
                platformAddressPO.setAddress(jsonObject.getString("data"));
                platformAddressPO.setBalance("0");
                platformAddressPO.setIsAvail("Y");
                platformAddressPO.setIsUsed("Y");
                platformAddressPO.setCreateTime(new Date());
                platformAddressPO.setUpdateTime(new Date());
                platformAddressMapper.insertSelective(platformAddressPO);
                System.out.println(i);
            }
        }

        System.out.println();
    }


}
