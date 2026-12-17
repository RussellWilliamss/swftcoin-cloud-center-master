package com.swftcoin.swap.web.controller;

import com.swftcoin.swap.api.request.staking.*;
import com.swftcoin.swap.api.vo.staking.PositionListVos;
import com.swftcoin.swap.api.vo.staking.ProjectListVos;
import com.swftcoin.swap.api.vo.staking.QueryUnfreezeVo;
import com.swftcoin.swap.api.vo.staking.RewardListVo;
import com.swftcoin.swap.application.applicationservice.StakingApplicationService;
import com.swftcoin.swap.application.aspect.*;
import com.swftcoin.swap.common.base.BaseResponse;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyPledgeResp;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "StakingController 相关接口")
@Slf4j
@RestController
@RequestMapping("/staking")
public class StakingController {

    @Autowired
    private StakingApplicationService stakingService;

    @ApiOperation(value = "质押接口")
    @PostMapping(value = "/pledge")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<TronifyPledgeResp> pledge(@RequestBody PledgeReq param) {
        return BaseResponse.success(stakingService.pledge(param));
    }

    @ApiOperation(value = "上传订单")
    @PostMapping(value = "/addOrder")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<String> addOrder(@RequestBody AddOrderReq req) {
        return BaseResponse.success(stakingService.addOrder(req));
    }

    @ApiOperation(value = "补漏")
    @PostMapping(value = "/repairOrder")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    @ManagersWhitelist
    public BaseResponse<String> repairOrder(@RequestBody RepairOrderAddr req) {
        return BaseResponse.success(stakingService.repairOrder(req));
    }

    @ApiOperation(value = "提取收益")
    @PostMapping(value = "/transferRevenue")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    @SignVerify(verifyCode = 2)
    public BaseResponse<String> transferRevenue(@RequestBody TransferRevenueReq req) {
        return BaseResponse.success(stakingService.transferRevenue(req));
    }


    @ApiOperation(value = "提取本金")
    @PostMapping(value = "/withdrawFund")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    @SignVerify(verifyCode = 2)
    public BaseResponse<String> withdrawFund(@RequestBody WithdrawFundReq param) {
        return BaseResponse.success(stakingService.withdrawFund(param));
    }

    @ApiOperation(value = "查询项目列表")
    @PostMapping(value = "/queryProjectList")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<ProjectListVos> queryProjectList() {

        return BaseResponse.success(stakingService.queryProjectList());
    }

    @ApiOperation(value = "查询我的持仓")
    @PostMapping(value = "/queryPositionList")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    @SignVerify(verifyCode = 0)
    public BaseResponse<PositionListVos> queryPositionList(@RequestBody PositionListReq req) {

        return BaseResponse.success(stakingService.queryPositionList(req));
    }

    @ApiOperation(value = "查询收益列表")
    @PostMapping(value = "/queryRewardList")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    @SignVerify(verifyCode = 0)
    public BaseResponse<List<RewardListVo>> queryRewardList(@RequestBody RewardListReq req) {

        return BaseResponse.success(stakingService.queryRewardList(req));
    }

    @ApiOperation(value = "续约接口")
    @PostMapping(value = "/renewal")
    @PrintLog(inputParam = true , outputParam = true)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    @SignVerify(verifyCode = 0)
    public BaseResponse<String> renewal(@RequestBody RenewalReq req) {

        return BaseResponse.success(stakingService.renewal(req));
    }

    @ApiOperation(value = "查询解锁数量")
    @PostMapping(value = "/queryUnfreeze")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<List<QueryUnfreezeVo>> queryUnfreeze() {

        return BaseResponse.success(stakingService.queryUnfreeze());
    }

    @ApiOperation(value = "查询需要发送的用户奖励数")
    @PostMapping(value = "/queryUserReward")
    @PrintLog(inputParam = true , outputParam = false)
    @RequestLimit(count1=500, time1=2000, count2=50000, time2=43200000)
    @SecurityNotice
    public BaseResponse<String> queryUserReward() {
        return BaseResponse.success(stakingService.queryUserReward());
    }
}
