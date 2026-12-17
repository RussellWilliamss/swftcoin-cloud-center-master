package com.swftcoin.swap.application.applicationservice;

import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.swap.api.request.scatter.PlaceOrderReq;
import com.swftcoin.swap.api.request.scatter.QueryScatterAllTradeReq;
import com.swftcoin.swap.api.request.scatter.QueryAvailableListReq;
import com.swftcoin.swap.api.request.scatter.QueryScatterOrderStateReq;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.scatter.PlaceOrderVO;
import com.swftcoin.swap.api.vo.scatter.QueryScatterAllTradeVO;
import com.swftcoin.swap.api.vo.scatter.QueryAvailableListVO;
import com.swftcoin.swap.api.vo.scatter.QueryScatterOrderStateVO;
import com.swftcoin.swap.application.validation.scatter.ScatterSwapValidation;
import com.swftcoin.swap.domain.domainservice.ScatterOrderDomainService;
import com.swftcoin.swap.domain.domainservice.UserAssetsDomainService;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderListDO;
import com.swftcoin.swap.domain.model.user.AccountDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.repository.ScatterOrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class ScatterApplicationService {


    @Autowired
    private ScatterOrderDomainService scatterOrderDomainService;

    @Autowired
    private UserAssetsDomainService userAssetsDomainService;

    @Autowired
    private ScatterOrderRepository scatterOrderRepository;

    @Autowired
    private List<ScatterSwapValidation> scatterSwapValidation;




    /**
     * 查询可兑换碎币列表
     * @param req
     * @return
     */
    public QueryAvailableListVO queryAvailableList(QueryAvailableListReq req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .thorwExceptionIfNotLogin()
                .build();

        //查询符合条件的列表
        List<UserAssetsInfoDO> userAssetsInfoDOList =
                userAssetsDomainService.queryScatterAvailableList(userDO);

        //封装返回值
        return scatterOrderDomainService.buildQueryAvailableListVO(userAssetsInfoDOList);
    }

    /**
     * 查询所有订单
     * @param req
     * @return
     */
    public PageInfo<List<QueryScatterAllTradeVO>> queryAllTrade(QueryScatterAllTradeReq req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .thorwExceptionIfNotLogin()
                .build();

        ScatterOrderDO scatterOrderDO = new ScatterOrderDO(userDO);

        //查询符合条件的列表
        PageInfo<ScatterOrderListDO> scatterOrderListDO =
                scatterOrderRepository.findTradePage(scatterOrderDO, req.getPageNo(), req.getPageSize());

        //封装返回值
        return scatterOrderDomainService.buildQueryAllTradeVO(scatterOrderListDO);
    }

    /**
     * 碎币兑换下单
     * @param req
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public PlaceOrderVO placeOrder(PlaceOrderReq req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .thorwExceptionIfNotLogin()
                .build();

        //构建用户模型
        AccountDO accountDO = new AccountDO(userDO);

        //批次号
        String batchNo = UUID.randomUUID().toString();

        //构造下单模型
        List<ScatterOrderDO> scatterOrderDOList = accountDO.createScatterOrder(req, batchNo);

        //责任链-校验
        scatterSwapValidation.forEach(x -> x.verify(scatterOrderDOList));

        //下单
        scatterOrderDomainService.placeOrder(scatterOrderDOList, accountDO);

        return new PlaceOrderVO(batchNo);
    }

    /**
     * 查询订单状态接口
     * @param req
     * @return
     */
    public QueryScatterOrderStateVO queryOrderState(QueryScatterOrderStateReq req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .thorwExceptionIfNotLogin()
                .build();

        ScatterOrderDO scatterOrderDO = new ScatterOrderDO(userDO, req);

        //查询符合条件的列表
        ScatterOrderListDO scatterOrderListDO = scatterOrderRepository.find(scatterOrderDO);

        //封装返回值
        return scatterOrderDomainService.buildQueryOrderStateVO(scatterOrderListDO);
    }
}
