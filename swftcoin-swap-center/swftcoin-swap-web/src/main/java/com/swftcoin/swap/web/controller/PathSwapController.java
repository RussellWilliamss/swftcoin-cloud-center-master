package com.swftcoin.swap.web.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.application.aspect.RequestLimit;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Api(tags = "PathSwap相关接口")
@Slf4j
@RestController
@RequestMapping("/pathSwap")
public class PathSwapController {

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @ApiOperation(value = "path获取基本信息")
    @GetMapping(value = "/getBaseInfo")
    @PrintLog()
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getBaseInfo(HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.get(swapApplicationUtils.getPathUrl()+"/api/path/getBaseInfo?" + request.getQueryString())                                 .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();;
        return JSON.parseObject(s);
    }
    @ApiOperation(value = "path多个询价接口")
    @GetMapping(value = "/multiQuote")
    @PrintLog()
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject multiQuote(HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.get(swapApplicationUtils.getPathUrl()+"/api/path/multiQuote?"+ request.getQueryString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path普通交换接口")
    @PostMapping(value = "/commonSwap")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject commonSwap(@RequestBody JSONObject param, HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/commonSwap")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path添加交易数据接口")
    @PostMapping(value = "/addTransData")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject addTransData(@RequestBody JSONObject param, HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/addTransData")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取交易数据接口")
    @GetMapping(value = "/getTransData")
    @PrintLog()
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getTransData(HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.get(swapApplicationUtils.getPathUrl()+"/api/path/getTransData?"+ request.getQueryString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取交易详情接口")
    @GetMapping(value = "/getTransDetail")
    @PrintLog
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getTransDetail(HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.get(swapApplicationUtils.getPathUrl()+"/api/path/getTransDetail?"+ request.getQueryString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path更新数据和状态接口")
    @GetMapping(value = "/updateDataAndStatus")
    @PrintLog()
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject updateDataAndStatus(HttpServletRequest request) {
        String s = HttpUtil.get(swapApplicationUtils.getPathUrl()+"/api/path/updateDataAndStatus?"+ request.getQueryString(), new JSONObject());
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取详细交易数据接口")
    @PostMapping(value = "/getPrecisionTransData")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getPrecisionTransData(@RequestBody JSONObject param, HttpServletRequest request) {
        String s = HttpUtil.post(swapApplicationUtils.getPathUrl()+"/api/path/getPrecisionTransData", param);
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path同步订单接口")
    @PostMapping(value = "/syncOrder")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject syncOrder(@RequestBody JSONObject param, HttpServletRequest request) {
        String s = HttpUtil.post(swapApplicationUtils.getPathUrl()+"/api/path/syncOrder", param);
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取基本信息")
    @PostMapping(value = "/getBaseInfo")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getBaseInfo(@RequestBody JSONObject param,HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/getBaseInfo")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }
    @ApiOperation(value = "path多个询价接口")
    @PostMapping(value = "/multiQuote")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject multiQuote(@RequestBody JSONObject param,HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/multiQuote")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取交易数据接口")
    @PostMapping(value = "/getTransData")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getTransData(@RequestBody JSONObject param,HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/getTransData")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取交易详情接口")
    @PostMapping(value = "/getTransDetail")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject getTransDetail(@RequestBody JSONObject param,HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/getTransDetail")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }

    @ApiOperation(value = "path获取黑名单")
    @PostMapping(value = "/queryBlackList")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=100000, time2=43200000)
    public JSONObject queryBlackList(@RequestBody JSONObject param,HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        int localPort = request.getLocalPort();
        String s = HttpRequest.post(swapApplicationUtils.getPathUrl()+"/api/path/queryBlackList")
                .body(param.toJSONString())
                .header("real-ip", remoteIp)
                .header("real-port", String.valueOf(localPort))
                .header("origin", request.getHeader("Origin"))
                .header("referer", request.getHeader("Referer"))
                .execute().body();
        return JSON.parseObject(s);
    }
}
