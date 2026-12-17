package com.swftcoin.swap.web.controller;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.application.aspect.RequestLimit;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.infrastructure.utils.BlacklistUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api(tags = "sswap相关接口")
@Slf4j
@RestController
@RequestMapping("/bridgers2")
public class Bridgers2Controller {


    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;



    @ApiOperation(value = "sswap询价接口")
    @PostMapping(value = "/quote")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String quote(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getBridgers2Url()+"/api/sswap/quote", param);
        return s;
    }


    @ApiOperation(value = "sswap下单接口")
    @PostMapping(value = "/swap")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String swap(@RequestBody JSONObject param) {
        //校验黑名单
        if (BlacklistUtils.checkAddr(param.get("toAddress").toString(), managerUtils)
                || BlacklistUtils.checkAddr(param.get("fromAddress").toString(), managerUtils)) {

            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
        }
        String s = HttpUtil.post(swapApplicationUtils.getBridgers2Url()+"/api/sswap/swap", param);
        return s;
    }


    @ApiOperation(value = "为订单赋值存币hash")
    @PostMapping(value = "/updateDataAndStatus")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String updateDataAndStatus(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getBridgers2Url()+"/api/exchangeRecord/updateDataAndStatus", param);
        return s;
    }


    @ApiOperation(value = "获取历史订单")
    @PostMapping(value = "/getTransData")
    @PrintLog(inputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getTransData(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getBridgers2Url()+"/api/exchangeRecord/getTransData", param);
        return s;
    }


    @ApiOperation(value = "获取订单详情")
    @PostMapping(value = "/getTransDataById")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getTransDataById(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getBridgers2Url()+"/api/exchangeRecord/getTransDataById", param);
        return s;
    }


    @ApiOperation(value = "获取兑换的币种列表")
    @PostMapping(value = "/getToken")
    @PrintLog(inputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=300000, time2=43200000)
    public String getToken() {
        String s = HttpUtil.post(swapApplicationUtils.getBridgers2Url()+"/api/exchangeRecord/getToken",new JSONObject());
        return s;
    }


}
