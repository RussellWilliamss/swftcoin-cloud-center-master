//package com.swftcoin.swap.web.controller;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.http.HttpRequest;
//import cn.hutool.http.HttpUtil;
//import com.alibaba.fastjson.JSON;
//import com.alibaba.fastjson.JSONObject;
//import com.swftcoin.swap.application.aspect.PrintLog;
//import com.swftcoin.swap.application.aspect.RequestLimit;
//import com.swftcoin.swap.infrastructure.utils.DataUtils;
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
//import javax.servlet.http.HttpServletRequest;
//
//@Api(tags = "glue相关接口")
//@Slf4j
//@RestController
//@RequestMapping("/glue")
//public class GlueController {
//
//    @Autowired
//    private SwapApplicationUtils swapApplicationUtils;
//
//    @ApiOperation(value = "glue获取Token")
//    @PostMapping(value = "/getToken")
//    @PrintLog(inputParam = true , outputParam = false)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject getToken(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/getToken")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//    @ApiOperation(value = "glue询价接口")
//    @PostMapping(value = "/quote")
//    @PrintLog(inputParam = true , outputParam = false)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject quote(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/quote")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//
//    @ApiOperation(value = "glue根据ID获取订单")
//    @PostMapping(value = "/findByOrderId")
//    @PrintLog(inputParam = true , outputParam = false)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject findByOrderId(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/findByOrderId")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//
//    @ApiOperation(value = "glue swap接口")
//    @PostMapping(value = "/swap")
//    @PrintLog(inputParam = true , outputParam = true)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject swap(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/swap")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//
//    @ApiOperation(value = "glue添加交易记录接口")
//    @PostMapping(value = "/addTransRecord")
//    @PrintLog(inputParam = true , outputParam = true)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject addTransRecord(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/addTransRecord")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//
//    @ApiOperation(value = "glue获取交易数据接口")
//    @PostMapping(value = "/getTransData")
//    @PrintLog(inputParam = true , outputParam = false)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject getTransData(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/getTransData")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//
//    @ApiOperation(value = "glue获取链信息接口")
//    @PostMapping(value = "/getChains")
//    @PrintLog(inputParam = true , outputParam = false)
//    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
//    public JSONObject getChains(@RequestBody JSONObject param, HttpServletRequest request) {
//        String remoteIp = DataUtils.getRemoteIp(request);
//        int localPort = request.getLocalPort();
//        String result = HttpRequest.post(swapApplicationUtils.getGlueUrl()+"/api/glur/getChains")
//                .body(param.toJSONString())
//                .header("real-ip", remoteIp)
//                .header("real-port", String.valueOf(localPort))
//                .header("origin", request.getHeader("Origin"))
//                .header("referer", request.getHeader("Referer"))
//                .execute().body();
//        return JSON.parseObject(result);
//    }
//
//}
