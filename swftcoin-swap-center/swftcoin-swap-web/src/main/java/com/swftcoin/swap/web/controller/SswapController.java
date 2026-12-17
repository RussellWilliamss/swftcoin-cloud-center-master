package com.swftcoin.swap.web.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.application.aspect.RequestLimit;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.infrastructure.utils.BlacklistUtils;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Api(tags = "sswap相关接口")
@Slf4j
@RestController
@RequestMapping("/sswap")
public class SswapController {


    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;



    @ApiOperation(value = "sswap询价接口")
    @PostMapping(value = "/quote")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=200000, time2=43200000)
    public String quote(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/sswap/quote", param);
        return s;
    }
    @ApiOperation(value = "sswap查询兑换范围")
    @PostMapping(value = "/quoteExchangeRange")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String quoteExchangeRange(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/sswap/quoteExchangeRange", param);
        return s;
    }


    @ApiOperation(value = "sswap下单接口")
    @PostMapping(value = "/swap")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String swap(@RequestBody JSONObject param) {
        String toAddress = param.getString("toAddress");
        String fromAddress = param.getString("fromAddress");

        //校验黑名单
        if (ObjectUtil.isEmpty(toAddress)
                || ObjectUtil.isEmpty(fromAddress)
                || BlacklistUtils.checkAddr(toAddress, managerUtils)
                || BlacklistUtils.checkAddr(fromAddress, managerUtils)) {

            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
        }
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/sswap/swap", param);
        return s;
    }


    @ApiOperation(value = "为订单赋值存币hash")
    @PostMapping(value = "/updateDataAndStatus")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String updateDataAndStatus(@RequestBody JSONObject param , HttpServletRequest request ) {
        if(StringUtils.isEmpty(param.getString("ip"))){
            param.put("ip", DataUtils.getRemoteIp(request));
            param.put("port", request.getRemotePort());
            param.put("referer",request.getHeader("Referer"));
        }
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/exchangeRecord/updateDataAndStatus", param);
        return s;
    }


    @ApiOperation(value = "获取历史订单")
    @PostMapping(value = "/getTransData")
    @PrintLog(inputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getTransData(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/exchangeRecord/getTransData", param);
        return s;
    }


    @ApiOperation(value = "获取订单详情")
    @PostMapping(value = "/getTransDataById")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public String getTransDataById(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/exchangeRecord/getTransDataById", param);
        return s;
    }
    @ApiOperation(value = "根据hash获取订单详情")
    @PostMapping(value = "/getTransDataByHash")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getTransDataByHash(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/exchangeRecord/getTransDataByHash", param);
        return s;
    }


    @ApiOperation(value = "获取兑换的币种列表")
    @PostMapping(value = "/getToken")
    @PrintLog(inputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getToken(@RequestBody(required = false) JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/exchangeRecord/getToken", param);
        return s;
    }

    @ApiOperation(value = "获取交易预估时间")
    @PostMapping(value = "/getEstimatedTime")
    @PrintLog(inputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getEstimatedTime(@RequestBody JSONObject param) {
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/sswap/getEstimatedTime", param);
        return s;
    }


    @ApiOperation(value = "为订单赋值存币hash")
    @PostMapping(value = "/updateDataAndStatusForMulti")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String updateDataAndStatusForMulti(@RequestBody JSONObject param , HttpServletRequest request ) {
        if(StringUtils.isEmpty(param.getString("ip"))){
            param.put("ip", DataUtils.getRemoteIp(request));
            param.put("port", request.getRemotePort());
            param.put("referer",request.getHeader("Referer"));
        }
        String s = HttpUtil.post(swapApplicationUtils.getSswapUrl()+"/api/exchangeRecord/updateDataAndStatusForMulti", param);
        return s;
    }

}
