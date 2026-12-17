package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.unit.DataUnit;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderExtPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderMapper;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.path.*;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.domain.event.PlaceNftOrderEvent;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.repository.SwftNftOrderRepository;
import com.swftcoin.swap.domain.translator.NftOrderTranslator;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftItemReq;
import com.swftcoin.swap.infrastructure.client.path.req.SwapReq;
import com.swftcoin.swap.infrastructure.client.path.resp.CommonSwapResp;
import com.swftcoin.swap.infrastructure.client.path.resp.PathQuoteResp;
import com.swftcoin.swap.infrastructure.client.path.resp.QueryNftItemResp;
import com.swftcoin.swap.infrastructure.client.path.resp.SwapResp;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Slf4j
public class PathDomainService {
    private static final String REDIS_LOCK_PLACE_NFT_ORDER= "lock-place-nft-order:";
    private static String REDIS_MODIFY_NFT_ORDER_TX_ID = "swft-swap-center-modifyNftTxId:";


    @Autowired
    private SwftNftOrderRepository swftNftOrderRepository;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private NftOrderTranslator nftOrderTranslator;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private PathClient pathClient;

    @Autowired
    private SwftNftOrderMapper swftNftOrderMapper;




    public QuoteVO buildQuoteVO(PathQuoteResp resp, String userCoinCode, String orderSide) {
        QuoteVO vo = new QuoteVO();
        if(orderSide.equals("1")){
            vo.setFromTokenAmount(resp.getUserCoinAmt());
            vo.setFromTokenDecimal("0");
            vo.setToTokenAmount(resp.getToTokenAmount());
            vo.setToTokenDecimal(resp.getToTokenDecimal());
            vo.setFeeAmt(resp.getFeeAmt());
            vo.setChainFeeAmt(resp.getChainFeeAmt());
            vo.setSlippage(resp.getSlippage());
        }else {
            vo.setFromTokenAmount(resp.getFromTokenAmount());
            vo.setFromTokenDecimal(resp.getFromTokenDecimal());
            vo.setToTokenAmount(resp.getUserCoinAmt());
            vo.setToTokenDecimal("0");
        }

        vo.setDex(resp.getDex());
        vo.setPath(resp.getPath());
        vo.setFee(resp.getFee());
        vo.setFeeToken(resp.getFeeToken());
        vo.setLogoUrl(resp.getLogoUrl());
        vo.setPaymentInfo(resp.getPaymentInfo());
        vo.setBuyWithOrigin(resp.getBuyWithOrigin());
        vo.setTxInfo(resp.getTxInfo());
        vo.setUserCoinAmt(resp.getUserCoinAmt());
        vo.setBaseCoinCode(resp.getBaseCoinCode());
        vo.setPlatformId(resp.getPlatformId());
        vo.setUserCoinCode(userCoinCode);
        return vo;
    }

    /**
     * 下单
     * @param nftOrderDO
     * @return
     */
    public void placeOrder(NftOrderDO nftOrderDO) {
        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_PLACE_NFT_ORDER + nftOrderDO.getUserDO().getEquipmentNo(),
                0,
                5)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }


        //存表
        nftOrderDO.setOrderStatus(NftOrderDO.OrderStatusEnum.wait_approve);
        swftNftOrderRepository.save(nftOrderDO);


        //发布下单成功后事件-未来扩展
        applicationContext.publishEvent(PlaceNftOrderEvent.buildEvent(nftOrderDO));
    }


    /**
     * 封装返回值
     * @param nftOrderDO
     * @return
     */
    public PlaceNftOrderVO buildPlaceOrderVO(NftOrderDO nftOrderDO) {
        PlaceNftOrderVO vo =new PlaceNftOrderVO();
        vo.setOrderId(nftOrderDO.getOrderId());
        vo.setPlatformAddr(nftOrderDO.getPlatformAddr().getAddr());
        vo.setDepositCoinCode(nftOrderDO.getDepositCoinCode());
        vo.setDepositCoinAmt(nftOrderDO.getDepositCoinAmt());
        vo.setReceiveCoinCode(nftOrderDO.getReceiveCoinCode());
        vo.setReceiveCoinAmt(nftOrderDO.getReceiveCoinAmt());
        vo.setOrderStatus(nftOrderDO.hideDetailState().getOrderStatus().getCode());
        vo.setUserAddr(nftOrderDO.getUserAddr().getAddr());
        vo.setEquipmentNo(nftOrderDO.getUserDO().getEquipmentNo());
        vo.setOrderSide(nftOrderDO.getOrderSide().getCode());
        vo.setRouter("NFT");
        vo.setDestinationAddr(nftOrderDO.getUserAddr().getAddr());
        vo.setRefundAddr(nftOrderDO.getRefundAddr());
        vo.setIsNft(vo.getOrderSide().equals("1") ? "buy" : "sell");
        vo.setNftId(nftOrderDO.getNftId());
        vo.setNftLogoUrl(nftOrderDO.getNftLogoUrl());
        vo.setNftName(nftOrderDO.getNftName());
        CommonSwapResp commonSwapResp = nftOrderDO.getCommonSwapResp();
        vo.setSwapInfo(JSON.toJSONString(commonSwapResp));
        vo.setDex(nftOrderDO.getDex());
        vo.setBaseCoinCode(nftOrderDO.getBaseCoinCode().getCoinCode());
        vo.setBaseCoinCodeChain(nftOrderDO.getBaseCoinCodeChain());
        //如果是卖 nft,需要生成交易 hash,前端调用钱包将币转到复用地址中
//        if(vo.getOrderSide().equals("0")){
//            SwapReq req = new SwapReq();
//            req.setTxInfo(nftOrderDO.getTxInfo());
//            req.setEquipmentNo(nftOrderDO.getUserDO().getEquipmentNo());
//            req.setOrderSide("0");
//            req.setPlatformId(nftOrderDO.getPlatformId());
//            req.setUserAddr(nftOrderDO.getPlatformAddr().getAddr());
//            SwapResp swap = pathClient.swap(req);
//            if(ObjectUtil.isEmpty(swap)){
//                throw new BusinessException(ResponseErrorCodeEnum.OPERATION_FAILED);
//            }
//            vo.setTxInfo(JSON.parseObject(JSON.toJSONString(swap)));
//        }
        return vo;
    }


    /**
     * 修改存币 hash
     * @param orderDO
     * @return
     */
    public String modifyDepositTxId(NftOrderDO orderDO) {

        orderDO.getUserDO().setIp(null);
        orderDO.getUserDO().setPort(null);
        List<NftOrderDO> nftOrderDOS = swftNftOrderRepository.find(orderDO);

        if(!CollectionUtils.isEmpty(nftOrderDOS) && nftOrderDOS.size() == 1){
            NftOrderDO order = nftOrderDOS.get(0);
            if(!ObjectUtil.isEmpty(order.getDepositHash())){
                return "该订单哈希已存在";
            }
            //校验 hash 是否重复
            SwftNftOrderExtPO swftNftOrderPO = new SwftNftOrderExtPO();
            swftNftOrderPO.setDepositHash(orderDO.getModifyDepositHash());
            List<SwftNftOrderPO> swftNftOrderPOS = swftNftOrderMapper.selectByParams(swftNftOrderPO);
            if(!CollectionUtils.isEmpty(swftNftOrderPOS)){
                return "该订单哈希已存在";
            }

            if(RedissLockUtil.tryLockLog(REDIS_MODIFY_NFT_ORDER_TX_ID + orderDO.getOrderId(), 0, 5)){
                log.info("[visit modifyDepositTxId] orderId: {}, modifyDepositTxId: {}", order.getOrderId(), orderDO.getModifyDepositHash());
                return swftNftOrderRepository.updateDepositTxid(order.getId(), orderDO.getModifyDepositHash())
                        > 0 ? Constants.SUCCESS: Constants.FAIL;
            }
        }
        return Constants.FAIL;
    }


    public NftOrderDO findTradeUnique(NftOrderDO nftOrderDO) {
        //查询
        List<NftOrderDO> list = findTrade(nftOrderDO);

        if(!CollectionUtils.isEmpty(list)){
            //设置 nft 相关信息
            List<String> nftId = list.stream()
                    .map(NftOrderDO::getNftId)
                    .filter(id -> !ObjectUtil.isEmpty(id))
                    .collect(Collectors.toList());

            if(!CollectionUtils.isEmpty(nftId)){
                QueryNftItemReq req = new QueryNftItemReq();
                req.setIdIn(StringUtils.join(nftId, ","));
                QueryNftItemResp queryNftItemResp = pathClient.queryNftItem(req);
                Map<Long, QueryNftItemResp.Assets> swftNftItemsPOMap = Optional.ofNullable(queryNftItemResp)
                        .map(QueryNftItemResp::getAssets)
                        .map(x -> x.stream().collect(Collectors.toMap(QueryNftItemResp.Assets::getLongId, Function.identity())))
                        .orElse(new HashMap<>());

                list.stream()
                        .filter(x -> !ObjectUtil.isEmpty(x.getNftId()))
                        .forEach(x ->{
                            if(swftNftItemsPOMap.containsKey(Long.parseLong(x.getNftId()))){
                                x.setNftName(swftNftItemsPOMap.get(Long.parseLong(x.getNftId())).getName());
                                x.setNftLogoUrl(swftNftItemsPOMap.get(Long.parseLong(x.getNftId())).getImageUrl());
                            }
                });
            }

        }
        return CollectionUtils.isEmpty(list) ? new NftOrderDO() : list.get(0);
    }

    public List<NftOrderDO> findTrade(NftOrderDO nftOrderDO) {
        return swftNftOrderRepository.find(nftOrderDO);
    }


    public QueryNftOrderStateVO buildQueryNftOrderStateVO(NftOrderDO nftOrderDO) {
        QueryNftOrderStateVO vo = new QueryNftOrderStateVO();
        vo.setPlatformAddr(nftOrderDO.getPlatformAddr().getAddr());
        vo.setDepositCoinCode(nftOrderDO.getDepositCoinCode());
        vo.setDepositCoinAmt(nftOrderDO.getDepositCoinAmt());
        vo.setReceiveCoinCode(nftOrderDO.getReceiveCoinCode());
        vo.setReceiveCoinAmt(nftOrderDO.getReceiveCoinAmt());
        vo.setOrderSide(nftOrderDO.getOrderSide().getCode());
        vo.setUserAddr(nftOrderDO.getUserAddr().getAddr());
        vo.setEquipmentNo(nftOrderDO.getUserDO().getEquipmentNo());
        vo.setOrderStatus(nftOrderDO.getOrderStatus().getCode());
        vo.setDepositTxid(nftOrderDO.getDepositHash());
        vo.setOrderId(nftOrderDO.getOrderId());
        vo.setRefundCoinAmt(nftOrderDO.getRefundCoinAmt());
        vo.setTransactionHash(nftOrderDO.getTransactionHash());
        vo.setNftLogoUrl(nftOrderDO.getNftLogoUrl());
        vo.setNftId(nftOrderDO.getNftId());
        vo.setCreateTime(DateUtil.format(nftOrderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        vo.setNftName(nftOrderDO.getNftName());
        vo.setDestinationAddr(nftOrderDO.getUserAddr().getAddr());
        vo.setRefundAddr(nftOrderDO.getRefundAddr());
        vo.setRouter("NFT");
        if(nftOrderDO.getOrderSide().equals(NftOrderDO.OrderSideEnum.buy)){
            vo.setDepositHashExplore(new CoinDO(nftOrderDO.getDepositCoinCode()).getExploreTransUrl() + nftOrderDO.getDepositHash());
            vo.setReceiveHashExplore(nftOrderDO.getBaseCoinCode().getExploreTransUrl() + nftOrderDO.getTransactionHash());
            vo.setIsNft("buy");
        }else {
            vo.setReceiveHashExplore(new CoinDO(nftOrderDO.getReceiveCoinCode()).getExploreTransUrl() + nftOrderDO.getTransactionHash());
            vo.setDepositHashExplore(nftOrderDO.getBaseCoinCode().getExploreTransUrl() + nftOrderDO.getDepositHash());
            vo.setIsNft("sell");
        }

        if(nftOrderDO.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.fail)){
            vo.setRefundDepositTxid(nftOrderDO.getTransactionHash());
            if(nftOrderDO.getOrderSide().equals(NftOrderDO.OrderSideEnum.buy)){
                vo.setRefundHashExplore(new CoinDO(nftOrderDO.getDepositCoinCode()).getExploreTransUrl() + nftOrderDO.getTransactionHash());
            }else {
                vo.setRefundHashExplore(nftOrderDO.getBaseCoinCode().getExploreTransUrl() + nftOrderDO.getTransactionHash());
            }
        }else {
            vo.setTransactionId(nftOrderDO.getTransactionHash());
        }
        return vo;
    }

    /**
     * 查询交易记录
     * @param nftOrderDO
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PageInfo<List<NftOrderDO>> findTradePage(NftOrderDO nftOrderDO, Integer pageNum, Integer pageSize) {
        PageInfo<List<NftOrderDO>> tradePage = swftNftOrderRepository.findTradePage(nftOrderDO, pageNum, pageSize);

        if(!CollectionUtils.isEmpty(tradePage.getPageContent())) {
            //设置 nft 相关信息
            List<String> nftId = tradePage.getPageContent().stream()
                    .map(NftOrderDO::getNftId)
                    .filter(id -> !ObjectUtil.isEmpty(id))
                    .collect(Collectors.toList());

            if (!CollectionUtils.isEmpty(nftId)) {
//                SwftNftItemsExtPO po = new SwftNftItemsExtPO();
//                po.setIdIn(nftId);
//                Map<Long, SwftNftItemsPO> swftNftItemsPOMap = swftNftItemsMapper.selectByParams(po)
//                        .stream().collect(Collectors.toMap(SwftNftItemsPO::getId, Function.identity()));

                QueryNftItemReq req = new QueryNftItemReq();
                req.setIdIn(StringUtils.join(nftId, ","));
                QueryNftItemResp queryNftItemResp = pathClient.queryNftItem(req);
                Map<Long, QueryNftItemResp.Assets> swftNftItemsPOMap = Optional.ofNullable(queryNftItemResp)
                        .map(QueryNftItemResp::getAssets)
                        .map(x -> x.stream().collect(Collectors.toMap(QueryNftItemResp.Assets::getLongId, Function.identity())))
                        .orElse(new HashMap<>());

                tradePage.getPageContent().stream()
                        .filter(x -> !ObjectUtil.isEmpty(x.getNftId()))
                        .forEach(x -> {
                            if (swftNftItemsPOMap.containsKey(Long.parseLong(x.getNftId()))) {
                                x.setNftName(swftNftItemsPOMap.get(Long.parseLong(x.getNftId())).getName());
                                x.setNftLogoUrl(swftNftItemsPOMap.get(Long.parseLong(x.getNftId())).getImageUrl());
                            }
                        });
            }
        }

        return tradePage;
    }

    public PageInfo<List<QueryAllNftTradeVO>> buildQueryAllNftTradeVO(PageInfo<List<NftOrderDO>> orderListDO) {
        PageInfo<List<QueryAllNftTradeVO>> vo = new PageInfo<>();
        vo.setPageNo(orderListDO.getPageNo());
        vo.setPageSize(orderListDO.getPageSize());
        vo.setTotalCount(orderListDO.getTotalCount());
        vo.setTotalPage(orderListDO.getTotalPage());
        vo.setPageContent(toQueryAllNftTradeVO(orderListDO.getPageContent()));
        return vo;
    }

    private List<QueryAllNftTradeVO> toQueryAllNftTradeVO(List<NftOrderDO> pageContent) {
        List<QueryAllNftTradeVO> list = new ArrayList<>();

        Optional.ofNullable(pageContent)
                .filter(x -> !CollectionUtils.isEmpty(x))
                .ifPresent(x ->  x.forEach(entity -> list.add
                        (
                                //封装返回类
                                toQueryAllTradeVO(
                                        //转变状态
                                        entity.hideDetailState()
                                                .build()
                                )
                        )));
        return list;
    }

    private QueryAllNftTradeVO toQueryAllTradeVO(NftOrderDO nftOrderDO) {
        QueryAllNftTradeVO vo = new QueryAllNftTradeVO();
        vo.setPlatformAddr(nftOrderDO.getPlatformAddr().getAddr());
        vo.setDepositCoinCode(nftOrderDO.getDepositCoinCode());
        vo.setDepositCoinAmt(nftOrderDO.getDepositCoinAmt());
        vo.setReceiveCoinCode(nftOrderDO.getReceiveCoinCode());
        vo.setReceiveCoinAmt(nftOrderDO.getReceiveCoinAmt());
        vo.setOrderSide(nftOrderDO.getOrderSide().getCode());
        vo.setUserAddr(nftOrderDO.getUserAddr().getAddr());
        vo.setEquipmentNo(nftOrderDO.getUserDO().getEquipmentNo());
        vo.setOrderStatus(nftOrderDO.getOrderStatus().getCode());
        vo.setCreateTime(DateUtil.format(nftOrderDO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        vo.setNftName(nftOrderDO.getNftName());
        vo.setNftLogoUrl(nftOrderDO.getNftLogoUrl());
        vo.setIsNft(vo.getOrderSide().equals("1") ? "buy" : "sell");
        vo.setOrderId(nftOrderDO.getOrderId());
        vo.setRefundCoinAmt(nftOrderDO.getRefundCoinAmt());
        vo.setTransactionHash(nftOrderDO.getTransactionHash());
        vo.setRouter("NFT");
        vo.setRefundAddr(nftOrderDO.getRefundAddr());
        return vo;
    }
}
