//package com.swftcoin.swap.web.controller;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.http.HttpUtil;
//import com.alibaba.fastjson.JSONObject;
//import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
//import com.swftcoin.infrastructure.exception.BusinessException;
//import com.swftcoin.swap.application.aspect.RequestLimit;
//import com.swftcoin.swap.application.aspect.PrintLog;
//import com.swftcoin.swap.infrastructure.utils.BlacklistUtils;
//import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
//import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@Api(tags = "Aggregator相关接口")
//@Slf4j
//@RestController
//@RequestMapping("/aggregator")
//public class AggregatorController {
//
//    @Autowired
//    private ManagerUtils managerUtils;
//
//    @Autowired
//    private SwapApplicationUtils swapApplicationUtils;
//
//    @ApiOperation(value = "询价接口")
//    @PostMapping(value = "/quote")
//    @PrintLog(inputParam = true, outputParam = false)
//    @RequestLimit(count1 = 200, time1 = 60000, count2 = 50000, time2 = 43200000)
//    public String quote(@RequestBody JSONObject param) {
//
//        String s = HttpUtil.post(swapApplicationUtils.getBridgers3Url() + "/api/v2/quote", param);
//        return s;
//    }
//
//    @ApiOperation(value = "下单接口")
//    @PostMapping(value = "/swap")
//    @PrintLog(inputParam = true, outputParam = true)
//    @RequestLimit(count1 = 100, time1 = 60000, count2 = 50000, time2 = 43200000)
//    public String swap(@RequestBody JSONObject param) {
//        String toAddress = param.getString("toAddress");
//        String fromAddress = param.getString("fromAddress");
//        //校验黑名单
//        if (ObjectUtil.isEmpty(toAddress) || ObjectUtil.isEmpty(fromAddress) || BlacklistUtils
//                .checkAddr(toAddress, managerUtils) || BlacklistUtils.checkAddr(fromAddress, managerUtils)) {
//
//            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
//        }
//        String s = HttpUtil.post(swapApplicationUtils.getBridgers3Url() + "/api/v2/swap", param);
//        return s;
//    }
//}
