package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.scatter.QueryScatterAllTradeVO;
import com.swftcoin.swap.api.vo.scatter.QueryAvailableListVO;
import com.swftcoin.swap.api.vo.scatter.QueryScatterOrderStateVO;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.domain.event.PlaceScatterOrderEvent;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderListDO;
import com.swftcoin.swap.domain.model.user.AccountDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.repository.ScatterOrderRepository;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ScatterOrderDomainService {

    private static final String REDIS_LOCK_PLACE_ORDER_USER = "lock-place-order-user:";

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;


    @Autowired
    private ScatterOrderRepository scatterOrderRepository;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private RedisUtil redisUtil;



    public QueryAvailableListVO buildQueryAvailableListVO(List<UserAssetsInfoDO> userAssetsInfoDOList) {


        List<QueryAvailableListVO.AvailableListVO> availableList = new ArrayList<>();
        BigDecimal totalFeeAmt = new BigDecimal("0");
        BigDecimal totalUsdtAmt = new BigDecimal("0");
        BigDecimal totalSwftcAmt = new BigDecimal("0");

        for (UserAssetsInfoDO userAssetsInfoDO : userAssetsInfoDOList) {
            QueryAvailableListVO.AvailableListVO availableVO = new QueryAvailableListVO.AvailableListVO();
            availableVO.setCoinCode(userAssetsInfoDO.getCurrencyType().getCoinCode());
            availableVO.setAvailableAmt(userAssetsInfoDO.getAvailableAmount());
            availableVO.setSwftAmt(userAssetsInfoDO.getSwftcAmount());
            availableVO.setUsdtAmt(userAssetsInfoDO.getUsdtAmount());
            //手续费  可兑换速币数量 * 20%
            availableVO.setFeeAmt(NumberValidationUtils.multiply(userAssetsInfoDO.getSwftcAmount(), swapApplicationUtils.getScatterFeeRate(), Constants.NUMBER_6));
            availableList.add(availableVO);

            //计算总值
            totalFeeAmt = totalFeeAmt.add(new BigDecimal(availableVO.getFeeAmt()));
            totalUsdtAmt = totalUsdtAmt.add(new BigDecimal(userAssetsInfoDO.getUsdtAmount()));
            totalSwftcAmt = totalSwftcAmt.add(new BigDecimal(userAssetsInfoDO.getSwftcAmount()));
        }

        return new QueryAvailableListVO
                (
                    swapApplicationUtils.getScatterLimitToalAmt(),
                    totalFeeAmt,
                    totalUsdtAmt,
                    totalSwftcAmt,
                    availableList
                );
    }

    /**
     * 封装查询所有订单返回值
     * @param scatterOrderListDO
     * @return
     */
    public PageInfo<List<QueryScatterAllTradeVO>> buildQueryAllTradeVO(PageInfo<ScatterOrderListDO> scatterOrderListDO) {
        PageInfo<List<QueryScatterAllTradeVO>> vo = new PageInfo<>();
        vo.setPageNo(scatterOrderListDO.getPageNo());
        vo.setPageSize(scatterOrderListDO.getPageSize());
        vo.setTotalCount(scatterOrderListDO.getTotalCount());
        vo.setTotalPage(scatterOrderListDO.getTotalPage());
        vo.setPageContent(toQueryAllTradeVO(scatterOrderListDO.getPageContent()));
        return vo;
    }


    private List<QueryScatterAllTradeVO> toQueryAllTradeVO(ScatterOrderListDO scatterOrderListDO) {
        List<QueryScatterAllTradeVO> list = new ArrayList<>();

        Optional.ofNullable(scatterOrderListDO)
                .filter(x -> !CollectionUtils.isEmpty(x.getScatterOrderDOList()))
                .ifPresent(x ->  x.getScatterOrderDOList().forEach(entity -> list.add
                        (
                                //封装返回类
                                toQueryAllTradeVO(
                                        //转变状态
                                        entity.hideErrorState().build()
                                )
                        )));
        return list;
    }

    private QueryScatterAllTradeVO toQueryAllTradeVO(ScatterOrderDO scatterOrderDO) {
        QueryScatterAllTradeVO vo = new QueryScatterAllTradeVO();
        vo.setOrderId(scatterOrderDO.getOrderId());
        vo.setDepositCoinCode(scatterOrderDO.getDepositCoinCode().getCoinCode());
        vo.setDepositCoinAmt(scatterOrderDO.getDepositCoinAmt());
        vo.setReceiveCoinCode(scatterOrderDO.getReceiveCoinCode().getCoinCode());
        vo.setReceiveCoinAmt(scatterOrderDO.getReceiveCoinAmt());
        vo.setFee(scatterOrderDO.getFee());
        vo.setOrderState(scatterOrderDO.getOrderState().getCode());
        if(!ObjectUtil.isEmpty(scatterOrderDO.getCreateTime())){
            vo.setCreateTime(DateUtil.format(scatterOrderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        }

        return vo;
    }

    /**
     * 下单
     * @param scatterOrderDOList
     */
    public void placeOrder(List<ScatterOrderDO> scatterOrderDOList, AccountDO accountDO) {
        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_PLACE_ORDER_USER + accountDO.getUserLoginDO().getUserNo(),
                0,
                15)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }

        //计算兑换数量
        scatterOrderDOList.forEach(x ->{
            String swftcRedisVal = redisUtil.get(x.getDepositCoinCode().getTransferCoinCode() + "to" + "SWFTC");
            String newRate = RateUtils.getNewRate(
                    x.getDepositCoinCode().getTransferCoinCode(),
                    "SWFTC"
            );
            if(RateUtils.checkRate(swftcRedisVal, newRate, "0.05", x.getDepositCoinCode().getTransferCoinCode(), "SWFTC")){
                swftcRedisVal = newRate;
            }
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(swftcRedisVal), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

            JSONObject swftcDepth = JSON.parseObject(swftcRedisVal).getJSONObject("depth");
            BusinessException.thorwExceptionIfTrue(
                    ObjectUtil.isEmpty(swftcDepth) || CollectionUtils.isEmpty(swftcDepth.getJSONArray("10"))
                    , ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
            );

            String swftcRate = swftcDepth.getJSONArray("10").getString(1);
            String swftcAmt = NumberValidationUtils.multiply(x.getDepositCoinAmt(), swftcRate, Constants.NUMBER_6);
            BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(swftcAmt, "0") <= 0, ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

            //计算兑换数量,手续费
            x.setReceiveCoinAmt(swftcAmt);
            x.setFee(NumberValidationUtils.multiply(swftcAmt, swapApplicationUtils.getScatterFeeRate(), Constants.NUMBER_6));
            x.setCreateTime(new Date());
            x.setUpdateTime(new Date());
            x.setOrderState(ScatterOrderDO.OrderStateEnum.WAIT_EXCHANGE);
            x.setFeeRate(swapApplicationUtils.getScatterFeeRate());
            x.setReceiveCoinCode(new CoinDO(Constants.COIN_CODE_SWFTC));
            x.setOrderId(UUID.randomUUID().toString());
        });

        //批量插入
        scatterOrderRepository.saveBatch(scatterOrderDOList);

        //发布下单成功后事件-未来扩展
        applicationContext.publishEvent(PlaceScatterOrderEvent.buildEvent(scatterOrderDOList));
    }


    public QueryScatterOrderStateVO buildQueryOrderStateVO(ScatterOrderListDO scatterOrderListDO) {
        QueryScatterOrderStateVO vo = new QueryScatterOrderStateVO();
        List<QueryScatterOrderStateVO.OrderInfoVO> orderInfoList = new ArrayList<>();
        Optional.ofNullable(scatterOrderListDO)
                .filter(x -> !CollectionUtils.isEmpty(x.getScatterOrderDOList()))
                .ifPresent(x ->  x.getScatterOrderDOList().forEach(entity -> orderInfoList.add
                        (
                                //封装返回类
                                toQueryOrderStateVO(
                                        //转变状态
                                        entity.hideErrorState().build(),
                                        vo
                                )
                        )));

        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(orderInfoList), ResponseErrorCodeEnum.NOT_EXIST_IN_SYSTEM);
        if(ObjectUtil.isEmpty(vo.getBatchState())){
            vo.setBatchState(QueryScatterOrderStateVO.BatchStateEmun.complete);
        }
        vo.setOrderInfoList(orderInfoList);
        return vo;
    }

    private QueryScatterOrderStateVO.OrderInfoVO toQueryOrderStateVO(ScatterOrderDO scatterOrderDO, QueryScatterOrderStateVO vo) {
        QueryScatterOrderStateVO.OrderInfoVO  orderInfo = new QueryScatterOrderStateVO.OrderInfoVO();
        orderInfo.setDepositCoinAmt(scatterOrderDO.getDepositCoinAmt());
        orderInfo.setDepositCoinCode(scatterOrderDO.getDepositCoinCodeString());
        orderInfo.setReceiveCoinAmt(scatterOrderDO.getReceiveCoinAmt());
        orderInfo.setReceiveCoinCode(scatterOrderDO.getReceiveCoinCode().getCoinCode());
        orderInfo.setOrderState(scatterOrderDO.getOrderState().getCode());
        orderInfo.setFee(scatterOrderDO.getFee());
        orderInfo.setOrderId(scatterOrderDO.getOrderId());
        orderInfo.setEquipmentNo(scatterOrderDO.getUserDO().getEquipmentNo());
        UserLoginDO.SourceTypeEnum sourceType = scatterOrderDO.getUserDO().getSourceType();
        orderInfo.setSourceType(ObjectUtil.isEmpty(sourceType) ? null: sourceType.getCode());
        if(!ObjectUtil.isEmpty(scatterOrderDO.getCreateTime())){
            orderInfo.setCreateTime(DateUtil.format(scatterOrderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        }

        vo.setUserNo(scatterOrderDO.getUserDO().getUserNo());
        //计算总值
        vo.cumTotalAmt(scatterOrderDO.getReceiveCoinAmt());
        vo.setBatchId(scatterOrderDO.getBatchNo());

        //设置批次状态
        if(ObjectUtil.isEmpty(vo.getBatchState())){
            if(scatterOrderDO.getOrderState().equals(ScatterOrderDO.OrderStateEnum.FAIL)){
                vo.setBatchState(QueryScatterOrderStateVO.BatchStateEmun.fail);
            }
            if(scatterOrderDO.getOrderState().equals(ScatterOrderDO.OrderStateEnum.WAIT_EXCHANGE)){
                vo.setBatchState(QueryScatterOrderStateVO.BatchStateEmun.wait_exchange);
            }
        }

        return orderInfo;
    }
}
