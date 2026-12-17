//package com.swftcoin.swap.web.controller;
//
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.http.HttpUtil;
//import com.alibaba.fastjson.JSONArray;
//import com.alibaba.fastjson.JSONObject;
//import com.swftcoin.swap.api.request.nft.GetCollectionReq;
//import com.swftcoin.swap.api.request.nft.OrderDataNewReq;
//import com.swftcoin.swap.api.request.nft.QuoteReq;
//import com.swftcoin.swap.api.request.nft.SwapReq;
//import com.swftcoin.swap.api.request.swap.ModifyOrderHashReq;
//import com.swftcoin.swap.api.vo.nft.GetCollectionVO;
//import com.swftcoin.swap.api.vo.nft.OrderDataNewVO;
//import com.swftcoin.swap.api.vo.nft.QuoteVO;
//import com.swftcoin.swap.api.vo.nft.SwapVO;
//import com.swftcoin.swap.application.applicationservice.NftApplicationService;
//import com.swftcoin.swap.application.aspect.ModifyHashWhiteList;
//import com.swftcoin.swap.application.aspect.PrintLog;
//import com.swftcoin.swap.common.base.BaseResponse;
//import com.swftcoin.swap.infrastructure.client.path.NftClient;
//import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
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
//import java.util.Optional;
//
//@Api(tags = "nft相关接口")
//@Slf4j
//@RestController
//@RequestMapping("/nft/v1")
//public class NftController {
//
//
//    @Autowired
//    private NftApplicationService nftApplicationService;
//    @Autowired
//    private NftClient nftClient;
//
//    /**
//     * 集合列表
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "集合列表")
//    @PostMapping(value = "/getCollection")
//    @PrintLog
//    public BaseResponse<GetCollectionVO> getCollection(@Valid @RequestBody GetCollectionReq req,
//                                                       BindingResult result) {
//
//        JSONArray data = nftClient.getCollection(req.getLimit());
//        return BaseResponse.success(GetCollectionVO.build(data));
//    }
//
//
//    /**
//     * 集合列表
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "某个集合下的nft列表")
//    @PostMapping(value = "/orderDataNew")
//    @PrintLog
//    public BaseResponse<OrderDataNewVO> orderDataNew(@Valid @RequestBody OrderDataNewReq req,
//                                                     BindingResult result) {
//
//        JSONArray data = nftClient.orderDataNew(req.getSlug());
//        return BaseResponse.success(OrderDataNewVO.build(data));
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
//    @PrintLog(inputParam = true)
//    public BaseResponse<QuoteVO> quote(@Valid @RequestBody QuoteReq req,
//                                       BindingResult result) {
//
//        QuoteVO quote = nftApplicationService.quote(req);
//        return BaseResponse.success(quote);
//    }
//
//
//    /**
//     * 兑换
//     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
//     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
//     * @param req
//     * @return
//     */
//    @ApiOperation(value = "兑换")
//    @PostMapping(value = "/swap")
//    @PrintLog(inputParam = true)
//    public BaseResponse<SwapVO> swap(@Valid @RequestBody SwapReq req,
//                                       BindingResult result) {
//
//        SwapVO swap = nftApplicationService.swap(req);
//        return BaseResponse.success(swap);
//    }
//
//}
