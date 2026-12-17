package com.swftcoin.swap.web.controller;

import com.swftcoin.swap.api.request.swap.QueryBlackListReq;
import com.swftcoin.swap.api.vo.swap.QueryBlackListVo;
import com.swftcoin.swap.application.applicationservice.SwapApplicationService;
import com.swftcoin.swap.application.aspect.PrintLog;
import com.swftcoin.swap.common.base.BaseResponse;
import com.swftcoin.swap.domain.model.black.BlackDo;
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

@Api(tags = "黑名单相关接口")
@Slf4j
@RestController
@RequestMapping("/black")
public class BlackController {

    @Autowired
    private SwapApplicationService swapApplicationService;

    @ApiOperation(value = "查询黑名单列表")
    @PostMapping(value = "/queryBlackList")
    @PrintLog(inputParam = true, outputParam = false)
    public BaseResponse<QueryBlackListVo> queryBlackList(@Valid @RequestBody QueryBlackListReq req,
                                                      BindingResult result) {

        List<BlackDo> blackDos = swapApplicationService.queryBlackList(req);
        if (blackDos.isEmpty()){
            return BaseResponse.success(new QueryBlackListVo("0"));
        }
        return BaseResponse.success(new QueryBlackListVo("100"));
    }
}
