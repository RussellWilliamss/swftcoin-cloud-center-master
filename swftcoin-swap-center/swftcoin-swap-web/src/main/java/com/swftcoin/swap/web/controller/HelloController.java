package com.swftcoin.swap.web.controller;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.common.base.BaseResponse;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Api(tags = "测试 api")
@Slf4j
@RestController
@RequestMapping("/hello")
public class HelloController {


    @Autowired
    private SwapApplicationUtils swapApplicationUtils;



    /**
     *
     * 测试接口 api
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @return
     */
    @ApiOperation(value = "测试接口 api")
    @PostMapping(value = "/test")
    @PrintLog(inputParam = true, outputParam = true, isDebugPrint = true)
    public BaseResponse<String> test(JSONObject param) {

        return BaseResponse.success("ok");
    }


    /**
     *
     * 获取当前使用的域名
     * 带有 @Valid 注解的方法,如果校验失败会直接抛异常被全局异常捕获器捕捉,
     * 从而打印不了日志,强烈建议带上 @see BindingResult 参数,会将 @Valid 所对应的错误码打印到日志里
     * @return
     */
    @ApiOperation(value = "获取当前使用的域名")
    @PostMapping(value = "/getServerName")
    @PrintLog(inputParam = true, outputParam = true, isDebugPrint = true)
    public BaseResponse<List<String>> getServerName(JSONObject param) {
        String serverName = swapApplicationUtils.getServerName();
        return BaseResponse.success(new ArrayList<>(Arrays.asList(serverName.split(","))));
    }
}
