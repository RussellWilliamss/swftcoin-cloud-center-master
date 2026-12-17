package com.swftcoin.swap.application.applicationservice;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.swftcoin.db.dao.baseWallet.BaseWalletMapper;
import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressExtPO;
import com.swftcoin.db.dao.platformAddress.PlatformAddressMapper;
import com.swftcoin.db.dao.platformAddress.PlatformAddressPO;
import com.swftcoin.db.dao.ploUserAssetsInfo.PloUserAssetsInfoMapper;
import com.swftcoin.db.dao.ploUserAssetsInfo.PloUserAssetsInfoPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.exception.NoRollbackException;
import com.swftcoin.swap.api.request.path.*;
import com.swftcoin.swap.api.request.swap.ModifyOrderHashReq;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.path.*;
import com.swftcoin.swap.application.bizFilter.path.PathBizFilter;
import com.swftcoin.swap.application.validation.path.PathSwapValidation;
import com.swftcoin.swap.domain.domainservice.MarketInfoDomainService;
import com.swftcoin.swap.domain.domainservice.PathDomainService;
import com.swftcoin.swap.domain.model.nft.NftBaseInfoDO;
import com.swftcoin.swap.domain.model.nft.NftListDO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.template.nft.AbsSource;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.PathGetOwnedAssetsReq;
import com.swftcoin.swap.infrastructure.client.path.req.PathQuoteReq;
import com.swftcoin.swap.infrastructure.client.path.resp.PathGetOwnedAssetsResp;
import com.swftcoin.swap.infrastructure.client.path.resp.PathQuoteResp;
import com.swftcoin.swap.infrastructure.utils.DateUtil;
import com.swftcoin.swap.infrastructure.utils.VerifyUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class PathApplicationService {


    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private BaseWalletMapper baseWalletMapper;

    @Autowired
    private PlatformAddressMapper platformAddressMapper;

    @Autowired
    private PloUserAssetsInfoMapper ploUserAssetsInfoMapper;

    @Autowired
    private List<AbsSource> absSource;

    @Autowired
    private PathClient pathClient;

    @Autowired
    private MarketInfoDomainService marketInfoDomainService;

    @Autowired
    private PathDomainService pathDomainService;

    @Autowired
    private List<PathSwapValidation> pathSwapValidation;

    @Autowired
    private List<PathBizFilter> pathBizFilter;


    /**
     * 更新发币hash 退币hash
     * @param req
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public String modifyOrderHash(ModifyOrderHashReq req) {
        String orderId = req.getOrderId();
        String hash = req.getHash();
        if (!VerifyUtils.checkEvmHash(hash)){
            return "hash不合法";
        }
        List<String> receiveStatus = new ArrayList<>(Arrays.asList(
                Constants.DETAIL_STATE_wait_receive_confirm,
                Constants.DETAIL_STATE_wait_receive_confirm_error));
        List<String> refundStatus = new ArrayList<>(Arrays.asList(
                Constants.DETAIL_STATE_wait_refund_confirm,
                Constants.DETAIL_STATE_wait_refund_confirm_error));
        CoinOrderPO coinOrderPO = coinOrderMapper.selectByOrderId(orderId);
        if (!ObjectUtils.isEmpty(coinOrderPO)){
            String detailState = coinOrderPO.getDetailState();
            if (receiveStatus.contains(detailState)){
                CoinOrderPO po = new CoinOrderPO();
                po.setOrderId(orderId);
                po.setTransactionId(hash);
                return coinOrderMapper.updateHashByOrderId(po) > 0 ? Constants.SUCCESS : Constants.FAIL;
            }

            if (refundStatus.contains(detailState)){
                CoinOrderPO po = new CoinOrderPO();
                po.setOrderId(orderId);
                po.setRefundDepositTxid(hash);
                return coinOrderMapper.updateHashByOrderId(po) > 0 ? Constants.SUCCESS : Constants.FAIL;
            }
        }
        return Constants.FAIL;
    }

    /**
     * 更新发币交易id
     * @param req
     * @return
     */
//    @Transactional(rollbackFor = Exception.class)
//    public ModifyTransactionIdVO modifyTransactionId(ModifyTransactionIdReq req) {
//
//        CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
//        coinOrderExtPO.setDestinationAddr(req.getDestinationAddr());
//        coinOrderExtPO.setMinCreateTime(DateUtil.getStringByPattern(DateUtil.getNextDate(new Date(), -1), "yyyy-MM-dd HH:mm:ss"));
//        List<CoinOrderPO> coinOrderPOList = coinOrderMapper.selectByParams(coinOrderExtPO);
//
//        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(coinOrderPOList), ResponseErrorCodeEnum.ORDER_NOT_EXIST);
//
//        String orderId = null;
//        for (CoinOrderPO entity : coinOrderPOList) {
//            if ( entity.getReceiveCoinAmt().contains(req.getReceiveCoinAmt())) {
//                entity.setTransactionId(req.getTransactionId());
//                entity.setUpdateTime(new Date());
//                if(entity.getDetailState().equalsIgnoreCase(OrderDO.DetailStateEnum.DETAIL_STATE_wait_receive_confirm_error.getCode())){
//                    entity.setDetailState(OrderDO.DetailStateEnum.DETAIL_STATE_wait_receive_confirm.getCode());
//                }
//                log.info("modifyTransactionId update entity is:{}", JSON.toJSONString(entity));
//                coinOrderMapper.updateByPrimaryKey(entity);
//                orderId = entity.getOrderId();
//                break;
//            }
//        }
//        return new ModifyTransactionIdVO(orderId);
//    }


    /**
     * 获取label
     * @param req
     * @return
     */
    public String queryLabel(QueryLabelReq req) {
        String label = "";
        List<BaseWalletPO> baseWalletPOList = baseWalletMapper.selectByAddress(req.getAddress());
        if (CollectionUtils.isEmpty(baseWalletPOList)) {
            PlatformAddressExtPO platformAddressExtPO = new PlatformAddressExtPO();
            platformAddressExtPO.setAddress(req.getAddress());
            List<PlatformAddressPO> platformAddressEntitys = platformAddressMapper.selectByParams(platformAddressExtPO);
            if (CollectionUtils.isEmpty(platformAddressEntitys)) {
                List<PloUserAssetsInfoPO> ploUserAssetsInfoPOS = ploUserAssetsInfoMapper.selectByCurrencyAddress(req.getAddress());
                if (CollectionUtils.isEmpty(ploUserAssetsInfoPOS)) {
                    label = "";
                }else {
                    label = ploUserAssetsInfoPOS.get(0).getLabel();
                }
            }else {
                label = platformAddressEntitys.get(0).getLabel();
            }

        }else{
            label = baseWalletPOList.get(0).getLabel();
        }

        return label;
    }

    /**
     * 获取基本信息
     * @param req
     * @return
     */
    public GetBaseInfoVO getBaseInfo(GetBaseInfoReq req) {

        //构建模型
        NftBaseInfoDO nftBaseInfoDO = new NftBaseInfoDO(req);

        //查询
        for (AbsSource source : absSource) {
            if(source.getSourceType().equals(nftBaseInfoDO.getSourceType())){
                return source.getBaseInfo(nftBaseInfoDO);
            }
        }

        throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
    }

    /**
     * 获取列表
     * @param req
     * @return
     */
    public GetListVO getLists(GetListReq req) {

        NftListDO nftListDO = new NftListDO(req);

        //查询
        for (AbsSource source : absSource) {
            if(source.getSourceType().equals(nftListDO.getSourceType())){
                return source.getList(nftListDO);
            }
        }

        throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
    }

    /**
     * 询价
     * @param req
     * @return
     */
    public QuoteVO quote(QuoteReq req) {

        //调用 path 获取根本币到 path 的汇率
        PathQuoteResp quoteResp = pathClient.quote(PathQuoteReq.build(req));
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(quoteResp) || ObjectUtil.isEmpty(quoteResp.getBaseCoinCode()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

        //转换 A 币到基本币的汇率想
        marketInfoDomainService.convertRate(quoteResp, req.getOrderSide(), req.getCoinCode(), false, false, null);

        return pathDomainService.buildQuoteVO(quoteResp, req.getCoinCode(), req.getOrderSide());
    }


    /**
     * 询价
     * @param req
     * @return
     */
    public List<QuoteVO> quote2(QuoteReq req) {

        //调用 path 获取根本币到 path 的汇率
        List<PathQuoteResp> quoteRespList = pathClient.quote2(PathQuoteReq.build(req));
        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(quoteRespList), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

        List<QuoteVO> quoteVOList = new ArrayList<>();
        for (PathQuoteResp quoteResp : quoteRespList) {
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(quoteResp)
                    || ObjectUtil.isEmpty(quoteResp.getBaseCoinCode()),
                    ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

            //转换 A 币到基本币的汇率
            marketInfoDomainService.convertRate(quoteResp, req.getOrderSide(), req.getCoinCode(), false, false, null);

            QuoteVO quoteVO = pathDomainService.buildQuoteVO(quoteResp, req.getCoinCode(), req.getOrderSide());
            quoteVOList.add(quoteVO);
        }

        return quoteVOList;
    }


    /**
     * 获取地址拥有的 nft
     * @param req
     * @return
     */
    public PathGetOwnedAssetsResp getOwnedAssets(GetOwnedAssetsReq req) {
        return pathClient.getOwnedAssets(PathGetOwnedAssetsReq.build(req));
    }

    /**
     * 下单接口
     * @param req
     * @return
     */
    @Transactional(rollbackFor = Exception.class, noRollbackFor = NoRollbackException.class)
    public PlaceNftOrderVO placeOrder(PlaceNftOrderReq req) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //构造订单模型
        NftOrderDO orderDO = new NftOrderDO(req, userDO);

        //责任链-校验
        pathSwapValidation.forEach(x -> x.verify(orderDO));

        //责任链-过滤
        pathBizFilter.forEach(x -> x.filter(orderDO));

        //下单
        pathDomainService.placeOrder(orderDO);

        //封装返回值
        return pathDomainService.buildPlaceOrderVO(orderDO);
    }


    /**
     * 修改存币 hash
     * @param req
     * @return
     */
    public String modifyDepositTxId(ModifyOrderTxIdReq req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.PARAMS_NOT_NULL)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //订单模型
        NftOrderDO orderDO = new NftOrderDO(req, userDO);

        return pathDomainService.modifyDepositTxId(orderDO);
    }

    /**
     * 查询订单状态
     * @param req
     * @return
     */
    public QueryNftOrderStateVO queryOrderState(QueryNftOrderStateReq req) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.PARAMS_NOT_NULL)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //查询订单
        NftOrderDO params = new NftOrderDO(userDO, req.getOrderId());
        //不需要作为查询条件
        params.getUserDO().setIp(null);
        params.getUserDO().setPort(null);
        NftOrderDO nftOrderDO = pathDomainService.findTradeUnique(params);

        //封装返回值
        return pathDomainService.buildQueryNftOrderStateVO
                (
                        nftOrderDO.hideDetailState()
                );
    }

    /**
     * 查询所有交易
     * @param req
     * @return
     */
    public PageInfo<List<QueryAllNftTradeVO>> queryAllNftTrade(QueryAllNftTradeReq req) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //构造查询订单模型
        NftOrderDO nftOrderDO = new NftOrderDO(req, userDO);

        //查询兑换记录
        PageInfo<List<NftOrderDO>> orderListDO = pathDomainService.findTradePage(nftOrderDO, req.getPageNo(), req.getPageSize());

        //拼接清单
        return pathDomainService.buildQueryAllNftTradeVO(orderListDO);
    }
}
