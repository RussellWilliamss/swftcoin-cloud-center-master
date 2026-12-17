package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.blockScanRecord.BlockScanRecordMapper;
import com.swftcoin.db.dao.blockScanRecord.BlockScanRecordPO;
import com.swftcoin.db.dao.callDataInfo.CallDataInfoMapper;
import com.swftcoin.db.dao.callDataInfo.CallDataInfoPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.coinOrderSwapDetail.CoinOrderSwapDetailMapper;
import com.swftcoin.db.dao.coinOrderSwapDetail.CoinOrderSwapDetailPO;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderExtPo;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderPO;
import com.swftcoin.db.dao.sswapExchangeRecord.SswapExchangeRecordExtPO;
import com.swftcoin.db.dao.sswapExchangeRecord.SswapExchangeRecordPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.infrastructure.utils.ExceptionUtils;
import com.swftcoin.swap.api.request.swap.NoGasSwapReq;
import com.swftcoin.swap.api.request.swap.QueryBaseInfoReq;
import com.swftcoin.swap.api.request.swap.QueryOrderDetailsReq;
import com.swftcoin.swap.api.request.swap.QuoteReq;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.swap.*;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.CallDataInfoDO;
import com.swftcoin.swap.domain.model.order.MarketInfoDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.order.OrderListDO;
import com.swftcoin.swap.domain.repository.CallDataInfoRepository;
import com.swftcoin.swap.domain.repository.CoinOrderRepository;
import com.swftcoin.swap.infrastructure.client.aggr.AggrClient;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrQuoteReq;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrSwapReq;
import com.swftcoin.swap.infrastructure.client.aggr.req.AggrUpdateDataAndStatusReq;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrQuoteResp;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrSwapResp;
import com.swftcoin.swap.infrastructure.client.dex.DexClient;
import com.swftcoin.swap.infrastructure.client.dex.req.VerifyTransActionReq;
import com.swftcoin.swap.infrastructure.utils.*;
import javafx.util.Pair;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.*;

@Slf4j
@Service
public class OrderDomainService {

    private static String swftCoinFeeRate = Constants.RateSwftcFeeRate; // swft费率
    private static String REDIS_MODIFY_TX_ID = "swft-swap-center-modifyTxId:"; // swft费率
    private static final String REDIS_LOCK_NO_GAS_ORDER_ID = "lock-no-gas-orderId:";

    @Autowired
    private CoinOrderRepository coinOrderRepository;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private Redis4Util redisUtil4;

    @Autowired
    private ExchangeDomainService exchangeDomainService;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private AggrClient aggrClient;


    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private CallDataInfoRepository callDataInfoRepository;

    @Autowired
    private CallDataInfoMapper callDataInfoMapper;


    @Autowired
    private DexClient dexClient;

    @Autowired
    private BlockScanRecordMapper blockScanRecordMapper;

    @Autowired
    private CoinOrderSwapDetailMapper coinOrderSwapDetailMapper;



    /**
     * 解析交易记录返回值
     * @param orderListDO
     * @return
     */
    public PageInfo<List<QueryAllTradeVO>> buildCoinOrderList(PageInfo<OrderListDO> orderListDO) {
        PageInfo<List<QueryAllTradeVO>> vo = new PageInfo<>();
        vo.setPageNo(orderListDO.getPageNo());
        vo.setPageSize(orderListDO.getPageSize());
        vo.setTotalCount(orderListDO.getTotalCount());
        vo.setTotalPage(orderListDO.getTotalPage());
        vo.setPageContent(toQueryAllTradeVO(orderListDO.getPageContent()));
        return vo;
    }

    public CoinOrderExtPO buildCoinOrderExtPO (String sign, String time) {
        List<String> stats = new ArrayList<>();
        stats.add(Constants.DETAIL_STATE_refund_complete);
        stats.add(Constants.DETAIL_STATE_receive_complete);
        CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
        coinOrderExtPO.setPlatformAddr(sign);
        coinOrderExtPO.setRefundAddr(sign);
        coinOrderExtPO.setDestinationAddr(sign);
        coinOrderExtPO.setDepositTxid(sign);
        coinOrderExtPO.setTransactionId(sign);
        coinOrderExtPO.setRefundDepositTxid(sign);
        coinOrderExtPO.setDetailStateListIn(stats);
        coinOrderExtPO.setDetailStateListIn(stats);
        coinOrderExtPO.setQueryTime(time);
        return coinOrderExtPO;
    }

    public SswapExchangeRecordExtPO buildSswapExchangeRecordExtPO (String sign, String time) {
        List<String> stats = new ArrayList<>();
        stats.add(Constants.DETAIL_STATE_refund_complete);
        stats.add(Constants.DETAIL_STATE_receive_complete);
        SswapExchangeRecordExtPO po = new SswapExchangeRecordExtPO();
        po.setFromAddress(sign);
        po.setToAddress(sign);
        po.setHash(sign);
        po.setToHash(sign);
        po.setRefund_hash(sign);
        po.setDetailStateListIn(stats);
        po.setQueryTime(time);
        return po;
    }

    public PettyCoinOrderExtPo buildPettyCoinOrderExtPO (String sign, String time) {
        List<String> stats = new ArrayList<>();
        stats.add(Constants.DETAIL_STATE_refund_complete);
        stats.add(Constants.DETAIL_STATE_receive_complete);
        PettyCoinOrderExtPo po = new PettyCoinOrderExtPo();
        po.setFromAddress(sign);
        po.setToAddress(sign);
        po.setFromHash(sign);
        po.setToHash(sign);
        po.setRefundAddress(sign);
        po.setRefundHash(sign);
        po.setDetailStateListIn(stats);
        po.setQueryTime(time);
        return po;
    }

    public QueryOrderDetailsVOS buildOrderDetail (CoinOrderPO coinOrderPO) {
        CoinListPO depositCode = coinListMapper.selectByCoinCode(coinOrderPO.getDepositCoinCode());
        CoinListPO receiveCode = coinListMapper.selectByCoinCode(coinOrderPO.getReceiveCoinCode());
        QueryOrderDetailsVOS data = new QueryOrderDetailsVOS();
        data.setDepositCode(coinOrderPO.getDepositCoinCode());
        data.setReceiveCode(coinOrderPO.getReceiveCoinCode());
        data.setUserAddr(coinOrderPO.getRefundAddr());
        data.setDestinationAddr(coinOrderPO.getDestinationAddr());
        data.setState(coinOrderPO.getDetailState());
        if (ObjectUtils.isEmpty(coinOrderPO.getDealFinishTime())) {
            data.setDealFinishTime(coinOrderPO.getBeginDepositsTime());
        } else {
            data.setDealFinishTime(coinOrderPO.getDealFinishTime());
        }
        data.setDepositCoinAmt(coinOrderPO.getDepositCoinAmt());
        data.setReceiveCoinAmt(coinOrderPO.getReceiveCoinAmt());
        data.setDepositTxId(coinOrderPO.getDepositTxid());
        data.setSourceNetwork(depositCode.getMainNetwork());
        data.setTargetNetwork(receiveCode.getMainNetwork());
        data.setUserAddrExplorer(getExploreUrl(depositCode.getCoinCode(), coinOrderPO.getRefundAddr()));
        data.setDestinationAddrExplorer(getExploreUrl(receiveCode.getCoinCode(), coinOrderPO.getDestinationAddr()));
        data.setDepositTxIdExplorer(getExploreUrlHash(depositCode.getCoinCode(), coinOrderPO.getDepositTxid()));
        if (!StringUtils.isEmpty(coinOrderPO.getTransactionId())) {
            data.setTransactionId(coinOrderPO.getTransactionId());
            data.setTransactionIdExplorer(getExploreUrlHash(receiveCode.getCoinCode(), coinOrderPO.getTransactionId()));
        } else {
            data.setTransactionId(coinOrderPO.getRefundDepositTxid());
            data.setTransactionIdExplorer(getExploreUrlHash(depositCode.getCoinCode(), coinOrderPO.getRefundDepositTxid()));
        }
        return data;
    }

    public QueryOrderDetailsVOS buildPettyCoinOrderDetail (PettyCoinOrderPO pettyCoinOrderPO) {
        CoinListPO depositCode = coinListMapper.selectByCoinCode(pettyCoinOrderPO.getFromCoinCode());
        CoinListPO receiveCode = coinListMapper.selectByCoinCode(pettyCoinOrderPO.getToCoinCode());
        QueryOrderDetailsVOS data = new QueryOrderDetailsVOS();
        data.setDepositCode(pettyCoinOrderPO.getFromCoinCode());
        data.setReceiveCode(pettyCoinOrderPO.getToCoinCode());
        data.setUserAddr(pettyCoinOrderPO.getFromAddress());
        data.setDestinationAddr(pettyCoinOrderPO.getToAddress());
        data.setState(pettyCoinOrderPO.getStatus());
        data.setDealFinishTime(pettyCoinOrderPO.getCreateTime());
        data.setDepositCoinAmt(pettyCoinOrderPO.getFromAmount());
        data.setReceiveCoinAmt(pettyCoinOrderPO.getToAmount());
        data.setDepositTxId(pettyCoinOrderPO.getFromHash());
        data.setSourceNetwork(depositCode.getMainNetwork());
        data.setTargetNetwork(receiveCode.getMainNetwork());
        data.setUserAddrExplorer(getExploreUrl(depositCode.getCoinCode(), pettyCoinOrderPO.getFromAddress()));
        data.setDestinationAddrExplorer(getExploreUrl(receiveCode.getCoinCode(), pettyCoinOrderPO.getToAddress()));
        data.setDepositTxIdExplorer(getExploreUrlHash(depositCode.getCoinCode(), pettyCoinOrderPO.getFromHash()));
        if (!StringUtils.isEmpty(pettyCoinOrderPO.getToHash())) {
            data.setTransactionId(pettyCoinOrderPO.getToHash());
            data.setTransactionIdExplorer(getExploreUrlHash(receiveCode.getCoinCode(), pettyCoinOrderPO.getToHash()));
        } else {
            data.setTransactionId(pettyCoinOrderPO.getRefundHash());
            data.setTransactionIdExplorer(getExploreUrlHash(receiveCode.getCoinCode(), pettyCoinOrderPO.getRefundHash()));
        }
        return data;
    }

    public QueryOrderDetailsVOS buildSswapOrderDetail (SswapExchangeRecordPO sswapExchangeRecordPO) {
        CoinListPO depositCode = coinListMapper.selectByCoinCode(sswapExchangeRecordPO.getFromCoinCode());
        CoinListPO receiveCode = coinListMapper.selectByCoinCode(sswapExchangeRecordPO.getToCoinCode());
        QueryOrderDetailsVOS data = new QueryOrderDetailsVOS();
        data.setDepositCode(sswapExchangeRecordPO.getFromCoinCode());
        data.setReceiveCode(sswapExchangeRecordPO.getToCoinCode());
        data.setUserAddr(sswapExchangeRecordPO.getFromAddress());
        data.setDestinationAddr(sswapExchangeRecordPO.getToAddress());
        data.setState(sswapExchangeRecordPO.getStatus());
        data.setDealFinishTime(sswapExchangeRecordPO.getCreateTime());
        data.setDepositCoinAmt(sswapExchangeRecordPO.getFromAmount());
        data.setReceiveCoinAmt(sswapExchangeRecordPO.getToAmount());
        data.setDepositTxId(sswapExchangeRecordPO.getHash());
        data.setSourceNetwork(depositCode.getMainNetwork());
        data.setTargetNetwork(receiveCode.getMainNetwork());
        data.setUserAddrExplorer(getExploreUrl(depositCode.getCoinCode(), sswapExchangeRecordPO.getFromAddress()));
        data.setDestinationAddrExplorer(getExploreUrl(receiveCode.getCoinCode(), sswapExchangeRecordPO.getToAddress()));
        data.setDepositTxIdExplorer(getExploreUrlHash(depositCode.getCoinCode(), sswapExchangeRecordPO.getHash()));
        if (!StringUtils.isEmpty(sswapExchangeRecordPO.getToHash())) {
            data.setTransactionId(sswapExchangeRecordPO.getToHash());
            data.setTransactionIdExplorer(getExploreUrlHash(receiveCode.getCoinCode(), sswapExchangeRecordPO.getToHash()));
        } else {
            data.setTransactionId(sswapExchangeRecordPO.getRefund_hash());
            data.setTransactionIdExplorer(getExploreUrlHash(depositCode.getCoinCode(), sswapExchangeRecordPO.getRefund_hash()));
        }
        return data;
    }

    public PageInfo buildCoinOrderList(PageInfo<OrderListDO> orderListDO, OrderListDO activeCoinOrderPO) {
        PageInfo vo = new PageInfo<>();
        vo.setPageNo(orderListDO.getPageNo());
        vo.setPageSize(orderListDO.getPageSize());
        vo.setTotalCount(orderListDO.getTotalCount());
        vo.setTotalPage(orderListDO.getTotalPage());
        vo.setPageContent(toQueryCompleteTradeVO(orderListDO.getPageContent()));

        //进行中的订单
        List<QueryAllTradeVO> queryActiveAllTradeVOS = toQueryActiveTradeVO(activeCoinOrderPO);
        Map map =  (Map)vo.getPageContent();
        map.put(Constants.ACTIVELIST,queryActiveAllTradeVOS);
        return vo;
    }

    private Map toQueryCompleteTradeVO(OrderListDO orderListDO) {
        List<QueryAllTradeVO> list = new ArrayList<>();
        Map<String, Object> map = new HashMap();

        Optional.ofNullable(orderListDO)
                .filter(x -> !CollectionUtils.isEmpty(x.getOrderDOList()))
                .ifPresent(x -> {
                    for (OrderDO entity :  x.getOrderDOList()) {
                        QueryAllTradeVO queryAllTradeVO = toQueryAllTradeVO(
                                entity.hideDetailState().converTradeState().build()
                        );

                        //校验订单是否完成
                        if (entity.checkCompleteState()) {
                            queryAllTradeVO.setTradeFlag("orderComplete");
                            list.add(queryAllTradeVO);
                        }
                    }
                });
        map.put(Constants.COMPLETElIST, list);
        return map;
    }

    private List<QueryAllTradeVO> toQueryActiveTradeVO(OrderListDO orderListDO) {
        List<QueryAllTradeVO> list = new ArrayList<>();

        Optional.ofNullable(orderListDO)
                .filter(x -> !CollectionUtils.isEmpty(x.getOrderDOList()))
                .ifPresent(x -> {
                    for (OrderDO entity :  x.getOrderDOList()) {
                        QueryAllTradeVO queryAllTradeVO = toQueryAllTradeVO(
                                entity.hideDetailState().converTradeState().build()
                        );
                        queryAllTradeVO.setTradeFlag("orderActive");
                        list.add(queryAllTradeVO);
                    }
                });
        return list;
    }

    private List<QueryAllTradeVO> toQueryAllTradeVO(OrderListDO orderListDO) {
        List<QueryAllTradeVO> list = new ArrayList<>();

        Optional.ofNullable(orderListDO)
                .filter(x -> !CollectionUtils.isEmpty(x.getOrderDOList()))
                .ifPresent(x ->  x.getOrderDOList().forEach(entity -> list.add
                        (
                                //封装返回类
                                toQueryAllTradeVO(
                                        //转变状态
                                        entity.hideDetailState()
                                                .converTradeState()
                                                .build()
                                )
                        )));
        return list;
    }

    /**
     * 设置汇率
     * @param entity
     * @return
     */
    private QueryAllTradeVO toQueryAllTradeVO(OrderDO entity) {
        QueryAllTradeVO trade = new QueryAllTradeVO();

        trade.setToCoinCode(entity.getToCoinCode().getCoinCode());
        trade.setNftUrl(entity.getNftUrl());
        trade.setPayTokenUrl(entity.getPayTokenUrl());
        trade.setIsNft(entity.getIsNft());
        trade.setFromCoinCode(entity.getFromCoinCode().getCoinCode());
        trade.setFeeCoinCode(entity.getFeeCoinCode().getCoinCode());
        trade.setFeeCoinAmt(entity.getFeeCoinAmt());
        trade.setOrderId(entity.getOrderId());
        trade.setFromCoinAmt(entity.getDepositCoinAmt());
        trade.setToCoinAmt(entity.getReceiveCoinAmt());
        trade.setBeginDate(DateUtil.format(entity.getCreateTime(),"yyyy-MM-dd HH:mm:ss"));
        trade.setChangeType(StringUtils.isEmpty(entity.getChangeType()) ? OrderDO.ChangeTypeEnum.advanced.getCode() : entity.getChangeType().getCode());
        trade.setDetailState(entity.getDetailState() == null ?null: entity.getDetailState().getCode());

        trade.setTradeState(entity.getTradeState().getCode());
        trade.setChainFee(entity.getChainFeeAmt());
        //汇率 和原币手续费
        trade.setDepositFeeRate(entity.getDepositCoinFeeRate());
        trade.setInstantRate(entity.getInstantRate());
        trade.setPercentChange(entity.getPercentChange());
        if (!ObjectUtil.isEmpty(entity.getPartialSuccess()) &&
                entity.getPartialSuccess().contains("fromTokenChain")) {
            trade.setRouter(JSON.parseObject(entity.getPartialSuccess()));
        }

        return trade;
    }

    public OrderDO buildOrderDO(Pair<CoinDO, CoinDO> pair, QueryBaseInfoReq req) {
        // 兑换方式
        if(ObjectUtil.isEmpty(OrderDO.ChangeTypeEnum.getEnumByCode(req.getChangeType()))){
            req.setChangeType(OrderDO.ChangeTypeEnum.advanced.getCode());
        }

        if (OrderDO.ChangeTypeEnum.limit.getCode().equals(req.getChangeType())) {
            req.setChangeType(OrderDO.ChangeTypeEnum.limited.getCode());
        }

        return new OrderDO(pair.getKey(), pair.getValue(), req.getChangeType(), req.getSourceFlag(), req.getDepositCoinAmt(), req.getSource());
    }

    public OrderDO buildOrderDO(Pair<CoinDO, CoinDO> pair, QuoteReq req) {
        // 兑换方式
        if(ObjectUtil.isEmpty(OrderDO.ChangeTypeEnum.getEnumByCode(req.getChangeType()))){
            req.setChangeType(OrderDO.ChangeTypeEnum.advanced.getCode());
        }

        if (OrderDO.ChangeTypeEnum.limit.getCode().equals(req.getChangeType())) {
            req.setChangeType(OrderDO.ChangeTypeEnum.limited.getCode());
        }

        return new OrderDO(pair.getKey(), pair.getValue(), req.getChangeType(), req.getSourceFlag(), req.getDepositCoinAmt());
    }


    public String modifyTxId(OrderDO orderDO) {

        BusinessException.thorwExceptionIfEmpty(
                orderDO.getOrderId(), orderDO.getDestinationAddr(), orderDO.getRefundAddr(), orderDO.getModifyDepositTxid()
        );

        orderDO.getUserDO().setIp(null);
        orderDO.getUserDO().setPort(null);
        //兼容 xdc
        orderDO.setDestinationAddr(null);
        orderDO.setRefundAddr(null);
        OrderListDO orderListDO = coinOrderRepository.find(orderDO);

        if(!ObjectUtil.isEmpty(orderListDO) && !CollectionUtils.isEmpty(orderListDO.getOrderDOList()) && orderListDO.getOrderDOList().size() == 1){
            OrderDO order = orderListDO.getOrderDOList().get(0);
            if(!ObjectUtil.isEmpty(order.getDepositTxid())){
                return "该订单哈希已存在";
            }

            if (!HashVerifyUtils.hashVerify(order.getDepositCoinCode().getCoinCode(), orderDO.getModifyDepositTxid())) {
                return "该订单哈希不合法";
            }

//            List<CoinOrderPO> coinOrderPOS = coinOrderMapper.selectLikeByHash(orderDO.getModifyDepositTxid());
//            List<BlockScanRecordPO> blockScanRecordPOS = blockScanRecordMapper.selectLikeByHash(orderDO.getModifyDepositTxid());
//            if ((coinOrderPOS.size() + blockScanRecordPOS.size()) > 1){
//                return "哈希重复";
//            }

            if(RedissLockUtil.tryLockLog(REDIS_MODIFY_TX_ID + orderDO.getOrderId(), 0, 30)){
                log.info("[visit modifyTxId] orderId: {}, modifyDepositTxid: {}", order.getOrderId(), orderDO.getModifyDepositTxid());
                String status = coinOrderRepository.updateDepositTxid(order.getId(), orderDO.getModifyDepositTxid())
                        > 0 ? Constants.SUCCESS : Constants.FAIL;

                //调用 aggr 插入订单
                if(!ObjectUtil.isEmpty(order.getDepositModel()) && order.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)){

                    //获取币种列表信息
                    CoinListPO depositCoin = coinListMapper.selectByCoinCode(order.getDepositCoinCode().getCoinCode());
                    CoinListPO receiveCoin = coinListMapper.selectByCoinCode(order.getReceiveCoinCode().getCoinCode());
                    BusinessException.thorwExceptionIfTrue
                            (
                                    ObjectUtil.isEmpty(depositCoin.getNftContact())
                                            || ObjectUtil.isEmpty(depositCoin.getMainNetwork())
                                            || ObjectUtil.isEmpty(depositCoin.getCoinDecimal())
                                            || ObjectUtil.isEmpty(receiveCoin.getMainNetwork())
                                            || ObjectUtil.isEmpty(receiveCoin.getNftContact())
                                    , ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                            );

                    String depositCoinDecimal = NumberValidationUtils.pow(10, depositCoin.getCoinDecimal());
                    String fromTokenAmount = NumberValidationUtils.multiply(order.getDepositCoinAmt(), depositCoinDecimal, Constants.NUMBER_6);
                    String receiveCoinDecimal = NumberValidationUtils.pow(10, receiveCoin.getCoinDecimal());
                    String amountOutMin = NumberValidationUtils.multiply(order.getReceiveCoinAmt(), receiveCoinDecimal, Constants.NUMBER_6);

                    aggrClient.updateDataAndStatus(AggrUpdateDataAndStatusReq.builder()
                            .fromTokenAddress(depositCoin.getNftContact())
                            .fromTokenChain(depositCoin.getMainNetwork())
                            .toTokenAddress(receiveCoin.getNftContact())
                            .toTokenChain(receiveCoin.getMainNetwork())
                            .fromTokenAmount(fromTokenAmount)
                            .fromAddress(order.getRefundAddr().getAddr())
                            .toAddress(order.getDestinationAddr().getAddr())
                            .amountOutMin(amountOutMin)
                            .sourceFlag(order.getSourceFlag())
                            .equipmentNo(order.getUserDO().getEquipmentNo())
                            .slippage(orderDO.getSlippage())
                            .dex("Aggregator")
                            .hash(orderDO.getModifyDepositTxid())
                            .build());
                }

                return status;
            }
        }
        return Constants.FAIL;
    }





    public QueryOrderStateVO buildQueryOrderStateVO(OrderDO orderDO) {
        QueryOrderStateVO vo = new QueryOrderStateVO();
        vo.setOrderId(orderDO.getOrderId());
        vo.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        vo.setReceiveCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
        vo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        vo.setReceiveCoinAmt(orderDO.getReceiveCoinAmt());
        vo.setReceiveSwftAmt(orderDO.getReceiveSwftAmt());
        vo.setPlatformAddr(orderDO.getPlatformAddr().getAddr());
        vo.setDepositCoinFeeRate(orderDO.getDepositCoinFeeRate());
        vo.setDepositCoinState(orderDO.getDepositCoinState());
        vo.setDepositCoinFeeAmt(orderDO.getDepositCoinFeeAmt());
        vo.setSwftCoinState(orderDO.getSwftCoinState());
        vo.setRefundCoinMinerFee(orderDO.getRefundCoinMinerFee());
        vo.setRefundCoinAmt(orderDO.getRefundCoinAmt());
        vo.setRefundSwftAmt(orderDO.getRefundSwftAmt());
        vo.setDestinationAddr(orderDO.getDestinationAddr().getAddr());
        vo.setRefundAddr(orderDO.getRefundAddr().getAddr());
        vo.setSwftRefundAddr(orderDO.getSwftRefundAddr().getAddr());
        vo.setChoiseFeeType(orderDO.getChoiseFeeType().getCode());
        vo.setDetailState(orderDO.getDetailState().getCode());
        vo.setTransactionId(orderDO.getTransactionId());
        vo.setRefundDepositTxid(orderDO.getRefundDepositTxid());
        vo.setDepositTxid(orderDO.getDepositTxid());
        vo.setDealReceiveCoinAmt(orderDO.getDealReceiveCoinAmt());
        vo.setTradeState(orderDO.getTradeState().getCode());
        vo.setChangeType(orderDO.getChangeType().getCode());
        vo.setRefundReason(orderDO.getRefundReason());

        String confirms = "12";
        String config =  DataUtils.getConfig(Constants.PLATFORM_SCAN_CONFIRM);
        JSONObject configObj = JSONObject.parseObject(config);
        Set<String> keySet =  configObj.keySet();

        String depositCoin = orderDO.getDepositCoinCode().getCoinCode();
        String depositTxId = orderDO.getDepositTxid();
        CoinListPO coinListPO = coinListMapper.selectByCoinCode(depositCoin);
        if (keySet.contains(coinListPO.getMainNetwork())){
            confirms = configObj.getString(coinListPO.getMainNetwork());
        }

        if (Constants.ORDER_STATE_TIMEOUT.equals(orderDO.getDetailState().getCode()) || (StringUtils.isEmpty(depositTxId) && Constants.DETAIL_STATE_wait_deposit_send.equals(orderDO.getDetailState().getCode()))){
            vo.setConfirms( "0/" + confirms);
        }else  if (Constants.DETAIL_STATE_wait_deposit_send.equals(orderDO.getDetailState().getCode()) && !StringUtils.isEmpty(depositTxId)){
            String heightKey =  orderDO.getOrderId()+"-depositCoinHeight";
            String height = redisUtil.get(heightKey);
            if (CoinListUtils.getTrx20TokenList().contains(depositCoin)){

                try {
                    if (StringUtils.isEmpty(height)){

                        String url = swapApplicationUtils.getTronScanTransactionHost() + "?hash=" +depositTxId;
                        log.info("tron transaction url: {}", url);
                        String transaction = HttpUtils.sendGet(url,"",false);
                        log.info("tron transaction is: {}", transaction);
                        JSONObject transactionObj = JSONObject.parseObject(transaction);
                        height = transactionObj.getString("block");
                        redisUtil.set(heightKey,height,5);

                    }

                    String redisHeight = redisUtil4.get("trx_cur_block_number0");
                    String subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                    if (NumberValidationUtils.compare("0",subHeight) > 0){
                        vo.setConfirms( "0/" + confirms);
                    }else if (NumberValidationUtils.compare(subHeight,confirms) > 0){
                        vo.setConfirms(confirms + "/" + confirms);
                    }else {
                        subHeight = NumberValidationUtils.add(subHeight,"1",Constants.NUMBER_0);
                        vo.setConfirms(subHeight + "/" + confirms);
                    }
                }catch (Exception e){
                    vo.setConfirms( "0/" + confirms);
                    log.info("buildQueryOrderStateVO:get TRON transaction error");
                }


            }else if (CoinListUtils.getEvmTokenList().contains(depositCoin)){

                try {

                    if (StringUtils.isEmpty(height)){
                        String transaction = BlockChainUtils.getTransaction(depositCoin, depositTxId);
                        if (StringUtils.isEmpty(transaction)){
                            transaction = BlockChainUtils.getTransaction(depositCoin, depositTxId);
                            if (StringUtils.isEmpty(transaction)){
                                transaction = BlockChainUtils.getTransaction(depositCoin, depositTxId);
                            }
                        }
                        log.info("transaction is: {}", JSONObject.toJSONString(transaction));
                        JSONObject transactionObj = JSONObject.parseObject(transaction);
                        String blockNumber = transactionObj.getString("blockNumber");
                        height = NumberValidationUtils.hexToDecimal(blockNumber);
                    }


                    String subHeight = "0";
                    if (CoinListUtils.getErc20TokenList().contains(depositCoin)){

                        String redisHeight = redisUtil4.get("eth_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getBrise20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("BRISE_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getFrz20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("FRZSS_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getGnosis20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("Gnosis_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getKcc20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("KCC_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getMetis20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("METIS_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getMoonbeam20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("GLMR_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getMoonriver20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("MOVR_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else if (CoinListUtils.getSgb20TokenList().contains(depositCoin)){
                        String redisHeight = redisUtil4.get("SGB_cur_block_number0");
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }

                    }else {

                        CoinListPO mainCoinPO = coinListMapper.selectMainCode(coinListPO.getMainNetwork());

                        String redisHeight = redisUtil4.get(mainCoinPO.getCoinCode() + "_cur_block_number0");
                        log.info("key :"+ mainCoinPO.getCoinCode() + "_cur_block_number0" + " redisHeight : "+redisHeight);
                        if (!StringUtils.isEmpty(redisHeight)){
                            subHeight = NumberValidationUtils.subtract(redisHeight,height,Constants.NUMBER_0);
                        }
                    }

                    if (NumberValidationUtils.compare("0",subHeight) >= 0){
                        vo.setConfirms( "0/" + confirms);
                    }else if (NumberValidationUtils.compare(subHeight,confirms) > 0){
                        vo.setConfirms(confirms + "/" + confirms);
                    }else {
                        subHeight = NumberValidationUtils.add(subHeight,"1",Constants.NUMBER_0);
                        vo.setConfirms(subHeight + "/" + confirms);
                    }

                }catch (Exception e){
                    vo.setConfirms("0/" + confirms);
                    log.info("buildQueryOrderStateVO:get EVM transaction error");
                }

            }else {
                vo.setConfirms("0/" + confirms);
            }


        }else {
            vo.setConfirms(confirms + "/" + confirms);
        }

        if(!ObjectUtil.isEmpty(orderDO.getFeeModel()) && orderDO.getFeeModel().equals(Constants.NO_GAS)){
            CallDataInfoPO callDataInfoPO = callDataInfoMapper.selectByOrderId(orderDO.getOrderId());
            if(!ObjectUtil.isEmpty(callDataInfoPO)){
                vo.setNoGas(true);
                if(callDataInfoPO.getStatus().equals(Constants.TRADE_STATE_COMPLETE)){
                    vo.setDepositGasFeeAmt(callDataInfoPO.getDepositGasFeeAmt());
                    vo.setGasCode(callDataInfoPO.getGasCode());
//                    vo.setGasFee(callDataInfoPO.getGasFee());
                }
            }
        }
        if(!ObjectUtil.isEmpty(orderDO.getDealFinishTime())){
            vo.setDealFinishTime(DateUtil.format(orderDO.getDealFinishTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        if(!ObjectUtil.isEmpty(orderDO.getCreateTime())){
            vo.setCreateTime(DateUtil.format(orderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        vo.setTimeoutShowPlatformAddr(orderDO.getTimeoutShowPlatformAddr());
        vo.setChainFee(orderDO.getChainFeeAmt());
        vo.setInstantRate(orderDO.getInstantRate());
        vo.setIsNft(orderDO.getIsNft());
        vo.setKycUrl(orderDO.getKycUrl());
        vo.setNftUrl(orderDO.getNftUrl());
        vo.setPayTokenUrl(orderDO.getPayTokenUrl());
        vo.setOrderState(orderDO.getOrderState());
        vo.setSwftCoinFeeRate(orderDO.getSwftCoinFeeRate());
        vo.setDepositHashExplore(orderDO.getDepositCoinCode().getExploreTransUrl() + orderDO.getDepositTxid());
        vo.setReceiveHashExplore(orderDO.getReceiveCoinCode().getExploreTransUrl() + orderDO.getTransactionId());
        vo.setRefundHashExplore(orderDO.getDepositCoinCode().getExploreTransUrl() + orderDO.getRefundDepositTxid());
        if(!ObjectUtil.isEmpty(orderDO.getIsNft())){
            vo.setReceiveHashExplore(new CoinDO("ETH").getExploreTransUrl() + orderDO.getTransactionId());
        }

        // 订单KYC字段
        if (orderDO.getDetailState().equals(OrderDO.DetailStateEnum.DETAIL_STATE_WAIT_KYC)) {
            String kycUrl = DataUtils.getConfig(Constants.THIRD_KYC_URL);
            CoinListPO coinListEntity = coinListMapper.selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
            kycUrl = kycUrl + "?equipmentNo=" +  orderDO.getUserDO().getEquipmentNo() +"&address="+orderDO.getDestinationAddr().getAddr() +"&network="+ coinListEntity.getMainNetwork();
            vo.setKycUrl(kycUrl);
        }

        // 判断收币地址是否是折扣手续费
        String configVal = DataUtils.getConfig(Constants.EX_SAME_COIN_ + Constants.COIN_CODE_SWFTC);
        List<String> configList = Arrays.asList(configVal.split(","));
        if (!configList.contains(vo.getDepositCoinCode()) && !configList.contains(vo.getReceiveCoinCode())
                && !StringUtils.isEmpty(vo.getDepositCoinFeeRate())
                && new AddressDO(vo.getRefundAddr()).hasEnoughSwftcCoin(orderDO.getUserDO().getRequest().getHeader("Origin"))){

            vo.setDepositCoinFeeRate(NumberValidationUtils.divide(vo.getDepositCoinFeeRate(), "2", Constants.NUMBER_6));
            vo.setIsDiscount(Constants.FLAG_Y);
        }

        // router
        if (!ObjectUtil.isEmpty(orderDO.getPartialSuccess()) && orderDO.getPartialSuccess().contains("fromTokenChain")) {
            vo.setRouter(JSON.parseObject(orderDO.getPartialSuccess()));
        }
        // 燃烧率
        CoinDO coinDO = orderDO.getReceiveCoinCode();
        String configCode = Constants.BURN_COIN_RATE + coinDO.getCoinCode();
        configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (!StringUtils.isEmpty(configVal)) {
            vo.setBurnRate(configVal);
        }

        return vo;
    }

    /**
     * 高级兑换下单
     * @param orderDO
     */
    public void placeOrder(OrderDO orderDO) {

        // 速比手续费率，从redis中获取
        String swftcFeeRate = redisUtil.get(Constants.SWFT_COIN_FEE_RATE);
        if(!StringUtils.isEmpty(swftcFeeRate)){
            swftCoinFeeRate = swftcFeeRate;
        }
        // 特殊账户
        if (orderDO.getUserDO().isLogin()) {
            String tradeFee = redisUtil.hget(Constants.TRADE_USER_FEE_LIST, orderDO.getUserDO().getUserNo());
            if (!StringUtils.isEmpty(tradeFee) && NumberValidationUtils.isCoinAmt(tradeFee)) {
                swftCoinFeeRate = tradeFee;
            }
        }
        orderDO.setSwftCoinFeeRate(swftCoinFeeRate);

        // 增加手续费实时结算折合usdt，add by zhaomk 2019-12-10
        OrderDO.ChoiseFeeTypeEnum feeType = orderDO.getChoiseFeeType();
        String feeCoinCode = "";
        String feeAmt = "";
        // 原币模式
        if(feeType.equals(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_3)){
            feeCoinCode = orderDO.getDepositCoinCode().getTransferCoinCode();
            feeAmt = orderDO.getDepositCoinFeeAmt();
            // 速币模式
        }else if(feeType.equals(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_4)){
            feeCoinCode = Constants.SWFTC;
            feeAmt = orderDO.getReceiveSwftAmt();
            // 项目方币种模式，如RPD
        }else if(feeType.equals(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_5)){
            feeCoinCode = orderDO.getReceiveCoinCode().getTransferCoinCode();
            feeAmt = orderDO.getDepositCoinFeeAmt();
        }

        // 折合USDT数量
        // 添加兑换量折合usdt数量
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        if (!ObjectUtil.isEmpty(priceMap)) {
            String feeUsdtAmt = CoinBalanceUtils.transferCoinBalance(priceMap, feeCoinCode, Constants.COIN_CODE_USDT, feeAmt);
            String swapUsdtAmt = CoinBalanceUtils.transferCoinBalance(
                    priceMap,
                    orderDO.getDepositCoinCode().getTransferCoinCode(),
                    Constants.COIN_CODE_USDT,
                    orderDO.getDepositCoinAmt()
            );
            orderDO.setFeeUsdtAmt(feeUsdtAmt);
            orderDO.setSwapUsdtAmt(swapUsdtAmt);
        }
        // 链上旷工费
        String coinCode = orderDO.getReceiveCoinCode().getCoinCode();
        String chainFee = DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + coinCode, ServiceUtilMS.getManagerUtils());
        if (StringUtils.isEmpty(chainFee)){
            chainFee = "0.01";
        }
        JSONObject feeJson = new JSONObject();
        feeJson.put("chainFee",chainFee);

        if(!ObjectUtil.isEmpty(orderDO.getUserDO())){
            String ip = orderDO.getUserDO().getIp();
            if (!StringUtils.isEmpty(ip)){
                orderDO.setIpCountry(IpUtils.getCountryCode(ip));
            }
        }

        orderDO.setFeeDetails(feeJson.toJSONString());
        // 高级兑换，接收数量去掉渠道手续费
        String receiveCoinAmtBefore = orderDO.getReceiveCoinAmt();
        String receiveCoinAmtFee = NumberValidationUtils.multiply(receiveCoinAmtBefore, orderDO.getDepositCoinFeeRate(), Constants.SYS_DECIMAL_NUMBER_6);
        String receiveCoinAmt = NumberValidationUtils.subtract(receiveCoinAmtBefore, receiveCoinAmtFee, Constants.SYS_DECIMAL_NUMBER_6);
        // 高级兑换，减去下矿工费
        receiveCoinAmt = NumberValidationUtils.subtract(receiveCoinAmt, chainFee, Constants.SYS_DECIMAL_NUMBER_6);
        if(NumberValidationUtils.compare(receiveCoinAmt, "0") <= 0 || NumberValidationUtils.compare(receiveCoinAmt, receiveCoinAmtBefore) >= 0) {
            throw new BusinessException(ResponseErrorCodeEnum.RECEIVE_AMT_INVALID);
        }
        orderDO.setReceiveCoinAmt(receiveCoinAmt);
        orderDO.setExpectReceiveCoinAmt(receiveCoinAmt);
        orderDO.setCreateTime(new Date());
        orderDO.setUpdateTime(new Date());
        log.info( "FeeRateFilter.filter save order is:{}", orderDO);
        coinOrderRepository.save(orderDO);
    }


    public AccountExchangeVO buildAccountExchangeVO(OrderDO orderDO) {

        AccountExchangeVO vo = new AccountExchangeVO();
        // 特殊渠道币种更名处理
        if (!StringUtils.isEmpty(orderDO.getSourceFlag()) && orderDO.getSourceFlag().equals("TokenPanda")) {
            if(orderDO.getDepositCoinCode().getCoinCode().equals(Constants.COIN_CODE_USDT_OMNI)) {
                vo.setDepositCoinCode(Constants.COIN_CODE_USDT);
            }else if(orderDO.getReceiveCoinCode().getCoinCode().equals(Constants.COIN_CODE_USDT_OMNI)){
                vo.setReceiveCoinCode(Constants.COIN_CODE_USDT);
            }
        }

        vo.setIsDiscount(orderDO.getIsDiscount());
        vo.setInstantRate(orderDO.getMarketInfoDO().getInstantRate());
        vo.setDepositFeeRate(orderDO.getMarketInfoDO().getDepositCoinFeeRate());
        // 链上旷工费
        String chainFee = DataUtils.getConfig(Constants.CONFIG_FEE_AMT_MIN + orderDO.getReceiveCoinCode().getCoinCode());
        vo.setChainFee(chainFee);
        vo.setOrderId(orderDO.getOrderId());
        vo.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        vo.setReceiveCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
        vo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        vo.setReceiveCoinAmt(orderDO.getReceiveCoinAmt());
        vo.setReceiveSwftAmt(orderDO.getReceiveSwftAmt());
        vo.setDetailState(orderDO.getDetailState().getCode());
        vo.setPlatformAddr(orderDO.getPlatformAddr().getAddr());
        vo.setDepositCoinFeeRate(orderDO.getDepositCoinFeeRate());
        vo.setDepositCoinFeeAmt(orderDO.getDepositCoinFeeAmt());
        vo.setSwftCoinFeeRate(orderDO.getSwftCoinFeeRate());
        vo.setOrderState(orderDO.getOrderState());
        vo.setSwftReceiveAddr(orderDO.getSwftReceiveAddr().getAddr());
        vo.setSwftCoinState(orderDO.getSwftCoinState());
        vo.setDepositCoinState(orderDO.getDepositCoinState());
        vo.setRefundCoinMinerFee(orderDO.getRefundCoinMinerFee());
        vo.setRefundCoinAmt(orderDO.getRefundCoinAmt());
        vo.setRefundSwftAmt(orderDO.getRefundSwftAmt());
        vo.setDestinationAddr(orderDO.getDestinationAddr().getAddr());
        vo.setRefundAddr(orderDO.getRefundAddr().getAddr());
        vo.setSwftRefundAddr(orderDO.getSwftRefundAddr().getAddr());
        vo.setChoiseFeeType(orderDO.getChoiseFeeType().getCode());
        vo.setDetailState(orderDO.getDetailState().getCode());
        vo.setChangeType(orderDO.getChangeType().getCode());
        vo.setDeveloperId(orderDO.getDeveloperId());
        vo.setTransactionId(orderDO.getTransactionId());
        vo.setRefundDepositTxid(orderDO.getRefundDepositTxid());
        vo.setDepositTxid(orderDO.getDepositTxid());
        vo.setNoGasTxInfo(orderDO.getNoGasTxInfo());
        vo.setBtcMemo(orderDO.getBtcMemo());
        if(!ObjectUtil.isEmpty(orderDO.getDealFinishTime())){
            vo.setDealFinishTime(DateUtil.format(orderDO.getDealFinishTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        if(!ObjectUtil.isEmpty(orderDO.getCreateTime())){
            vo.setCreateTime(DateUtil.format(orderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        // 燃烧率
        CoinDO coinDO = orderDO.getReceiveCoinCode();
        String configCode = Constants.BURN_COIN_RATE + coinDO.getCoinCode();
        String configVal = DataUtils.getConfig(configCode, ServiceUtilMS.getManagerUtils());
        if (!StringUtils.isEmpty(configVal)) {
            vo.setBurnRate(configVal);
        }

        //xrp 需要请求三方钱包获取信息
        try {
            if(CoinListUtils.getXrp20TokenList().contains(vo.getDepositCoinCode())){
                Map<String, String> maps = VerifyUtils.getCommonAddrMemo(vo.getPlatformAddr());

                Map<String, Object> params = new HashMap(){
                    {
                        put("toAddress", maps.get("address"));
                        put("memo", maps.get("memo"));
                        put("amount", vo.getDepositCoinAmt());
                        put("isXRP", "true");
                    }
                };

                if(!vo.getDepositCoinCode().equals(Constants.COIN_CODE_XRP)){
                    CoinListPO coinListPO = coinListMapper.selectByCoinCode(vo.getDepositCoinCode());
                    if(ObjectUtil.isEmpty(coinListPO)){
                        return vo;
                    }
                    params.put("isXRP", "false");
                    params.put("contractAddr", coinListPO.getContact());
                    params.put("contractCode", coinListPO.getContractCode());
                }
                vo.setXrpInfo(HttpUtil.get(swapApplicationUtils.getXrpPayloaSenddUrl(), params));
            }
        } catch (Exception e) {
            log.error("buildAccountExchangeVO  xrp parser has error", e);
        }
        return vo;
    }


    public AggrQuoteResp quoteByAggr(OrderDO orderDO,  CoinListPO depositCoin, CoinListPO receiveCoin) {

        String decimal = NumberValidationUtils.pow(10, depositCoin.getCoinDecimal());
        String fromTokenAmount = NumberValidationUtils.multiply(orderDO.getDepositCoinAmt(), decimal, Constants.NUMBER_6);

        AggrQuoteResp quote = aggrClient.quote
                (
                        AggrQuoteReq.builder()
                                .equipmentNo(orderDO.getUserDO().getEquipmentNo())
                                .sourceFlag("omniswap")
                                .fromTokenAddress(depositCoin.getNftContact())
                                .fromTokenChain(depositCoin.getMainNetwork())
                                .toTokenAddress(receiveCoin.getNftContact())
                                .toTokenChain(receiveCoin.getMainNetwork())
                                .fromTokenAmount(fromTokenAmount)
                                .build()
                );

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(quote), ResponseErrorCodeEnum.CODE50030);
        return quote;
    }


    /**
     * aggr下单
     * @param orderDO
     * @param quote
     */
    public void placeOrderForAggr(OrderDO orderDO, AggrQuoteResp quote) {
        //设置订单必填参数
        orderDO.setChangeType(OrderDO.ChangeTypeEnum.advanced); // 兑换方式
        orderDO.setDepositCoinState(Constants.STATE_WAIT_SEND); // 存币状态
        orderDO.setOrderState(Constants.ORDER_STATE_DEPOSITS); // 订单状态-存币
        orderDO.setDetailState(OrderDO.DetailStateEnum.DETAIL_STATE_wait_deposit_send); // 详情状态
        orderDO.setChoiseFeeType(OrderDO.ChoiseFeeTypeEnum.CHOISE_FEE_TYPE_3);
        orderDO.setIsDiscount(Constants.FLAG_Y);
        //获取汇率相关
        MarketInfoDO marketInfoDO = new MarketInfoDO();
        marketInfoDO.setInstantRate(NumberValidationUtils.divide(quote.getToAmount(), quote.getFromAmount(), Constants.SYS_DECIMAL_NUMBER_12));
        marketInfoDO.setDepositMax(quote.getDepositMax());
        marketInfoDO.setDepositMin(quote.getDepositMin());
        marketInfoDO.setDepositCoinFeeRate(quote.getFee());
        marketInfoDO.setChainFee(quote.getChainFee());
        marketInfoDO.setReceiveCoinFee(quote.getChainFee());
        orderDO.setMarketInfoDO(marketInfoDO);
        orderDO.setDepositCoinFeeRate(quote.getFee());
        orderDO.setDepositCoinFeeAmt(NumberValidationUtils.multiply(orderDO.getDepositCoinAmt(), quote.getFee(), Constants.SYS_DECIMAL_NUMBER_6));
        // 真实存币金额
        orderDO.setDealDepositCoinAmt(orderDO.getDepositCoinAmt());
        //重新计算数量
        orderDO.setReceiveCoinAmt(NumberValidationUtils.cutByPoint(quote.getToAmount(), Constants.SYS_DECIMAL_NUMBER_6));

        // 原币模式
        String feeCoinCode = orderDO.getDepositCoinCode().getTransferCoinCode();
        String feeAmt = orderDO.getDepositCoinFeeAmt();
        // 折合USDT数量
        // 添加兑换量折合usdt数量
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        if (!ObjectUtil.isEmpty(priceMap)) {
            String feeUsdtAmt = CoinBalanceUtils.transferCoinBalance(priceMap, feeCoinCode, Constants.COIN_CODE_USDT, feeAmt);
            String swapUsdtAmt = CoinBalanceUtils.transferCoinBalance(
                    priceMap,
                    orderDO.getDepositCoinCode().getTransferCoinCode(),
                    Constants.COIN_CODE_USDT,
                    orderDO.getDepositCoinAmt()
            );
            orderDO.setFeeUsdtAmt(feeUsdtAmt);
            orderDO.setSwapUsdtAmt(swapUsdtAmt);
        }

        orderDO.setExpectReceiveCoinAmt(orderDO.getReceiveCoinAmt());
        orderDO.setCreateTime(new Date());
        log.info( "FeeRateFilter.filter save order is:{}", orderDO);
        coinOrderRepository.save(orderDO);

    }

    public SwapVO buildSwapVO(OrderDO orderDO, AggrSwapResp aggrSwapResp) {
        SwapVO  vo= new SwapVO();
        vo.setOrderId(orderDO.getOrderId());
        vo.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        vo.setReceiveCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
        vo.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        vo.setReceiveCoinAmt(orderDO.getReceiveCoinAmt());
        vo.setDepositCoinState(orderDO.getDepositCoinState());
        vo.setDepositCoinFeeAmt(orderDO.getDepositCoinFeeAmt());
        vo.setDepositCoinFeeRate(orderDO.getDepositCoinFeeRate());
        vo.setDepositCoinFeeAmt(orderDO.getDepositCoinFeeAmt());
        vo.setDestinationAddr(orderDO.getDestinationAddr().getAddr());
        vo.setRefundAddr(orderDO.getRefundAddr().getAddr());
        vo.setDetailState(orderDO.getDetailState().getCode());
        vo.setChainFee(orderDO.getMarketInfoDO().getChainFee());
        vo.setInstantRate(orderDO.getMarketInfoDO().getInstantRate());
        vo.setOrderModel(orderDO.getDepositModel().getCode());
        vo.setTxInfo((JSONObject) JSON.toJSON(aggrSwapResp));

        if(!ObjectUtil.isEmpty(orderDO.getDealFinishTime())){
            vo.setDealFinishTime(DateUtil.format(orderDO.getDealFinishTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        if(!ObjectUtil.isEmpty(orderDO.getCreateTime())){
            vo.setCreateTime(DateUtil.format(orderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        return vo;
    }

    public AggrSwapResp swapByAggr(OrderDO orderDO, AggrQuoteResp quote, CoinListPO depositCoin, CoinListPO receiveCoin) {
        String decimal = NumberValidationUtils.pow(10, depositCoin.getCoinDecimal());
        String fromTokenAmount = NumberValidationUtils.multiply(orderDO.getDepositCoinAmt(), decimal, Constants.SYS_DECIMAL_NUMBER_12);


        String slippage = NumberValidationUtils.divide(orderDO.getSlippage(), "100", Constants.SYS_DECIMAL_NUMBER_12);
        String multiply = NumberValidationUtils.multiply(quote.getAmountOutMin(), slippage, Constants.SYS_DECIMAL_NUMBER_12);
        String amountOutMin = NumberValidationUtils.subtract(quote.getAmountOutMin(), multiply, Constants.NUMBER_0);

        AggrSwapResp swapResp = aggrClient.swap(AggrSwapReq.builder()
                .equipmentNo(orderDO.getUserDO().getEquipmentNo())
                .sourceFlag(orderDO.getSourceFlag())
                .fromTokenAddress(depositCoin.getNftContact())
                .fromTokenChain(depositCoin.getMainNetwork())
                .toTokenAddress(receiveCoin.getNftContact())
                .toTokenChain(receiveCoin.getMainNetwork())
                .fromTokenAmount(fromTokenAmount)
                .fromAddress(orderDO.getRefundAddr().getAddr())
                .toAddress(orderDO.getDestinationAddr().getAddr())
                .amountOutMin(amountOutMin)
                .slippage(orderDO.getSlippage())
                .dex(quote.getDex())
                .relateOrderId(orderDO.getRelateOrderId())
                .crossDetails(quote.getCrossDetails())
                .build());

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(swapResp) || ObjectUtil.isEmpty(swapResp.getData()), ResponseErrorCodeEnum.CODE50029);
        return swapResp;
    }


    /**
     * @param req
     * @return
     */
    public String noGasSwap(NoGasSwapReq req) {

        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_NO_GAS_ORDER_ID + req.getOrderId(),
                0,
                5)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }


        CoinOrderPO coinOrderPO = coinOrderMapper.selectByOrderId(req.getOrderId());
        CoinListPO coinListPO = coinListMapper.selectByCoinCode(coinOrderPO.getDepositCoinCode());
        CoinListExtPO params = new CoinListExtPO();
        params.setMainNetwork(coinListPO.getMainNetwork());
        params.setNftContact("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
        List<CoinListPO> mainCoinCode = coinListMapper.selectByParams(params);
        CallDataInfoPO callDataInfoPO = callDataInfoMapper.selectByOrderId(req.getOrderId());

        //校验
        checkNoGasSwap(req, coinOrderPO, callDataInfoPO, coinListPO, mainCoinCode);

        //获取 transactionHash
        String transactionHash;
        if(coinListPO.getMainNetwork().equalsIgnoreCase("TRX")){
            JSONObject rawTransaction = JSON.parseObject(req.getRawTransaction());
            transactionHash = rawTransaction.getString("txID");
        }else {
            transactionHash = dexClient.getTransactionHash(req.getRawTransaction());
        }
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(transactionHash), ResponseErrorCodeEnum.CODE50017);

        //更新库
        callDataInfoPO.setR(req.getR());
        callDataInfoPO.setS(req.getS());
        callDataInfoPO.setV(req.getV());
        callDataInfoPO.setStatus(CallDataInfoDO.StatusEnum.wait_detect.getCode());
        callDataInfoPO.setRawTransaction(req.getRawTransaction());
        callDataInfoPO.setTransactionHash(transactionHash);
        callDataInfoPO.setUpdateTime(new Date());
        callDataInfoMapper.updateByPrimaryKeySelective(callDataInfoPO);

        return transactionHash;
    }


    @SneakyThrows
    private void checkNoGasSwap(NoGasSwapReq req, CoinOrderPO coinOrderPO, CallDataInfoPO callDataInfoPO, CoinListPO coinListPO, List<CoinListPO> mainCoinCode) {

        //校验订单
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinOrderPO)
                        || ObjectUtil.isEmpty(coinOrderPO.getFeeModel())
                        || !coinOrderPO.getFeeModel().equalsIgnoreCase(Constants.NO_GAS),
                ResponseErrorCodeEnum.ORDER_NOT_EXIST);

        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(mainCoinCode) || mainCoinCode.size() != 1, ResponseErrorCodeEnum.CODE50013);
        BusinessException.thorwExceptionIfTrue(mainCoinCode.get(0).getCoinCode().equals(coinOrderPO.getDepositCoinCode()), ResponseErrorCodeEnum.CODE50013);

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(callDataInfoPO)
                        || !callDataInfoPO.getStatus().equals(CallDataInfoDO.StatusEnum.wait_activation.getCode())
                        || !coinOrderPO.getDetailState().equals(Constants.DETAIL_STATE_wait_deposit_send)
                        || ObjectUtil.isEmpty(coinOrderPO.getFeeModel())
                        || !coinOrderPO.getFeeModel().equalsIgnoreCase(Constants.NO_GAS),
                ResponseErrorCodeEnum.CODE50015
        );

        //是否开启免 gas
        String enable = DataUtils.getConfig(Constants.ENABLE_NO_GAS);
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(enable) || !enable.equals(Constants.FLAG_Y), ResponseErrorCodeEnum.CODE50012);

        //校验用户原币链上够不够
        String coinCodeBalance = BlockChainUtils.getCoinCodeBalance(coinOrderPO.getDepositCoinCode(), coinOrderPO.getRefundAddr());
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinCodeBalance)
                        || NumberValidationUtils.compare(coinCodeBalance, coinOrderPO.getDepositCoinAmt()) < 0,
                ResponseErrorCodeEnum.CODE50014);

        //校验链是否支持
        List<String> noGasMainNetList = Arrays.asList(applicationUtils.getNoGasMainNet().split(","));
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinListPO)
                        || ObjectUtil.isEmpty(coinListPO.getMainNetwork())
                        || coinListPO.getNftContact().equalsIgnoreCase("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee")
                        || !noGasMainNetList.contains(coinListPO.getMainNetwork()),
                ResponseErrorCodeEnum.CODE50013);

        //存币数量 - (gas转换成原币 * 10)  >  存币的最少范围
        String gas = callDataInfoPO.getGasFee();
        String newRate = RateUtils.getNewRate(
                new CoinDO(mainCoinCode.get(0).getCoinCode()).getTransferCoinCode(),
                new CoinDO(coinOrderPO.getDepositCoinCode()).getTransferCoinCode()
        );
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(newRate),  ResponseErrorCodeEnum.CODE50015);
        JSONObject swftcDepth = JSON.parseObject(newRate).getJSONObject("depth");
        String mainCoinRate = swftcDepth.getJSONArray("5").getString(1);
        String gasAmt = NumberValidationUtils.multiply(gas, mainCoinRate, Constants.SYS_DECIMAL_NUMBER_12);
        String multiply = NumberValidationUtils.multiply(gasAmt, applicationUtils.getNoGasMultiple(), Constants.NUMBER_6);
        String subtract = NumberValidationUtils.subtract(coinOrderPO.getDepositCoinAmt(), multiply, Constants.NUMBER_6);

        if(NumberValidationUtils.compare(subtract, coinOrderPO.getDepositMin()) < 0){
            String min = NumberValidationUtils.multiply(NumberValidationUtils.add(multiply, coinOrderPO.getDepositMin(), Constants.NUMBER_6), Constants.noGasMinAndMaxRange, Constants.SYS_DECIMAL_NUMBER_4);
            throw new BusinessException(ResponseErrorCodeEnum.CODE50016.getCode(),
                    ResponseErrorCodeEnum.CODE50016.getMsg() + "[" + min + "," + coinOrderPO.getDepositMax() + "]");
        }

        //校验用户签名数据
        this.verifyTransAction(req, coinOrderPO, callDataInfoPO, mainCoinCode.get(0), coinListPO);
    }


    private void verifyTransAction(NoGasSwapReq req, CoinOrderPO coinOrderPO, CallDataInfoPO callDataInfoPO, CoinListPO mainCoinCode, CoinListPO depositCoinCode) {
        //验证 call_data
        String rawTransaction = req.getRawTransaction();
        if(!rawTransaction.contains(callDataInfoPO.getCallData().substring(2))){
            throw new BusinessException(ResponseErrorCodeEnum.CODE50017);
        }

        if(depositCoinCode.getMainNetwork().equalsIgnoreCase("TRX")){
            JSONObject jsonObject = JSON.parseObject(rawTransaction);
            JSONObject transaction = JSON.parseObject(callDataInfoPO.getTxInfo());
            boolean verify = TronUtils.verify(jsonObject.getString("txID"), jsonObject.getJSONArray("signature").getString(0), callDataInfoPO.getUserAddress());
            if(!verify){
                throw new BusinessException(ResponseErrorCodeEnum.CODE50017);
            }
            JSONObject account = TronUtils.getaccount(callDataInfoPO.getUserAddress());
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(account), ResponseErrorCodeEnum.CODE50018);
            BusinessException.thorwExceptionIfTrue(!TronUtils.checkOwner(account, callDataInfoPO.getUserAddress()), ResponseErrorCodeEnum.CODE50015);


            JSONObject userParams = jsonObject.getJSONObject("raw_data")
                    .getJSONArray("contract")
                    .getJSONObject(0);
            JSONObject ourParams = transaction.getJSONObject("raw_data")
                    .getJSONArray("contract")
                    .getJSONObject(0);

            BusinessException.thorwExceptionIfTrue(!userParams.getString("type").equalsIgnoreCase(ourParams.getString("type"))
                            || !userParams.getJSONObject("parameter").getString("type_url").equalsIgnoreCase(ourParams.getJSONObject("parameter").getString("type_url"))
                            || !transaction.getString("txID").equalsIgnoreCase(jsonObject.getString("txID"))
                            || !jsonObject.getJSONObject("raw_data").getLong("expiration").equals(transaction.getJSONObject("raw_data").getLong("expiration")),

                    ResponseErrorCodeEnum.CODE50017);

            JSONObject userValue = userParams.getJSONObject("parameter").getJSONObject("value");
            JSONObject ourValue = ourParams.getJSONObject("parameter").getJSONObject("value");
            BusinessException.thorwExceptionIfTrue(!userValue.getString("data").equalsIgnoreCase(ourValue.getString("data"))
                            || !userValue.getString("owner_address").equalsIgnoreCase(ourValue.getString("owner_address"))
                            || !userValue.getString("contract_address").equalsIgnoreCase(ourValue.getString("contract_address")) ,
                    ResponseErrorCodeEnum.CODE50017);
        }else {

            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(req.getR())
                            || ObjectUtil.isEmpty(req.getS())
                            || ObjectUtil.isEmpty(req.getV()),
                    ResponseErrorCodeEnum.PARAMS_NOT_NULL);

            //校验用户签名数据
            boolean b = dexClient.verifyTransAction(VerifyTransActionReq.builder()
                    .chain(mainCoinCode.getMainNetwork())
                    .rawTransaction(req.getRawTransaction())
                    .r(req.getR())
                    .s(req.getS())
                    .v(req.getV())
                    .fromAddress(coinOrderPO.getRefundAddr())
                    .callData(callDataInfoPO.getCallData())
                    .contact(depositCoinCode.getNftContact())
                    .gasPrice(callDataInfoPO.getGasPrice())
                    .gasLimit(callDataInfoPO.getGasLimit())
                    .build());

            if(!b){
                throw new BusinessException(ResponseErrorCodeEnum.CODE50017);
            }
        }

    }

//    public String estimateGasByData(CoinOrderPO coinOrderPO, CoinListPO coinListPO, CoinListPO depositCoinCode) {
//
//        EstimateGasTransferResp estimateGasTransferResp = dexClient.estimateGasTransfer(EstimateGasTransferReq.builder()
//                .from(coinOrderPO.getRefundAddr())
//                .to(coinOrderPO.getPlatformAddr())
//                .chain(coinListPO.getMainNetwork())
//                .contract(depositCoinCode.getNftContact())
//                .value(coinOrderPO.getDepositCoinAmt())
//                .decimail(depositCoinCode.getCoinDecimal())
//                .build());
//
//        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(estimateGasTransferResp), ResponseErrorCodeEnum.CODE50015);
//
//        //上浮
//        String increaseScale = NumberValidationUtils.add("1", applicationUtils.getNoGasIncrease(), Constants.NUMBER_6);
//        return NumberValidationUtils.multiply(estimateGasTransferResp.getGas(), increaseScale, Constants.NUMBER_6);
//    }


    public void insertNoGasInfo(CallDataInfoDO callDataInfoDO) {
        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_NO_GAS_ORDER_ID + callDataInfoDO.getRelationOrderId(),
                0,
                5)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }

        //存库
        callDataInfoRepository.save(callDataInfoDO);
    }
    public String getExploreUrl (String code, String address) {
        try {
            JSONObject exploreObj = JSON.parseObject(CopyData.getExplore(code));
            if (exploreObj.containsKey("ADDR_URL")) {
                String url = exploreObj.getString("ADDR_URL");
                return url + address;
            } else {
                return "";
            }
        } catch (Exception e){
            return "";
        }
    }
    public String getExploreUrlHash (String code, String hash){
        try {
            JSONObject exploreObj = JSON.parseObject(CopyData.getExplore(code));
            String url = exploreObj.getString("TRANS_URL");
            if (!"/".equals(String.valueOf(url.charAt(url.length() - 1)))) {
                url = url + "/";
            }
            return url + hash;
        } catch (Exception e){
            return "";
        }
    }

    public AccountExchangeVO buildAccountExchangeVO(OrderDO orderDO, AggrSwapResp aggrSwapResp) {
        AccountExchangeVO accountExchangeVO = this.buildAccountExchangeVO(orderDO);
        accountExchangeVO.setTxInfo((JSONObject) JSON.toJSON(aggrSwapResp));
        return accountExchangeVO;
    }

    public void placeSwapDetal(OrderDO orderDO, CoinListPO usdtListPO, AggrQuoteResp quote) {
        CoinOrderSwapDetailPO record = new CoinOrderSwapDetailPO();
        record.setOrderId(orderDO.getOrderId());
        record.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        record.setDepositCoinAmt(orderDO.getDepositCoinAmt());
        record.setReceiveCoinCode(usdtListPO.getCoinCode());
        record.setReceiveCoinAmt(NumberValidationUtils.cutByPoint(quote.getToAmount(), Constants.NUMBER_6));
        record.setRelateOrderId(orderDO.getRelateOrderId());
        record.setStatus(Constants.DETAIL_STATE_wait_deposit_send);
        record.setCreateTime(new Date());
        record.setUpdateTime(new Date());
        coinOrderSwapDetailMapper.insertSelective(record);
    }
}
