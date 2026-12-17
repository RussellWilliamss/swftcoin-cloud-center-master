package com.swftcoin.swap.application.dubboservice;

import com.swftcoin.swap.api.request.swap.QueryBaseInfoReq;
import com.swftcoin.swap.api.request.swap.QueryCoinListReq;
import com.swftcoin.swap.api.service.SwapDubboService;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfo2VO;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfoVO;
import com.swftcoin.swap.api.vo.swap.QueryCoinListVO;
import com.swftcoin.swap.application.applicationservice.SwapApplicationService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(timeout = 30000, retries = 0, version = "1.0.0", interfaceClass = SwapDubboService.class)
public class SwapDubboServiceImpl implements SwapDubboService {


    @Autowired
    private SwapApplicationService swapApplicationService;



    @Override
    public List<QueryCoinListVO> queryCoinList(QueryCoinListReq queryCoinListReq) {
        return swapApplicationService.queryCoinList(queryCoinListReq);
    }

    @Override
    public QueryBaseInfo2VO queryBaseInfo2(QueryBaseInfoReq queryBaseInfoReq) {
        return swapApplicationService.queryBaseInfo2(queryBaseInfoReq);
    }
}
