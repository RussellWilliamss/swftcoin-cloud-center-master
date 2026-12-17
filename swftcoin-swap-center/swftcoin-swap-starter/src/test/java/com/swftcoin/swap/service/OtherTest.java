package com.swftcoin.swap.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.blacklist.BlacklistMapper;
import com.swftcoin.db.dao.blacklist.BlacklistPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressExtPO;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressPO;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletMapper;
import com.swftcoin.db.dao.nftBaseWallet.NftBaseWalletPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressExtPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressMapper;
import com.swftcoin.db.dao.platformAddress.PlatformAddressPO;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSpareExtPO;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSpareMapper;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSparePO;
import com.swftcoin.db.dao.platformNonreusableAddress.PlatformNonreusableAddressExtPO;
import com.swftcoin.db.dao.platformNonreusableAddress.PlatformNonreusableAddressMapper;
import com.swftcoin.db.dao.platformNonreusableAddress.PlatformNonreusableAddressPO;
import com.swftcoin.db.dao.userAccountExSub.UserAccountExSubExtPO;
import com.swftcoin.db.dao.userAccountExSub.UserAccountExSubMapper;
import com.swftcoin.db.dao.userAccountExSub.UserAccountExSubPO;
import com.swftcoin.db.dao.userExSubAddr.UserExSubAddrExtPO;
import com.swftcoin.db.dao.userExSubAddr.UserExSubAddrMapper;
import com.swftcoin.db.dao.userExSubAddr.UserExSubAddrPO;
import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.CommonSwapReq;
import com.swftcoin.swap.infrastructure.client.path.req.MultiQuoteReq;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftItemReq;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftPlatformReq;
import com.swftcoin.swap.infrastructure.client.path.resp.CommonSwapResp;
import com.swftcoin.swap.infrastructure.utils.*;
import com.swftcoin.swap.starter.SwftcoinSwapStarterApplication;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
@Slf4j
public class OtherTest {

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private NftBaseWalletMapper nftBaseWalletMapper;

    @Autowired
    private PlatformAddressMapper platformAddressMapper;

    @Autowired
    private PlatformNonreusableAddressMapper platformNonreusableAddressMapper;

    @Autowired
    private UserExSubAddrMapper userExSubAddrMapper;

    @Autowired
    private UserAccountExSubMapper userAccountExSubMapper;

    @Autowired
    private BlacklistMapper blacklistMapper;




    //    @Test
    public void test() throws Exception {
//
        for (int i = 0; i < 1000; i++) {
            try {
                String s = UUID.randomUUID().toString();
                BaseChainModel baseModel = getBaseModel();

                JSONObject reqJson =  JSON.parseObject(JSON.toJSONString(baseModel));
                reqJson.put("label", s);
                String res = HttpUtil.post("http://cloud1.swftc.net:8788/ethApi/getNewAddress", reqJson.toJSONString());
                JSONObject jsonObject = JSON.parseObject(res);
                if(ObjectUtil.isEmpty(jsonObject) || !jsonObject.getString("resCode").equals("888")){
                    continue;
                }
                String data = jsonObject.getString("data");
                System.out.println("INSERT INTO `swftcoin`.`platform_address_spare` (`coin_series`, `address`, `label`, `is_used`) VALUES ('ETH', '"+data+"', '"+s+"', 'Y');\n");

            } catch (Exception e) {
                log.error("getNewAddress has error ", e);
            }
        }

        System.out.println("ok");


    }


//    @Test
    public void test2() throws Exception {
//        PlatformAddressSpareMapper spareMapper = ServiceUtilMS.getManagerUtils().getPlatformAddressSpareMapper();
//
//        PlatformAddressSpareExtPO po = new PlatformAddressSpareExtPO();
//        po.setCoinSeries("TRX");
//        po.setOrderBy("id ASC");
//        po.setIsUsed(Constants.FLAG_N);
//        List<PlatformAddressSparePO> spareList = spareMapper.selectByList(po);
//        System.out.println(spareList);

        JSONObject params = new JSONObject();
        params.put("coinAmount", "1000000");
        params.put("inputTokenContract", "EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v");
        params.put("inputTokenDecimal", "6");
        params.put("outTokenContract", "Es9vMFrzaCERmJfrF4H2FYD4KCoNkY11McCe8BenwNYB");
        params.put("outTokenDecimal", "6");
        params.put("privateKey", "4jEzHLYNunpNxa6D27af1c6pkPcG1v2XrD6WU5nrVxwbJ2y9c8qtAJBGJKx6JND46CidxrNEVghsxbnW9igMjj6G");

        String post = HttpUtil.post("8.219.40.82:8001/raydium/quote", params);
        System.out.println();

    }
//    @Test
    public void test3() throws Exception {
        List<String> list = new ArrayList<>();
        list.add("POLYGON");
        list.add("OKExChain");
        list.add("FTM");
        list.add("ETHW");
        list.add("ETHF");
        list.add("ETH");
        list.add("BSC");
        list.add("AVAXC");
        list.add("ARB");

        list.forEach(x ->{
            CoinListExtPO coinListPO = new CoinListExtPO();
            coinListPO.setMainNetwork(x);
            coinListPO.setIsAvailable("Y");
            coinListPO.setIsSupportAdvanced("Y");

            List<CoinListPO> coinListPOS = managerUtils.getCoinListMapper().selectByParams(coinListPO);
            coinListPOS.forEach(item -> {
                NftBaseWalletPO record = new NftBaseWalletPO();
                record.setCoinCode(item.getCoinCode());
                record.setAddress("0xee9abec5e9810b3c749a8e77d529521b32430cb4");
                record.setLabel("ade22952-a484-4a4e-8a82-9fd6d4e5251f");
                record.setBalance("0");
                record.setCreateTime(new Date());
                record.setUpdateTime(new Date());
                try {
                    nftBaseWalletMapper.insertSelective(record);
                } catch (Exception exception) {
                    log.error("has error , " + exception);
                }
            });
        });
        System.out.println();
    }


//    @Test
    public void test4() throws Exception {
        UserAccountExSubExtPO userAccountExSubExtPO = new UserAccountExSubExtPO();
        userAccountExSubExtPO.setExName("binance004");
        userAccountExSubExtPO.setUserNoNotEmpty(true);
        List<UserAccountExSubPO> userAccountExSubPOS = userAccountExSubMapper.selectByParams(userAccountExSubExtPO);

        List<String> evmTokenList = CoinListUtils.getEvmTokenList();
        for (int i = 0; i < userAccountExSubPOS.size(); i++) {

//            System.out.println(i);
            UserAccountExSubPO userAccountExSubPO = userAccountExSubPOS.get(i);
            UserExSubAddrExtPO userExSubAddrExtPO = new UserExSubAddrExtPO();
            userExSubAddrExtPO.setUserNo(userAccountExSubPO.getUserNo());
            userExSubAddrExtPO.setExName("binance004");
            List<UserExSubAddrPO> userExSubAddrPOS = userExSubAddrMapper.selectByParams(userExSubAddrExtPO);
            for (UserExSubAddrPO userExSubAddrPO : userExSubAddrPOS) {
                if(!evmTokenList.contains(userExSubAddrPO.getCoinCode())){
                    continue;
                }

                String coinCode = userExSubAddrPO.getCoinCode();
                String userAddress = userExSubAddrPO.getUserAddress();
                try {
                    JSONObject params = new JSONObject();
                    params.put("exchange", "binance004");
                    params.put("currency", coinCode);
                    params.put("email", userAccountExSubPO.getSubAccountName());
                    params.put("key", "dkGSA$&7812Ada11dsada");

                    String post = HttpUtil.post("http://tradetest.swftc.net:8891/get_sub_deposit_address", params.toJSONString());
                    if(ObjectUtil.isEmpty(post)){
                        System.out.println("获取交易所地址失败, userNo is " + userExSubAddrPO.getUserNo() +" , sub_account_name is "+ userAccountExSubPO.getSubAccountName() + " coinCode is " + coinCode);
                    }
                    JSONObject jsonObject = JSON.parseObject(post);
                    String address = jsonObject.getString("address");
                    if(ObjectUtil.isEmpty(address)){
                        System.out.println("获取交易所地址失败, userNo is " + userExSubAddrPO.getUserNo() +" , sub_account_name is "+ userAccountExSubPO.getSubAccountName() + " coinCode is " + coinCode);
                    }

                    if(!userAddress.equalsIgnoreCase(address)){
                        System.out.println("交易所地址匹配失败, userNo is " + userExSubAddrPO.getUserNo() +" , sub_account_name is "+ userAccountExSubPO.getSubAccountName() + " coinCode is " + coinCode);
                    }
                } catch (Exception e) {
                    log.info("出现异常, userNo is {}, sub_account_name is {}, coinCode is {} ", userExSubAddrPO.getUserNo(), userAccountExSubPO.getSubAccountName(), coinCode, e);
                }
            }
        }

        System.out.println("结束");

    }



//    @Test
    public void test5() throws Exception {
        String filePath = "C:\\Users\\98254\\Downloads\\address.txt"; // 替换为你的文件路径

        try {
            Path path = Paths.get(filePath);
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {
                System.out.println(line);
                String address = line.replace(",", "");
                BlacklistPO po = new BlacklistPO();
                po.setType("address");
                po.setContent(address);
                po.setIsIntercept(Constants.FLAG_Y);
                List<BlacklistPO> list = managerUtils.getBlacklistMapper().selectByParams(po);

                if(CollectionUtils.isEmpty(list)){
                    BlacklistPO record = new BlacklistPO();
                    record.setContent(address);
                    record.setType("address");
                    record.setAddTime(new Date());
                    record.setDetail("备注sui被盗");
                    record.setAddType("BLACK-SWFT");
                    record.setIsIntercept("Y");
                    record.setCreateTime(new Date());
                    record.setUpdateTime(new Date());
                    blacklistMapper.insertSelective(record);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }


//    @Test
    public void test6() throws Exception {
        ContractPlatformAddressExtPO contractPlatformAddressExtPO = new ContractPlatformAddressExtPO();

        contractPlatformAddressExtPO.setIsAvail("n");
        contractPlatformAddressExtPO.setMainnet("ETH");
        List<ContractPlatformAddressPO> contractPlatformAddressPOS = managerUtils.getContractPlatformAddressMapper().selectByParams(contractPlatformAddressExtPO);


        for (int i = 0; i < contractPlatformAddressPOS.size(); i++) {
            try {

                ContractPlatformAddressPO contractPlatformAddressPO = contractPlatformAddressPOS.get(i);

                String s = BlockChainUtils.sendCoinByAddress("ETH",
                        contractPlatformAddressPO.getAddress(),
                        contractPlatformAddressPO.getAddress(),
                        contractPlatformAddressPO.getAddress(),
                        "0",
                        "");

                System.out.println();
            } catch (Exception e) {
                log.error("test6 has error", e);
            }

        }

        System.out.println();
    }



    /**
     * 基本模型
     *
     * @return
     */
    public static BaseChainModel getBaseModel() throws NoSuchAlgorithmException {
        String timeStamp = new Date().getTime() + "";
        String serialNo = ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainChannelNo() + timeStamp;
        // 生成sign
        String sign = SignatureUtil.getMD5Str(serialNo +  ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainPrivateKey());
        return new BaseChainModel(serialNo, timeStamp,  ServiceUtilMS.getManagerUtils().getApplicationUtils().getChainChannelNo(), sign);
    }
}
