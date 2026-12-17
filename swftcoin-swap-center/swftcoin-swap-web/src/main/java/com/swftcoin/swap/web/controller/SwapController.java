package com.swftcoin.swap.web.controller;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.api.request.swap.*;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.swap.*;
import com.swftcoin.swap.application.applicationservice.SwapApplicationService;
import com.swftcoin.swap.application.aspect.SwapLimitCountry;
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

@Api(tags = "高级兑换相关接口")
@Slf4j
@RestController
@RequestMapping("/v1")
public class SwapController {


    @Autowired
    private SwapApplicationService swapApplicationService;


    /**
     * 高级兑换
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param accountExchangeReq
     * @return
     */
    @ApiOperation(value = "高级兑换")
    @PostMapping(value = "/accountExchange")
    @PrintLog(outputParam = true, inputParam = true, saveRecord = true)
    @SwapLimitCountry
    @RequestLimit(count1=10, time1=2000, count2=50000, time2=43200000)
//    @InterfaceMonitor
    @SecurityNotice
    public BaseResponse<AccountExchangeVO> accountExchange(@Valid @RequestBody AccountExchangeReq accountExchangeReq,
                                                           BindingResult result) throws Exception {

        return BaseResponse.success(swapApplicationService.advancedSwap(accountExchangeReq));
    }


    /**
     * 查询币种清单
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param queryCoinListByTypeReq
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "查询币种清单")
    @PostMapping(value = "/queryCoinListByType")
    @PrintLog(inputParam = true, isDebugPrint = true)
    public BaseResponse<List<QueryCoinListByTypeVO>> queryCoinListByType(@Valid @RequestBody QueryCoinListByTypeReq queryCoinListByTypeReq,
                                                                         BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryCoinListByType(queryCoinListByTypeReq));
    }


    /**
     * 查询币种清单-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param queryCoinListReq
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "查询币种清单-widget")
    @PostMapping(value = "/queryCoinList")
    @PrintLog(inputParam = true, isDebugPrint = true)
    public BaseResponse<List<QueryCoinListVO>> queryCoinList(@Valid @RequestBody QueryCoinListReq queryCoinListReq,
                                                             BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryCoinList(queryCoinListReq));
    }

    /**
     * 查询交易记录接口-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param queryAllTradeReq
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "查询交易记录接口-widget")
    @PostMapping(value = "/queryAllTrade")
    @PrintLog
    @RequestLimit(count1=10000, time1=60000, count2=300000, time2=43200000)
    public BaseResponse<PageInfo<List<QueryAllTradeVO>>> queryAllTrade(@Valid @RequestBody QueryAllTradeReq queryAllTradeReq,
                                                                 BindingResult result, HttpServletRequest request) {

        return BaseResponse.success(swapApplicationService.queryAllTrade(queryAllTradeReq, request));
    }


    /**
     * 查询交易记录接口
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "查询交易记录接口-widget")
    @PostMapping(value = "/queryAllTradeV3")
    @PrintLog
    @RequestLimit(count1=10000, time1=60000, count2=300000, time2=43200000)
    public BaseResponse<PageInfo> queryAllTradeV3(@Valid @RequestBody QueryAllTradeV3Req req,
                                                                       BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryAllTradeV3(req));
    }

    /**
     * 获取基本信息接口-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param queryBaseInfoReq
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "获取基本信息接口-widget")
    @PostMapping(value = "/queryBaseInfo")
    @PrintLog(inputParam = true, outputParam = true, isDebugPrint = true)
    public BaseResponse<QueryBaseInfoVO> queryBaseInfo(@Valid @RequestBody QueryBaseInfoReq queryBaseInfoReq,
                                                       BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryBaseInfo(queryBaseInfoReq));
    }

    /**
     *
     * 获取基本信息接口
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param queryBaseInfoReq
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "获取基本信息接口")
    @PostMapping(value = "/queryBaseInfo2")
    @PrintLog(inputParam = true, outputParam = true, isDebugPrint = true)
    public BaseResponse<QueryBaseInfo2VO> queryBaseInfo2(@Valid @RequestBody QueryBaseInfoReq queryBaseInfoReq,
                                                       BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryBaseInfo2(queryBaseInfoReq));
    }


    /**
     * 高级兑换旷工费接口-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "高级兑换旷工费接口-widget")
    @PostMapping(value = "/queryChainFeeList")
    @PrintLog(inputParam = true, outputParam = true, isDebugPrint = true)
    public BaseResponse<List<QueryChainFeeVO>> queryChainFeeList(@Valid @RequestBody QueryChainFeeReq req,
                                                       BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryChainFeeList(req));
    }

    /**
     * 为订单赋值存币哈希接口-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "使用为订单赋值存币哈希接口-widget")
    @PostMapping(value = "/modifyTxId")
    @PrintLog(inputParam = true, outputParam = true)
    @RequestLimit(count1=10000, time1=60000, count2=300000, time2=43200000)
    public BaseResponse<String> modifyTxId(@Valid @RequestBody ModifyTxIdReq req,
                                                                 BindingResult result) {
        return BaseResponse.success(swapApplicationService.modifyTxId(req));
    }

    /**
     * 为批量订单赋值存币哈希接口-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "使用为批量订单赋值存币哈希接口-widget")
    @PostMapping(value = "/batchModifyTxId")
    @PrintLog(inputParam = true, outputParam = true)
    @RequestLimit(count1=10000, time1=60000, count2=300000, time2=43200000)
    public BaseResponse<ModifyTxIdVO> batchModifyTxId(@Valid @RequestBody ModifyTxIdListReq req,
                                           BindingResult result) {

        return BaseResponse.success(swapApplicationService.batchModifyTxId(req));
    }

    /**
     * 查询订单状态接口-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "查询订单状态接口-widget")
    @PostMapping(value = "/queryOrderState")
    @PrintLog()
    @RequestLimit(count1=10000, time1=60000, count2=100000, time2=43200000)
    public BaseResponse<QueryOrderStateVO> queryOrderState(@Valid @RequestBody QueryOrderStateReq req,
                                                           BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryOrderState(req));
    }

    @ApiOperation(value = "批量查询订单状态接口-widget")
    @PostMapping(value = "/batchQueryOrderState")
    @PrintLog(inputParam = false)
    public BaseResponse<List<QueryOrderStateVO>> batchQueryOrderState(@Valid @RequestBody BatchQueryOrderStateReq req,
                                                                   BindingResult result) {

        return BaseResponse.success(swapApplicationService.batchQueryOrderState(req));
    }


    /**
     * 兼容xrp-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "兼容xrp,请求三方sdk-widget")
    @PostMapping(value = "/payload")
    @PrintLog
    public BaseResponse<PayloadVO> payload(@Valid @RequestBody PayloadReq req,
                                                           BindingResult result) {

        return BaseResponse.success(swapApplicationService.payload(req));
    }


    /**
     * 请求三方sdk获取地址-widget
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @ApiOperation(value = "请求三方sdk获取地址-widget")
    @PostMapping(value = "/queryWalletAddress")
    @PrintLog
    public BaseResponse<QueryWalletAddressVO> queryWalletAddress(@Valid @RequestBody QueryWalletAddressReq req,
                                           BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryWalletAddress(req));
    }
    /**
     * 返回库配置要展示的链   widget和path-swap
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     *
     * @return
     */
    @ApiOperation(value = "返回库配置要展示的链")
    @PostMapping(value = "/queryChainByConfig")
    @PrintLog
    public String queryChainByConfig(@Valid @RequestBody QueryChainByConfigReq req) {

        return swapApplicationService.queryChainByConfig(req.getSource());

    }

    /**
     * swapBridgers返回币种列表接口
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     *
     * @return
     */
    @ApiOperation(value = "swapBridgers返回币种列表接口")
    @PostMapping(value = "/queryChainByCode")
    @PrintLog
    public List<QueryChainByCodeResp> queryChainByCode() {

        return swapApplicationService.queryChainByCode();

    }




    /**
     * 高级兑换 2.0
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param swapReq
     * @return
     */
//    @ApiOperation(value = "高级兑换2.0")
//    @PostMapping(value = "/swap")
//    @PrintLog(outputParam = true, inputParam = true, saveRecord = true)
//    @LimitCountry
//    @RequestLimit(count1=10, time1=2000, count2=50000, time2=43200000)
////    @InterfaceMonitor
//    @SecurityNotice
//    public BaseResponse<SwapVO> swap(@Valid @RequestBody SwapReq swapReq,
//                                                           BindingResult result) throws Exception {
//
//
//        return BaseResponse.success(swapApplicationService.swap(swapReq));
//    }



    /**
     * 获取汇率
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "获取汇率")
    @PostMapping(value = "/quote")
    @PrintLog
    public BaseResponse<QuoteVO> quote(@Valid @RequestBody QuoteReq req,
                                                       BindingResult result) {

        return BaseResponse.success(swapApplicationService.quote(req));
    }




    /**
     * 免 gas 兑换
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "免 gas 兑换")
    @PostMapping(value = "/noGasSwap")
    @PrintLog(inputParam = true, outputParam = true)
    @RequestLimit(count1=200, time1=2000, count2=50000, time2=43200000)
    public BaseResponse<NoGasSwapVO> noGasSwap(@Valid @RequestBody NoGasSwapReq req,
                                       BindingResult result) {

        return BaseResponse.success(swapApplicationService.noGasSwap(req));
    }




    /**
     * 查询免 gas 手续费
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "查询免 gas 手续费")
    @PostMapping(value = "/getNoGasfee")
    @PrintLog(inputParam = true, outputParam = false)
    @RequestLimit(count1=200, time1=2000, count2=50000, time2=43200000)
    public BaseResponse<GetNoGasFeeVO> getNoGasfee(@Valid @RequestBody GetNoGasfeeReq req,
                                               BindingResult result) {

        return BaseResponse.success(swapApplicationService.getNoGasfee(req));
    }

    /**
     * 浏览器查询订单详情
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "浏览器查询订单详情")
    @PostMapping(value = "/queryOrderDetails")
    @PrintLog(inputParam = true, outputParam = false)
    @RequestLimit(count1=10, time1=10000, count2=1000, time2=86400000)
    public BaseResponse<QueryOrderDetailsVO> queryOrderDetails(@Valid @RequestBody QueryOrderDetailsReq req,
                                                                      BindingResult result, HttpServletRequest request) {

        return BaseResponse.success(swapApplicationService.queryOrderDetails(req, request));
    }

    /**
     * 浏览器查询订单详情
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @param req
     * @return
     */
    @SecurityNotice
    @ApiOperation(value = "浏览器查询订单详情(查询当天订单)")
    @PostMapping(value = "/queryOrderDetails2")
    @PrintLog(inputParam = true, outputParam = false)
    @RequestLimit(count1=10, time1=10000, count2=1000, time2=86400000)
    public BaseResponse<QueryOrderDetailsVO> queryOrderDetails2(@Valid @RequestBody QueryOrderDetailsReq req,
                                                               BindingResult result, HttpServletRequest request) {

        return BaseResponse.success(swapApplicationService.queryOrderDetails2(req, request));
    }

    @SecurityNotice
    @ApiOperation(value = "查询BRC20转发接口")
    @PostMapping(value = "/queryBRC20")
    @PrintLog(inputParam = true, outputParam = false)
    @RequestLimit(count1=200, time1=2000, count2=50000, time2=43200000)
    public BaseResponse<JSONObject> queryBRC20(@Valid @RequestBody QueryBRC20Req req,
                                               BindingResult result) {

        return BaseResponse.success(swapApplicationService.queryBRC20(req));

    }

}
