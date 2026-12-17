//package com.swftcoin.swap.web.controller;
//
//import com.swftcoin.swap.api.request.path.*;
//import com.swftcoin.swap.api.request.swap.ModifyOrderHashReq;
//import com.swftcoin.swap.api.vo.PageInfo;
//import com.swftcoin.swap.api.vo.path.*;
//import com.swftcoin.swap.application.applicationservice.PathApplicationService;
//import com.swftcoin.swap.application.aspect.*;
//import com.swftcoin.swap.common.base.BaseResponse;
//import com.swftcoin.swap.infrastructure.client.path.resp.PathGetOwnedAssetsResp;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import javax.validation.Valid;
//import java.util.List;
//
//@Api(tags = "path相关接口")
//@Slf4j
//@RestController
//@RequestMapping("/path/v1")
//public class PathController {
//
//    @Autowired
//    private PathApplicationService pathApplicationService;
//
//
//
////    /**
////     * 更新发币交易id
////     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
////     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
////     * @param req
////     * @return
////     */
////    @ApiOperation(value = "更新发币交易id")
////    @PostMapping(value = "/modifyTransactionId")
////    @PrintLog(inputParam = true , outputParam = true)
//////    @LimitCountry
////    @RequestLimit(count1=5, time1=2000, count2=50000, time2=43200000)
////    public BaseResponse<ModifyTransactionIdVO> modifyTransactionId(@Valid @RequestBody ModifyTransactionIdReq req,
////                                                                  BindingResult result) {
////
////        return BaseResponse.success(pathApplicationService.modifyTransactionId(req));
////    }
//
//    /**
//     * 根据状态更新发币hash,退币hash
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "根据状态更新发币hash,退币hash")
//    @PostMapping(value = "/modifyTransactionId")
//    @PrintLog(inputParam = true, outputParam = true)
//    @ModifyHashWhiteList
//    public BaseResponse<String> modifyOrderHash(@Valid @RequestBody ModifyOrderHashReq req,
//                                                BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.modifyOrderHash(req));
//    }
//
//    /**
//     * 获取label
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "获取label")
//    @PostMapping(value = "/queryLabel")
//    @PrintLog(inputParam = true , outputParam = true)
//    public BaseResponse<String> queryLabel(@Valid @RequestBody QueryLabelReq req,
//                                                 BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.queryLabel(req));
//    }
//
//
//    /**
//     * 获取基本信息
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "获取基本信息")
//    @PostMapping(value = "/getBaseInfo")
//    @PrintLog
////    @LimitCountry
//    public BaseResponse<GetBaseInfoVO> getBaseInfo(@Valid @RequestBody GetBaseInfoReq req,
//                                                   BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.getBaseInfo(req));
//    }
//
//    /**
//     * 获取nft数据
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "获取nft数据")
//    @PostMapping(value = "/getLists")
//    @PrintLog
////    @LimitCountry
//    public BaseResponse<GetListVO> getLists(@Valid @RequestBody GetListReq req,
//                                            BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.getLists(req));
//    }
//
//    /**
//     * 询价
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "询价")
//    @PostMapping(value = "/quote")
//    @PrintLog
////    @LimitCountry
//    public BaseResponse<QuoteVO> quote(@Valid @RequestBody QuoteReq req,
//                                       BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.quote(req));
//    }
//
//    /**
//     * 询价
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "询价")
//    @PostMapping(value = "/quote2")
//    @PrintLog
////    @LimitCountry
//    public BaseResponse<List<QuoteVO>> quote2(@Valid @RequestBody QuoteReq req,
//                                       BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.quote2(req));
//    }
//
//
//    /**
//     * 获取地址拥有的nft
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "获取地址拥有的nft")
//    @PostMapping(value = "/getOwnedAssets")
//    @PrintLog
////    @LimitCountry
//    public BaseResponse<PathGetOwnedAssetsResp> getOwnedAssets(@Valid @RequestBody GetOwnedAssetsReq req,
//                                                               BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.getOwnedAssets(req));
//    }
//
//    /**
//     * 下单
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "下单")
//    @PostMapping(value = "/placeOrder")
//    @PrintLog(inputParam = true, outputParam = true)
//    @RequestLimit(count1=5, time1=2000, count2=50000, time2=43200000)
////    @LimitCountry
//    public BaseResponse<PlaceNftOrderVO> placeOrder(@Valid @RequestBody PlaceNftOrderReq req,
//                                                    BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.placeOrder(req));
//    }
//
//
//    /**
//     * 为订单赋值存币哈希接口-widget
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "使用为订单赋值存币哈希接口")
//    @PostMapping(value = "/modifyDepositTxId")
//    @PrintLog(inputParam = true, outputParam = true)
//    @RequestLimit(count1=5, time1=2000, count2=50000, time2=43200000)
//    public BaseResponse<String> modifyDepositTxId(@Valid @RequestBody ModifyOrderTxIdReq req,
//                                           BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.modifyDepositTxId(req));
//    }
//
//    /**
//     * 查询订单状态接口-widget
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "查询订单状态接口-widget")
//    @PostMapping(value = "/queryOrderState")
//    @PrintLog(inputParam = true)
//    public BaseResponse<QueryNftOrderStateVO> queryOrderState(@Valid @RequestBody QueryNftOrderStateReq req,
//                                                           BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.queryOrderState(req));
//    }
//
//
//    /**
//     * 查询交易记录接口-widget
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "查询交易记录接口-widget")
//    @PostMapping(value = "/queryAllNftTrade")
//    @PrintLog(inputParam = true)
//    public BaseResponse<PageInfo<List<QueryAllNftTradeVO>>> queryAllNftTrade(@Valid @RequestBody QueryAllNftTradeReq req,
//                                                                       BindingResult result) {
//
//        return BaseResponse.success(pathApplicationService.queryAllNftTrade(req));
//    }
//}
