package com.swftcoin.swap.web.controller;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.application.aspect.RequestLimit;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.concurrent.TimeUnit;

@Api(tags = "TronRentController 相关接口")
@Slf4j
@RestController
@RequestMapping("/tronRent")
public class TronRentController {



    @Autowired
    private SwapApplicationUtils swapApplicationUtils;



    @ApiOperation(value = "trades 接口")
    @PostMapping(value = "/trades")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String trades(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/trades", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "lastTrades 接口")
    @PostMapping(value = "/lastTrades")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String lastTrades(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/lastTrades", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "myfreeze 接口")
    @PostMapping(value = "/myfreeze")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String myfreeze(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/myfreeze", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "mypayorder 接口")
    @PostMapping(value = "/mypayorder")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String mypayorder(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/mypayorder", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "pledgeConfig 接口")
    @PostMapping(value = "/pledgeConfig")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String pledgeConfig(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/pledgeConfig", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "unfreezeBalanceTransaction 接口")
    @PostMapping(value = "/unfreezeBalanceTransaction")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String unfreezeBalanceTransaction(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/unfreezeBalanceTransaction", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "cancelOrder 接口")
    @PostMapping(value = "/cancelOrder")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String cancelOrder(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/cancelOrder", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "uploadunfreezeHash 接口")
    @PostMapping(value = "/uploadunfreezeHash")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String uploadunfreezeHash(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/uploadunfreezeHash", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "uploadPledgeHash 接口")
    @PostMapping(value = "/uploadPledgeHash")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String uploadPledgeHash(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/uploadPledgeHash", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "uploadHash 接口")
    @PostMapping(value = "/uploadHash")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String uploadHash(@RequestBody JSONObject param, HttpServletRequest request) {

        BusinessException.thorwExceptionIfEmpty(param, param.getString("fromHash"));
        String keyLock = RedisKeyContants.REDIS_LOCK_TRONIFY_UPLOADHASH + param.getString("fromHash").toLowerCase();
        BusinessException.thorwExceptionIfTrue(!RedissLockUtil.tryLock(keyLock, 0, 5), ResponseErrorCodeEnum.REQUEST_LIMIT);
        param.put("clientIp", DataUtils.getRemoteIp(request));
        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/uploadHash", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "addTronSale 接口")
    @PostMapping(value = "/addTronSale")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String addTronSale(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/addTronSale", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "addTronRentRecord 接口")
    @PostMapping(value = "/addTronRentRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String addTronRentRecord(@RequestBody JSONObject param, HttpServletRequest request) {

        BusinessException.thorwExceptionIfEmpty(param, param.getString("fromAddress"));
        String keyLock = RedisKeyContants.REDIS_LOCK_TRONIFY_ADDTRONRENTRECORD + param.getString("fromAddress").toLowerCase();
        BusinessException.thorwExceptionIfTrue(!RedissLockUtil.tryLock(keyLock, TimeUnit.MILLISECONDS, 0, 200), ResponseErrorCodeEnum.REQUEST_LIMIT);

        param.put("clientIp", DataUtils.getRemoteIp(request));
        if(ObjectUtil.isEmpty(param.getString("ip"))){
            param.put("ip", DataUtils.getRemoteIp(request));
        }
        if(ObjectUtil.isEmpty(param.getString("port"))){
            param.put("port", request.getRemotePort());
        }
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/addTronRentRecord")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }


    @ApiOperation(value = "createfreezeBalanceTransaction 接口")
    @PostMapping(value = "/createfreezeBalanceTransaction")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String createfreezeBalanceTransaction(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/createfreezeBalanceTransaction", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "undelegateresource 接口")
    @PostMapping(value = "/undelegateresource")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String undelegateresource(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/undelegateresource", param.toJSONString());
        return s;
    }


    @ApiOperation(value = "sellerAuthCheck 接口")
    @PostMapping(value = "/sellerAuthCheck")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String sellerAuthCheck(@RequestBody JSONObject param, HttpServletRequest request) {

        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/sellerAuthCheck")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "sellerApproveInfo 接口")
    @PostMapping(value = "/sellerApproveInfo")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String sellerApproveInfo(@RequestBody JSONObject param, HttpServletRequest request) {

        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/sellerApproveInfo")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }


    @ApiOperation(value = "updateApproveInfo 接口")
    @PostMapping(value = "/updateApproveInfo")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String updateApproveInfo(@RequestBody JSONObject param, HttpServletRequest request) {


        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/updateApproveInfo")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "sellerSellInfo 接口")
    @PostMapping(value = "/sellerSellInfo")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String sellerSellInfo(@RequestBody JSONObject param, HttpServletRequest request) {

        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/sellerSellInfo")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "queryEnergyState 接口")
    @PostMapping(value = "/queryEnergyState")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String queryEnergyState(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/queryEnergyState", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "addFreeTronRentRecord 接口")
    @PostMapping(value = "/addFreeTronRentRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String addFreeTronRentRecord(@RequestBody JSONObject param, HttpServletRequest request) {
        if(ObjectUtil.isEmpty(param.getString("ip"))){
            param.put("ip", DataUtils.getRemoteIp(request));
        }
        if(ObjectUtil.isEmpty(param.getString("port"))){
            param.put("port", request.getRemotePort());
        }
        param.put("referer",request.getHeader("Referer"));
        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/addFreeTronRentRecord", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "isReceived 接口")
    @PostMapping(value = "/isReceived")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String isReceived(@RequestBody JSONObject param, HttpServletRequest request) {
        if(ObjectUtil.isEmpty(param.getString("ip"))){
            param.put("ip", DataUtils.getRemoteIp(request));
        }
        if(ObjectUtil.isEmpty(param.getString("port"))){
            param.put("port", request.getRemotePort());
        }
        param.put("referer",request.getHeader("Referer"));
        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/isReceived", param.toJSONString());
        return s;
    }
    @ApiOperation(value = "/user/login 接口")
    @PostMapping(value = "/user/login")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String userLogin(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/login", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "/user/code 接口")
    @PostMapping(value = "/user/code")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String code(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/code", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "/user/logout 接口")
    @PostMapping(value = "/user/logout")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String logout(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/logout", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "/user/recharge 接口")
    @PostMapping(value = "/user/recharge")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String recharge(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/recharge")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/withdraw/coins 接口")
    @PostMapping(value = "/user/withdraw/coins")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String coins(@RequestBody JSONObject param, HttpServletRequest request) {
        BusinessException.thorwExceptionIfEmpty(param, param.getString("address"));
        String keyLock = RedisKeyContants.REDIS_LOCK_TRONIFY_WITHDRAW + param.getString("address").toLowerCase();
        BusinessException.thorwExceptionIfTrue(!RedissLockUtil.tryLock(keyLock, 0, 10), ResponseErrorCodeEnum.REQUEST_LIMIT);

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/withdraw/coins")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/tradeInfo 接口")
    @PostMapping(value = "/tradeInfo")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String tradeInfo(@RequestBody JSONObject param) {

        String s = HttpUtil.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/tradeInfo", param.toJSONString());
        return s;
    }

    @ApiOperation(value = "/user/userAssetRecord 接口")
    @PostMapping(value = "/user/userAssetRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String userAssetRecord(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/userAssetRecord")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/updateFeeRate 接口")
    @PostMapping(value = "/user/updateFeeRate")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String updateFeeRate(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/updateFeeRate")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/invitationRecord 接口")
    @PostMapping(value = "/user/invitationRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String invitationRecord(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/invitationRecord")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }


    @ApiOperation(value = "/user/get/fundflow 接口")
    @PostMapping(value = "/user/get/fundflow")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String fundflow(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/get/fundflow")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/info 接口")
    @PostMapping(value = "/user/info")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String info(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/info")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/api/list 接口")
    @PostMapping(value = "/user/api/list")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String list(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/api/list")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/invitation/reward 接口")
    @PostMapping(value = "/user/invitation/reward")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String reward(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/invitation/reward")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/user/queryTelegramUser 接口")
    @PostMapping(value = "/user/queryTelegramUser")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String queryTelegramUser(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/queryTelegramUser")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }


    @ApiOperation(value = "/user/bindTelegramUser 接口")
    @PostMapping(value = "/user/bindTelegramUser")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String bindTelegramUser(@RequestBody JSONObject param, HttpServletRequest request) {

        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/user/bindTelegramUser")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }


    @ApiOperation(value = "/addTransferTradeRecord 接口")
    @PostMapping(value = "/addTransferTradeRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String addTransferTradeRecord(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/addTransferTradeRecord")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/addSwapRecord 接口")
    @PostMapping(value = "/addSwapRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String addSwapRecord(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/addSwapRecord")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/getSwapRecord 接口")
    @PostMapping(value = "/getSwapRecord")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getSwapRecord(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/getSwapRecord")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/quoteUOrTrxPrice 接口")
    @PostMapping(value = "/quoteUOrTrxPrice")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String quoteUOrTrxPrice(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/quoteUOrTrxPrice")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }


    @ApiOperation(value = "/getTgUserChannel 接口")
    @PostMapping(value = "/getTgUserChannel")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getTgUserChannel(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/getTgUserChannel")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/addTgUserChannel 接口")
    @PostMapping(value = "/addTgUserChannel")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String addTgUserChannel(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/addTgUserChannel")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }



    @ApiOperation(value = "/pledge 接口")
    @PostMapping(value = "/pledge")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String pledge(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/stake/pledge")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/verifyMessageV2 接口")
    @PostMapping(value = "/verifyMessageV2")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String verifyMessageV2(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/stake/verifyMessageV2")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/getTransaction 接口")
    @PostMapping(value = "/getTransaction")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String getTransaction(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/stake/getTransaction")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/queryBothPartiesState 接口")
    @PostMapping(value = "/queryBothPartiesState")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String queryBothPartiesState(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/queryBothPartiesState")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

    @ApiOperation(value = "/queryPreorderInfo 接口")
    @PostMapping(value = "/queryPreorderInfo")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    public String queryPreorderInfo(@RequestBody JSONObject param, HttpServletRequest request) {
        param.put("ip", DataUtils.getRemoteIp(request));
        param.put("port", request.getRemotePort());
        param.put("referer",request.getHeader("Referer"));
        return HttpRequest.post(swapApplicationUtils.getTronRentrl()+"/api/tronRent/queryPreorderInfo")
                .header("Tronify-Token", request.getHeader("Tronify-Token"))//头信息，多个头信息多次调用此方法即可
                .header("api-key", request.getHeader("api-key"))//头信息，多个头信息多次调用此方法即可
                .body(param.toJSONString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
    }

}
