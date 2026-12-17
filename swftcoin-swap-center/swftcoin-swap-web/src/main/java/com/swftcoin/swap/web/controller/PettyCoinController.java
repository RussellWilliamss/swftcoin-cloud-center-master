package com.swftcoin.swap.web.controller;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.api.petty.*;
import com.swftcoin.swap.api.petty.PettyCoinListReq;
import com.swftcoin.swap.api.petty.PettyCoinOrderReq;
import com.swftcoin.swap.api.petty.PettyCoinRateReq;
import com.swftcoin.swap.api.vo.petty.PettyCoinListVos;
import com.swftcoin.swap.api.vo.petty.PettyCoinOrderVo;
import com.swftcoin.swap.api.vo.petty.PettyCoinOrderVos;
import com.swftcoin.swap.api.vo.petty.PettyCoinRateVo;
import com.swftcoin.swap.application.applicationservice.PettyCoinApplicationService;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.application.aspect.RequestLimit;
import com.swftcoin.swap.application.aspect.SecurityNotice;
import com.swftcoin.swap.common.base.BaseResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import java.util.List;

@Api(tags = "小额兑换相关接口")
@Slf4j
@RestController
@RequestMapping("/petty")
public class PettyCoinController {

    @Autowired
    private PettyCoinApplicationService pettyCoinApplicationService;

    @ApiOperation(value = "币种列表接口")
    @PostMapping(value = "/getCoinList")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<List<PettyCoinListVos>> getPettyCoinList(@RequestBody PettyCoinListReq req) {
        return BaseResponse.success(pettyCoinApplicationService.getPettyCoinList(req));
    }

    @ApiOperation(value = "汇率接口")
    @PostMapping(value = "/getCoinRate")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<PettyCoinRateVo> getPettyCoinRate(@RequestBody PettyCoinRateReq req) {
        return BaseResponse.success(pettyCoinApplicationService.getPettyCoinRate(req));
    }

    @ApiOperation(value = "查询订单状态接口")
    @PostMapping(value = "/getOrderState")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<PettyCoinOrderVo> getOrderState(@RequestBody PettyCoinOrderStateReq req) {
        return BaseResponse.success(pettyCoinApplicationService.getOrderState(req));
    }

    @ApiOperation(value = "swap接口")
    @PostMapping(value = "/swap")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<PettySwapResp> swap(@Valid @RequestBody PettySwapReq req , BindingResult result) {
        return BaseResponse.success(pettyCoinApplicationService.swap(req,result));
    }

    @ApiOperation(value = "提交hash接口")
    @PostMapping(value = "/uploadTxId")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<PettyModifyTxIdResp> uploadTxId(@Valid @RequestBody PettyModifyTxIdReq req, BindingResult result) {
        return BaseResponse.success(pettyCoinApplicationService.uploadTxId(req,result));
    }


    @ApiOperation(value = "交易记录接口")
    @PostMapping(value = "/getCoinOrder")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<PettyCoinOrderVos> getPettyCoinOrder(@RequestBody PettyCoinOrderReq req, HttpServletRequest request) {
        return BaseResponse.success(pettyCoinApplicationService.getPettyCoinOrder(req, request));
    }

}
