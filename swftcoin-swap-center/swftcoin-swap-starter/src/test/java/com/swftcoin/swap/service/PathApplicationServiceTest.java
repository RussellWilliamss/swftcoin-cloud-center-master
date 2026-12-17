package com.swftcoin.swap.service;

import com.alibaba.fastjson.JSON;
import com.swftcoin.swap.api.request.path.QuoteReq;
import com.swftcoin.swap.api.request.swap.AccountExchangeReq;
import com.swftcoin.swap.api.vo.path.QuoteVO;
import com.swftcoin.swap.application.applicationservice.PathApplicationService;
import com.swftcoin.swap.application.applicationservice.SwapApplicationService;
import com.swftcoin.swap.starter.SwftcoinSwapStarterApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
public class PathApplicationServiceTest {

    @Autowired
    private PathApplicationService pathApplicationService;

//    @Test
    public void advancedSwap() throws Exception {
        String json = "{\n" +
                "    \"equipmentNo\": \"cj9uiyhhLaSY26MCIDic7QKWvQP1eecK\",\n" +
                "    \"sourceType\": \"H5\",\n" +
                "    \"userNo\": \"\",\n" +
                "    \"sessionUuid\": \"\",\n" +
                "    \"orderId\": \"\",\n" +
                "    \"sourceFlag\": \"path\",\n" +
                "    \"nftId\": \"406712467868690432\",\n" +
                "    \"platformId\": \"386405\",\n" +
                "    \"orderSide\": 1,\n" +
                "    \"coinCode\": \"BNB(BSC)\",\n" +
                "    \"fromTokenChain\": \"BSC\",\n" +
                "    \"fromAddress\": \"0x4d9dd69be09Ba79fC1cDFD27E579F7c622Bd072c\"\n" +
                "}";
        QuoteReq req = JSON.parseObject(json, QuoteReq.class);
        List<QuoteVO> quoteVOS = pathApplicationService.quote2(req);
        System.out.println(quoteVOS);

    }

}
