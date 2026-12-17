package com.swftcoin.swap.domain.repository;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.page.PageMethod;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.configParam.ConfigParamMapper;
import com.swftcoin.db.dao.configParam.ConfigParamPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.order.OrderListDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.translator.CoinOrderTranslator;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import io.swagger.models.auth.In;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class CoinOrderRepository {


    @Autowired
    private CoinOrderTranslator coinOrderTranslator;

    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private ConfigParamMapper configParamMapper;

    @Autowired
    private RedisUtil redisUtil;


    /**
     * 查询交易记录
     * @param orderDO
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PageInfo<OrderListDO> findTradePage(OrderDO orderDO, Integer pageNum, Integer pageSize, boolean flag) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        if (flag) {
            String config = DataUtils.getConfig(Constants.DAPP_ORDER_LIMIT_DAYS);
            config = StringUtils.isEmpty(config) ? "3" : config;
            String time = "INTERVAL " + config  + " DAY";
            coinOrderExtPO.setQueryTime(time);
        }
        PageHelper.startPage(pageNum,pageSize );
        Page<CoinOrderPO> coinOrderPOList = coinOrderMapper.selectAllTrade(coinOrderExtPO);
        return coinOrderTranslator.translator2PageDO(coinOrderPOList);
    }


    /**
     * 查询交易记录
     * @param orderDO
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PageInfo<OrderListDO> findTradePageV3(OrderDO orderDO, Integer pageNum, Integer pageSize) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        PageHelper.startPage(pageNum,pageSize );
        Page<CoinOrderPO> coinOrderPOList = coinOrderMapper.selectAllTradeV3(coinOrderExtPO);
        return coinOrderTranslator.translator2PageDO(coinOrderPOList);
    }

    /**
     * 查询进行中的交易记录
     * @param orderDO
     * @return
     */
    public OrderListDO findActiveTrade(OrderDO orderDO) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        List<String> orderStateListIn = new ArrayList<>();
        orderStateListIn.add("wait_deposits");
        orderStateListIn.add("wait_exchange");
        coinOrderExtPO.setOrderStateListIn(orderStateListIn);
        List<String> detailStateListIn = new ArrayList<>();
        detailStateListIn.add("wait_refund_send");
        detailStateListIn.add("wait_refund_confirm");
        detailStateListIn.add("wait_deposit_send");
        detailStateListIn.add("wait_receive_send");
        detailStateListIn.add("wait_enough_send");
        detailStateListIn.add("wait_receive_confirm");
        detailStateListIn.add("ERROR");
        detailStateListIn.add("refund_sending");
        detailStateListIn.add("wait_partial_send");
        detailStateListIn.add("wait_partial_send_confirm");
        detailStateListIn.add("wait_partial_refund");
        detailStateListIn.add("wait_partial_refund_confirm");
        detailStateListIn.add("wait_partial_send_confirm_error");
        detailStateListIn.add("wait_partial_refund_confirm_error");
        detailStateListIn.add("wait_receive_confirm_error");
        coinOrderExtPO.setDetailStateListIn(detailStateListIn);
        coinOrderExtPO.setActiveFlag("1");
        Page<CoinOrderPO> coinOrderPOList = coinOrderMapper.selectAllTradeV3(coinOrderExtPO);
        return coinOrderTranslator.translator2DO(coinOrderPOList.getResult());
    }

    public OrderListDO find(OrderDO orderDO) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        List<CoinOrderPO> coinOrderPOList = coinOrderMapper.selectByParams(coinOrderExtPO);
        return coinOrderTranslator.translator2DO(coinOrderPOList);
    }

    public Integer updateByPrimaryKeySelective(OrderDO orderDO) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        return coinOrderMapper.updateByPrimaryKeySelective(coinOrderExtPO);
    }

    public Integer updateDepositTxid(Long id, String modifyDepositTxid) {

        return coinOrderMapper.updateDepositTxid(id, modifyDepositTxid);
    }

    public OrderDO findTrade(OrderDO orderDO) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        CoinOrderPO coinOrderPO = null;

        // 判断用户类型
        boolean adminFlag = false;
        // 超时情况是否展示复用地址
        String timeoutShowPlatformAddr = Constants.FLAG_N;
        if(orderDO.getUserDO().isLogin()){
            String configValOrderPermission = DataUtils.getConfig(Constants.ORDER_PERMISSION);
            if(!ObjectUtil.isEmpty(configValOrderPermission)) {

                String[] userNos = configValOrderPermission.split(",");
                List<String> userNoList = Arrays.asList(userNos);
                if(userNoList.contains(orderDO.getUserDO().getUserNo())){
                    adminFlag = true;
                    timeoutShowPlatformAddr = Constants.FLAG_Y;
                    coinOrderPO = coinOrderMapper.selectByOrderId(orderDO.getOrderId());
                }
            }

            String configVal = DataUtils.getConfig(Constants.THIRD_PART_BIND_ORDER);
            JSONObject config = JSON.parseObject(configVal);
            String bindSourceFlag = config.getString(orderDO.getUserDO().getUserNo());
            if(!ObjectUtil.isEmpty(bindSourceFlag)){
                timeoutShowPlatformAddr = Constants.FLAG_Y;
            }

        }else {
            //不登录的情况下不赋值 user_no
            coinOrderExtPO.setUserNo(null);
        }

        // 如果不是admin
        if(!adminFlag) {
            coinOrderPO = coinOrderMapper.selectTrade(coinOrderExtPO);
        }

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinOrderPO), ResponseErrorCodeEnum.NOT_EXIST_IN_SYSTEM);

        OrderDO order = coinOrderTranslator.translator2DO(coinOrderPO);

        if (DataUtils.orEquals(order.getDetailState().getCode(), Constants.TRADE_STATE_REFUND_COMPLETE)
                && StringUtils.isEmpty(order.getRefundReason())){
            //（1-流动性不足（默认）、2-误差百分比、3-kyc超额、4-黑名单、5-目标链维护）
            order.setRefundReason("1");
        } else {
            if (StringUtils.isEmpty(order.getRefundReason())){
                order.setRefundReason("");
            }
        }

        order.setTimeoutShowPlatformAddr(timeoutShowPlatformAddr);
        // 特殊渠道币种更名处理
        Optional.ofNullable(order.getSourceFlag())
                .filter(sourceFlag -> sourceFlag.equals("TokenPanda"))
                .ifPresent(x -> {
                    orderDO.getDepositCoinCode().convertUsdt();
                    orderDO.getReceiveCoinCode().convertUsdt();
                    orderDO.getFromCoinCode().convertUsdt();
                    orderDO.getToCoinCode().convertUsdt();
                });
        return order;
    }

    public void save(OrderDO orderDO) {
        CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
        coinOrderMapper.insertSelective(coinOrderExtPO);
    }

    public List<OrderDO> batchFindTrade(UserLoginDO userDO, List<String> orderIds) {
        List<CoinOrderExtPO> coinOrderExtPOList = new ArrayList<>();
        for (String orderId : orderIds) {
            OrderDO orderDO = new OrderDO(userDO, orderId);
            CoinOrderExtPO coinOrderExtPO = coinOrderTranslator.translator2PO(orderDO);
            coinOrderExtPOList.add(coinOrderExtPO);
        }

        List<CoinOrderPO> coinOrderPos = coinOrderMapper.batchQueryByOrderIds(coinOrderExtPOList);
        BusinessException.thorwExceptionIfTrue(coinOrderPos.isEmpty(), ResponseErrorCodeEnum.NOT_EXIST_IN_SYSTEM);

        List<OrderDO> orderDos = new ArrayList<>();
        for (CoinOrderPO coinOrderPo : coinOrderPos) {
            OrderDO order = coinOrderTranslator.translator2DO(coinOrderPo);
            if (DataUtils.orEquals(order.getDetailState().getCode(), Constants.TRADE_STATE_REFUND_COMPLETE)
                    && StringUtils.isEmpty(order.getRefundReason())){
                //（1-流动性不足（默认）、2-误差百分比、3-kyc超额、4-黑名单、5-目标链维护）
                order.setRefundReason("1");
            } else {
                if (StringUtils.isEmpty(order.getRefundReason())){
                    order.setRefundReason("");
                }
            }
            order.setTimeoutShowPlatformAddr(Constants.FLAG_N);
            // 特殊渠道币种更名处理
            Optional.ofNullable(order.getSourceFlag())
                    .filter("TokenPanda"::equals)
                    .ifPresent(x -> {
                        order.getDepositCoinCode().convertUsdt();
                        order.getReceiveCoinCode().convertUsdt();
                        order.getFromCoinCode().convertUsdt();
                        order.getToCoinCode().convertUsdt();
                    });
            orderDos.add(order);
        }
        return orderDos;
    }
}
