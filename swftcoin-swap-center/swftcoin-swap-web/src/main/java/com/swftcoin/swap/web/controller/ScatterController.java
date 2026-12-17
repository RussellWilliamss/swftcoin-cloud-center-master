package com.swftcoin.swap.web.controller;

import com.swftcoin.swap.api.request.scatter.PlaceOrderReq;
import com.swftcoin.swap.api.request.scatter.QueryScatterAllTradeReq;
import com.swftcoin.swap.api.request.scatter.QueryAvailableListReq;
import com.swftcoin.swap.api.request.scatter.QueryScatterOrderStateReq;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.scatter.PlaceOrderVO;
import com.swftcoin.swap.api.vo.scatter.QueryScatterAllTradeVO;
import com.swftcoin.swap.api.vo.scatter.QueryAvailableListVO;
import com.swftcoin.swap.api.vo.scatter.QueryScatterOrderStateVO;
import com.swftcoin.swap.application.applicationservice.ScatterApplicationService;
import com.swftcoin.swap.application.aspect.RequestLimit;
import com.swftcoin.swap.application.aspect.PrintLog;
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

import javax.validation.Valid;
import java.util.List;

@Api(tags = "碎币兑换相关接口")
@Slf4j
@RestController
@RequestMapping("/scatter/v1")
public class ScatterController {


    @Autowired
    private ScatterApplicationService scatterApplicationService;



    /**
     * 查询可兑换碎币列表
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "查询可兑换碎币列表")
    @PostMapping(value = "/queryAvailableList")
    @PrintLog(inputParam = true )
//    @LimitCountry
    public BaseResponse<QueryAvailableListVO> queryAvailableList(@Valid @RequestBody QueryAvailableListReq req,
                                                                       BindingResult result) {

        return BaseResponse.success(scatterApplicationService.queryAvailableList(req));
    }


    /**
     * 查询碎币兑换交易记录接口
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param queryAllTradeReq
     * @return
     */
    @ApiOperation(value = "查询碎币兑换交易记录接口")
    @PostMapping(value = "/queryAllTrade")
    @PrintLog(inputParam = true)
//    @LimitCountry
    public BaseResponse<PageInfo<List<QueryScatterAllTradeVO>>> queryAllTrade(@Valid @RequestBody QueryScatterAllTradeReq queryAllTradeReq,
                                                                              BindingResult result) {

        return BaseResponse.success(scatterApplicationService.queryAllTrade(queryAllTradeReq));
    }


    /**
     * 碎币兑换下单接口
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param placeOrderReq
     * @return
     */
    @ApiOperation(value = "碎币兑换下单接口")
    @PostMapping(value = "/placeOrder")
    @PrintLog(inputParam = true, outputParam = true)
    @RequestLimit(count1=5, time1=2000, count2=50000, time2=43200000)
//    @LimitCountry
    public BaseResponse<PlaceOrderVO> placeOrder(@Valid @RequestBody PlaceOrderReq placeOrderReq,
                                                 BindingResult result) {

        return BaseResponse.success(scatterApplicationService.placeOrder(placeOrderReq));
    }

    /**
     * 查询订单状态接口
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "查询订单状态接口")
    @PostMapping(value = "/queryOrderState")
    @PrintLog(inputParam = true)
    //    @LimitCountry
    public BaseResponse<QueryScatterOrderStateVO> queryOrderState(@Valid @RequestBody QueryScatterOrderStateReq req,
                                                                  BindingResult result) {

        return BaseResponse.success(scatterApplicationService.queryOrderState(req));
    }

}
