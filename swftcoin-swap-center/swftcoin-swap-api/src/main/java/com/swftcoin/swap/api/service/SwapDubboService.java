package com.swftcoin.swap.api.service;

import com.swftcoin.swap.api.request.swap.QueryBaseInfoReq;
import com.swftcoin.swap.api.request.swap.QueryCoinListReq;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfo2VO;
import com.swftcoin.swap.api.vo.swap.QueryBaseInfoVO;
import com.swftcoin.swap.api.vo.swap.QueryCoinListVO;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.List;


public interface SwapDubboService {


    public List<QueryCoinListVO> queryCoinList(QueryCoinListReq queryCoinListReq);

    QueryBaseInfo2VO queryBaseInfo2(QueryBaseInfoReq queryBaseInfoReq);

}
