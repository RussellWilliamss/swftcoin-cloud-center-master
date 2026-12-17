package com.swftcoin.swap.application.applicationservice;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.Page;
import com.github.pagehelper.page.PageMethod;
import com.google.common.collect.Lists;
import com.swftcoin.db.dao.callDataInfo.CallDataInfoMapper;
import com.swftcoin.db.dao.callDataInfo.CallDataInfoPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.coinOrderCopy.CoinOrderCopyMapper;
import com.swftcoin.db.dao.coinOrderSwapDetail.CoinOrderSwapDetailMapper;
import com.swftcoin.db.dao.configParam.ConfigParamPO;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderExtPo;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderMapper;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderPO;
import com.swftcoin.db.dao.sswapExchangeRecord.SswapExchangeRecordExtPO;
import com.swftcoin.db.dao.sswapExchangeRecord.SswapExchangeRecordMapper;
import com.swftcoin.db.dao.sswapExchangeRecord.SswapExchangeRecordPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.api.request.swap.*;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.api.vo.swap.*;
import com.swftcoin.swap.application.bizFilter.swap.SwapBizFilter;
import com.swftcoin.swap.application.validation.swap.SwapValidation;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.domainservice.*;
import com.swftcoin.swap.domain.model.black.BlackDo;
import com.swftcoin.swap.domain.model.black.BlackListDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.coin.CoinListDO;
import com.swftcoin.swap.domain.model.order.CallDataInfoDO;
import com.swftcoin.swap.domain.model.order.MarketInfoDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.order.OrderListDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.repository.BlackListRepository;
import com.swftcoin.swap.domain.repository.CoinListRepository;
import com.swftcoin.swap.domain.repository.CoinOrderRepository;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrQuoteResp;
import com.swftcoin.swap.infrastructure.client.aggr.resp.AggrSwapResp;
import com.swftcoin.swap.infrastructure.client.dex.DexClient;
import com.swftcoin.swap.infrastructure.client.dex.req.GenerateTxReq;
import com.swftcoin.swap.infrastructure.client.dex.resp.EstimateGasTransferResp;
import com.swftcoin.swap.infrastructure.utils.*;
import javafx.util.Pair;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

@Service
@Slf4j
public class SwapApplicationService {


    @Autowired
    private CoinListRepository coinListRepository;

    @Autowired
    private UserDomainService userDomainService;

    @Autowired
    private CoinDomainService coinDomainService;

    @Autowired
    private OrderDomainService orderDomainService;

    @Autowired
    private CoinOrderRepository coinOrderRepository;

    @Autowired
    private BlackListRepository blackListRepository;

    @Autowired
    private MarketInfoDomainService marketInfoService;

    @Autowired
    private ConfigDomainService configDomainService;

    @Autowired
    private CallDataInfoMapper callDataInfoMapper;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private List<SwapValidation> swapValidation;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private List<SwapBizFilter<OrderDO>> swapBizFilter;

    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private CoinOrderCopyMapper coinOrderCopyMapper;

    @Autowired
    private DexClient dexClient;

    @Autowired
    private SswapExchangeRecordMapper sswapExchangeRecordMapper;

    @Autowired
    private CoinOrderSwapDetailMapper coinOrderSwapDetailMapper;

    @Autowired
    private PettyCoinOrderMapper pettyCoinOrderMapper;


    /**
     * swft 兑换 2.0, 引入 call_data
     * @param swapReq
     * @return
     */
    public SwapVO swap(SwapReq swapReq) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(swapReq)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //构造订单模型
        OrderDO orderDO = new OrderDO(swapReq, userDO)
                .checkSupportCoin()
                .checkEquals()
                .checkAmt()
                .build();


        //是否callDex模式
        if(orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)){

            return this.swapForCallDex(orderDO);
        }

        //复用地址模式
        return SwapVO.build(this.advancedSwap2(orderDO), Constants.ORDER_MODEL_NORMAL);
    }

    /**
     * callDex模式
     * @param orderDO
     * @return
     */
    private SwapVO swapForCallDex(OrderDO orderDO) {

        //责任链-校验(不涉及修改数据)
        log.info("swapForCallDex begin verify, order id is {}", orderDO.getOrderId());
        swapValidation.forEach(x-> x.verify(orderDO));
        log.info("swapForCallDex verify end, order id is {}", orderDO.getOrderId());

        //获取币种列表信息
        CoinListPO depositCoin = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        CoinListPO receiveCoin = coinListMapper.selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(depositCoin.getNftContact())
                                || ObjectUtil.isEmpty(depositCoin.getMainNetwork())
                                || ObjectUtil.isEmpty(depositCoin.getCoinDecimal())
                                || ObjectUtil.isEmpty(receiveCoin.getMainNetwork())
                                || ObjectUtil.isEmpty(receiveCoin.getNftContact())
                        , ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                );


        //调用 aggr 询价, 获取接收数量
        orderDO.setDepositCoinAmt(NumberValidationUtils.cutByPoint(orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_6));
        AggrQuoteResp quote = orderDomainService.quoteByAggr(orderDO, depositCoin, receiveCoin);

        //调用 aggr 兑换
        AggrSwapResp aggrSwapResp = orderDomainService.swapByAggr(orderDO, quote, depositCoin, receiveCoin);

        //下单
        orderDomainService.placeOrderForAggr(orderDO, quote);

        return orderDomainService.buildSwapVO(orderDO, aggrSwapResp);
    }

    /**
     * FrontForCallDex模式
     * @param orderDO
     * @return
     */
    public AccountExchangeVO swapForFrontCallDex(OrderDO orderDO) {

        orderDO.setRelateOrderId(SecureUtil.md5(orderDO.getOrderId()) + "-" + RandomUtil.randomString(4));
        CoinListPO depositCoin = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
        CoinListPO usdtListPO = coinListMapper.selectByCoinCode(Constants.COIN_CODE_USDT_BSC);
        String toTokenAddress = usdtListPO.getNftContact();
        String toTokenChain = usdtListPO.getMainNetwork();
        if(depositCoin.getMainNetwork().equalsIgnoreCase(usdtListPO.getMainNetwork())){
            usdtListPO = coinListMapper.selectByCoinCode(Constants.COIN_CODE_USDT_MATIC);
            toTokenAddress = usdtListPO.getNftContact();
            toTokenChain = usdtListPO.getMainNetwork();
        }

        //获取币种列表信息
        BusinessException.thorwExceptionIfTrue
                (
                        ObjectUtil.isEmpty(depositCoin.getNftContact())
                                || ObjectUtil.isEmpty(depositCoin.getMainNetwork())
                                || ObjectUtil.isEmpty(depositCoin.getCoinDecimal())
                                || ObjectUtil.isEmpty(toTokenChain)
                                || ObjectUtil.isEmpty(toTokenAddress)
                        , ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                );


        //调用 aggr 询价, 获取接收数量
        orderDO.setDepositCoinAmt(NumberValidationUtils.cutByPoint(orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_6));
        AggrQuoteResp quote = orderDomainService.quoteByAggr(orderDO, depositCoin, usdtListPO);

        //调用 aggr 兑换
        AggrSwapResp aggrSwapResp = orderDomainService.swapByAggr(orderDO, quote, depositCoin, usdtListPO);

        //下单
        orderDomainService.placeOrder(orderDO);

        orderDomainService.placeSwapDetal(orderDO, usdtListPO, quote);

        return orderDomainService.buildAccountExchangeVO(orderDO.hideDetailState(), aggrSwapResp);
    }

    /**
     * 高级兑换2.0
     * @return
     */
    public AccountExchangeVO advancedSwap2(OrderDO orderDO) {

        //责任链-校验(不涉及修改数据)
        log.info("advancedSwap2 begin verify, order id is {}", orderDO.getOrderId());
        swapValidation.forEach(x-> x.verify(orderDO));
        log.info("advancedSwap2 verify end, order id is {}", orderDO.getOrderId());

        //责任链-过滤(涉及修改数据)
        log.info("advancedSwap2 begin filter, order id is {}", orderDO.getOrderId());
        swapBizFilter.forEach(x-> x.filter(orderDO));
        log.info("advancedSwap2 filter end, order id is {}", orderDO.getOrderId());

        //下单前的扩展方法
        log.info("extension begin filter, order id is {}", orderDO.getOrderId());
        extension(orderDO);
        log.info("extension begin filter, order id is {}", orderDO.getOrderId());

        //下单
        log.info("advancedSwap2 begin placeOrder, order id is {}", orderDO.getOrderId());
        orderDomainService.placeOrder(orderDO);
        log.info("advancedSwap2 placeOrder end, order id is {}", orderDO.getOrderId());

        //构造返回值
        log.info("advancedSwap2 begin buildAccountExchangeVO, order id is {}", orderDO.getOrderId());
        return orderDomainService.buildAccountExchangeVO(orderDO.hideDetailState());
    }


    /**
     * 高级兑换
     * @param req
     * @return
     */
    public AccountExchangeVO advancedSwap(AccountExchangeReq req) {

        // pol币种兼容
        String depositCode = PolConvertUtil.convertCoinCode(req.getDepositCoinCode());
        String receiveCode = PolConvertUtil.convertCoinCode(req.getReceiveCoinCode());
        if (!StringUtils.isEmpty(depositCode)) {
            req.setDepositCoinCode(depositCode);
        }
        if (!StringUtils.isEmpty(receiveCode)) {
            req.setReceiveCoinCode(receiveCode);
        }

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //构造订单模型
        OrderDO orderDO = new OrderDO(req, userDO)
                .checkSupportCoin()
                .checkEquals()
                .checkAmt()
                .build();

        //责任链-校验(不涉及修改数据)
        log.info("advancedSwap begin verify, order id is {}", orderDO.getOrderId());
        swapValidation.forEach(x-> x.verify(orderDO));
        log.info("advancedSwap verify end, order id is {}", orderDO.getOrderId());

        //责任链-过滤(涉及修改数据)
        log.info("advancedSwap begin filter, order id is {}", orderDO.getOrderId());
        swapBizFilter.forEach(x-> x.filter(orderDO));
        log.info("advancedSwap filter end, order id is {}", orderDO.getOrderId());


        //是否frontcalldata模式
        if(!ObjectUtil.isEmpty(orderDO.getDepositModel())
                && !ObjectUtil.isEmpty(orderDO.getDepositModel().getCode())
                && orderDO.getDepositModel().getCode().equals(OrderDO.DepositModelEnum.frontcalldata.getCode())){

            return SwapVO.build(this.swapForFrontCallDex(orderDO), OrderDO.DepositModelEnum.frontcalldata.getCode());

        }

        /**
         * Nomal模式
         */
        log.info("extension begin filter, order id is {}", orderDO.getOrderId());
        extension(orderDO);
        log.info("extension begin filter, order id is {}", orderDO.getOrderId());

        //下单
        log.info("advancedSwap begin placeOrder, order id is {}", orderDO.getOrderId());
        orderDomainService.placeOrder(orderDO);
        log.info("advancedSwap placeOrder end, order id is {}", orderDO.getOrderId());

        //构造返回值
        log.info("advancedSwap begin buildAccountExchangeVO, order id is {}", orderDO.getOrderId());
        return SwapVO.build(orderDomainService.buildAccountExchangeVO(orderDO.hideDetailState()), Constants.ORDER_MODEL_NORMAL);

//

    }

    private void extension(OrderDO orderDO) {
        //校验免 gas 兑换
        isNoGas(orderDO);
    }

    private void isNoGas(OrderDO orderDO) {
        if(orderDO.isNoGas()){
            CoinListPO coinListPO = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            CoinListExtPO params = new CoinListExtPO();
            params.setMainNetwork(coinListPO.getMainNetwork());
            params.setNftContact("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
            List<CoinListPO> mainCoinCode = coinListMapper.selectByParams(params);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(mainCoinCode) || mainCoinCode.size() != 1, ResponseErrorCodeEnum.CODE50013);

            //存币数量 - (gas转换成原币 * 10)  >  存币的最少范围
            EstimateGasTransferResp estimateGasTransferResp = marketInfoService.estimateGasByData(orderDO, mainCoinCode.get(0), coinListPO);
            String gas = estimateGasTransferResp.getGas();
            String gasLimit = estimateGasTransferResp.getGasLimit();
            String gasPrice = estimateGasTransferResp.getGasPrice();
            String newRate = RateUtils.getNewRate(
                    new CoinDO(mainCoinCode.get(0).getCoinCode()).getTransferCoinCode(),
                    new CoinDO(orderDO.getDepositCoinCode().getCoinCode()).getTransferCoinCode()
            );

            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(newRate),  ResponseErrorCodeEnum.CODE50015);
            JSONObject swftcDepth = JSON.parseObject(newRate).getJSONObject("depth");
            String mainCoinRate = swftcDepth.getJSONArray("5").getString(1);
            String gasAmt = NumberValidationUtils.multiply(gas, mainCoinRate, Constants.SYS_DECIMAL_NUMBER_12);
            String depositGasFeeAmt = NumberValidationUtils.multiply(gasAmt, applicationUtils.getNoGasMultiple(), Constants.NUMBER_6);
            String subtract = NumberValidationUtils.subtract(orderDO.getDepositCoinAmt(), depositGasFeeAmt, Constants.NUMBER_6);
            if(NumberValidationUtils.compare(subtract, orderDO.getMarketInfoDO().getDepositMin()) < 0){
                String min = NumberValidationUtils.multiply(NumberValidationUtils.add(depositGasFeeAmt, orderDO.getMarketInfoDO().getDepositMin(), Constants.NUMBER_6), Constants.noGasMinAndMaxRange, Constants.SYS_DECIMAL_NUMBER_4);

                throw new BusinessException(ResponseErrorCodeEnum.CODE50016.getCode(),
                        ResponseErrorCodeEnum.CODE50016.getMsg() + "[" + min + "," + orderDO.getMarketInfoDO().getDepositMax() + "]");
            }

            String txInfo;
            String callData;
            if(coinListPO.getMainNetwork().equalsIgnoreCase("TRX")){
                JSONObject account = TronUtils.getaccount(orderDO.getRefundAddr().getAddr());
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(account), ResponseErrorCodeEnum.CODE50018);
                BusinessException.thorwExceptionIfTrue(!TronUtils.checkOwner(account, orderDO.getRefundAddr().getAddr()), ResponseErrorCodeEnum.CODE50015);

                txInfo = TronUtils.transferContract(coinListPO.getNftContact(),
                        orderDO.getRefundAddr().getAddr(),
                        orderDO.getPlatformAddr().getAddr(),
                        orderDO.getDepositCoinAmt(),
                        coinListPO.getCoinCode(),
                        coinListPO.getCoinDecimal(),
                        Long.parseLong(estimateGasTransferResp.getGasLimit()),
                        orderDO.getOrderId());
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(txInfo), ResponseErrorCodeEnum.CODE50015);

                JSONObject txInfoJson = JSON.parseObject(txInfo);
                if(ObjectUtil.isEmpty(txInfoJson)){
                    throw new BusinessException( ResponseErrorCodeEnum.CODE50015);
                }

                JSONObject jsonObject = txInfoJson.getJSONObject("raw_data")
                        .getJSONArray("contract")
                        .getJSONObject(0)
                        .getJSONObject("parameter")
                        .getJSONObject("value");
                callData = jsonObject.getString("data");

            }else {
                //调用 nodejs 获取 tx
                txInfo = dexClient.generateTx(GenerateTxReq.builder()
                        .chain(coinListPO.getMainNetwork())
                        .fromAddress(orderDO.getRefundAddr().getAddr())
                        .toAddress(orderDO.getPlatformAddr().getAddr())
                        .tokenAddress(coinListPO.getNftContact())
                        .gasPrice(gasPrice)
                        .gasLimit(Long.parseLong(gasLimit))
                        .tokenAmount(orderDO.getDepositCoinAmt())
                        .decimal(String.valueOf(coinListPO.getCoinDecimal()))
                        .build());

                JSONObject jsonObject = JSON.parseObject(txInfo);
                callData = jsonObject.getString("data");
            }

            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(txInfo),  ResponseErrorCodeEnum.CODE50015);


            //存库
            CallDataInfoPO record = new CallDataInfoPO();
            record.setCreateTime(new Date());
            record.setUpdateTime(new Date());
            record.setRelationOrderId(orderDO.getOrderId());
            record.setGasCode(mainCoinCode.get(0).getCoinCode());
            record.setMainnet(coinListPO.getMainNetwork());
            record.setCallData(callData);
            record.setGasFee(gas);
            record.setGasLimit(gasLimit);
            record.setGasPrice(gasPrice);
            record.setStatus(CallDataInfoDO.StatusEnum.wait_activation.getCode());
            record.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            record.setUserAddress(orderDO.getRefundAddr().getAddr());
            record.setIsDelete(Constants.FLAG_N);
            record.setDepositGasFeeAmt(depositGasFeeAmt);
            record.setTxInfo(txInfo);
            callDataInfoMapper.insertSelective(record);
            orderDO.setNoGasTxInfo(txInfo);
        }
    }




    /**
     * 查询币种清单
     * @param req
     * @return
     */
    public List<QueryCoinListByTypeVO> queryCoinListByType(QueryCoinListByTypeReq req) {

        //币种模型
        CoinDO coinDO;
        CoinListDO coinListDO;
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req);

        if (StringUtils.isEmpty(req.getCoinCode())) {
            coinDO = new CoinDO(req.getCoinCode(),
                    req.getCoinType(),
                    req.getSupportType(),
                    req.getMainNetwork());

            //根据币种模型查询符合的币种清单
            coinDO.setCoinCode(null);
            coinDO.setIsOnline("Y");
            coinListDO = coinListRepository.find(coinDO, true, false);
        }else {
            coinDO = new CoinDO(req.getCoinCode(),
                    req.getCoinType(),
                    req.getSupportType(),
                    req.getMainNetwork())
                    .checkOnline(ResponseErrorCodeEnum.COIN_NOT_EXIST);

            //根据币种模型查询符合的币种清单
            coinDO.setCoinCode(null);
            coinDO.setIsOnline("Y");
            coinListDO = coinListRepository.find(coinDO, true, true);
        }

        //查询用户资产
        Map<String, UserAssetsInfoDO> userAssetsInfoDOMap = userDomainService.queryUserAssetsInfoMap(userDO);

        //拼接清单
        return coinDomainService.buildCoinList(coinListDO, userAssetsInfoDOMap, req.getSourceFlag(), userDO);
    }

    /**
     * 查询币种清单
     * @param req
     * @return
     */
    public List<QueryCoinListVO> queryCoinList(QueryCoinListReq req) {

        UserLoginDO userDO = new UserLoginDO(req).build();

        //币种模型
        CoinDO coinDO = new CoinDO(req.getCoinCode(),
                req.getCoinType(),
                req.getSupportType(),
                req.getMainNetwork());

        //根据币种模型查询符合的币种清单
        CoinListDO coinListDO = coinListRepository.find(coinDO, req.getAvailable(), false);

        //拼接清单
        return coinDomainService.buildCoinList(coinListDO,req.getSourceFlag(),userDO);
    }


    /**
     * 所有交易
     * @param req
     * @return
     */
    public PageInfo<List<QueryAllTradeVO>> queryAllTrade(QueryAllTradeReq req, HttpServletRequest request) {
        PageInfo<List<QueryAllTradeVO>> listPageInfo = new PageInfo<>();
        try {
            //登录模型
            UserLoginDO userDO = new UserLoginDO(req)
                    .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                    .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                    .build();

            String origin = request.getHeader("Origin");

            boolean flag = false;
            if (!StringUtils.isEmpty(origin)) {
                List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.DAPP_ORDER_LIMIT_DOMAIN_NAME).split(",")));
                for (String s : domainName) {
                    if (origin.endsWith(s)) {
                        flag = true;
                        break;
                    }
                }
            }

            //构造查询订单模型
            OrderDO orderDO = new OrderDO(req, userDO);
            Date newDate = DateUtil.offset(new Date(), DateField.MONTH, -6);
            orderDO.setStartTime(newDate.toString());

            //查询兑换记录
            PageInfo<OrderListDO> orderListDO = coinOrderRepository.findTradePage(orderDO, req.getPageNo(), req.getPageSize(), flag);

            //拼接清单
            listPageInfo = orderDomainService.buildCoinOrderList(orderListDO);
        } catch (Exception e) {
            log.error("queryAllTrade is error:", e);
        }
        return listPageInfo;
    }

    /**
     * 所有交易
     * @param req
     * @return
     */
    public PageInfo queryAllTradeV3(QueryAllTradeV3Req req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .build();

        //构造查询订单模型
        OrderDO orderDO = new OrderDO(req, userDO);

        //只查最近半年
        Date newDate = DateUtil.offset(new Date(), DateField.MONTH, -6);
        orderDO.setStartTime(newDate.toString());
        //查询兑换记录
        PageInfo<OrderListDO> orderListDO = coinOrderRepository.findTradePageV3(orderDO, req.getPageNo(), req.getPageSize());

        //查询进行中的兑换记录
        OrderListDO activeCoinOrderPO = coinOrderRepository.findActiveTrade(orderDO);

        //拼接清单
        return orderDomainService.buildCoinOrderList(orderListDO, activeCoinOrderPO);

    }

    /**
     * 获取汇率等下单需要的信息
     * @param req
     * @return
     */
    public QueryBaseInfoVO queryBaseInfo(QueryBaseInfoReq req) {

        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();

        // pol币种兼容
        String depositCode = PolConvertUtil.convertCoinCode(req.getDepositCoinCode());
        String receiveCode = PolConvertUtil.convertCoinCode(req.getReceiveCoinCode());
        if (!StringUtils.isEmpty(depositCode)) {
            req.setDepositCoinCode(depositCode);
        }
        if (!StringUtils.isEmpty(receiveCode)) {
            req.setReceiveCoinCode(receiveCode);
        }

        //策略校验,封装币种模型
        Pair<CoinDO, CoinDO> pair = coinDomainService.buildCoinDO(req);

        //构造订单模型
        OrderDO orderDO = orderDomainService.buildOrderDO(pair, req);

        //根据订单模型获取基本信息数据
        MarketInfoDO marketInfoDO = new MarketInfoDO(orderDO, req.getWalletAddress());

        if(ObjectUtil.isEmpty(marketInfoDO)){
            log.info("queryBaseInfo.buildMarketInfo  marketInfoDO is null , depositCode is {}, receiveCode is {}", req.getDepositCoinCode(), req.getReceiveCoinCode());
        }
        if(ObjectUtil.isEmpty(marketInfoDO.getInstantRate()) || marketInfoDO.getInstantRate().equals("0")){
            log.info("queryBaseInfo.buildMarketInfo  InstantRate is 0 , depositCode is {}, receiveCode is {}", req.getDepositCoinCode(), req.getReceiveCoinCode());
        }

        return marketInfoService.buildMarketInfo(marketInfoDO, orderDO, req.getWalletAddress(), request.getHeader("Origin"));
    }

    /**
     * 获取汇率等下单需要的信息
     * @param req
     * @return
     */
    public QueryBaseInfo2VO queryBaseInfo2(QueryBaseInfoReq req) {

        String origin = "";
        if(!ObjectUtil.isEmpty(RequestContextHolder.getRequestAttributes()) ){
            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                    .getRequestAttributes())).getRequest();

            origin = request.getHeader("Origin");
        }



        // pol币种兼容
        String depositCode = PolConvertUtil.convertCoinCode(req.getDepositCoinCode());
        String receiveCode = PolConvertUtil.convertCoinCode(req.getReceiveCoinCode());
        if (!StringUtils.isEmpty(depositCode)) {
            req.setDepositCoinCode(depositCode);
        }
        if (!StringUtils.isEmpty(receiveCode)) {
            req.setReceiveCoinCode(receiveCode);
        }

        UserLoginDO userDO = new UserLoginDO(req);

        //策略校验,封装币种模型
        Pair<CoinDO, CoinDO> pair = coinDomainService.buildCoinDO(req);

        //构造订单模型
        OrderDO orderDO = orderDomainService.buildOrderDO(pair, req);

        //根据订单模型获取基本信息数据
        MarketInfoDO marketInfoDO = new MarketInfoDO(orderDO, null);

        return marketInfoService.buildMarketInfo2(marketInfoDO,orderDO,userDO, origin);
    }

    /**
     * 高级兑换旷工费接口
     * @param req
     * @return
     */
    public List<QueryChainFeeVO> queryChainFeeList(QueryChainFeeReq req) {

        //改造模型
        CoinDO coinDO = new CoinDO(req.getCoinCode());

        //查询配置表
        List<ConfigParamPO> configParamPOs = configDomainService.queryChainFeeList(coinDO);

        //封装返回值
        return configDomainService.buildQueryChainFeeVO(configParamPOs);
    }

    /**
     * 使用为订单赋值存币哈希接口
     * @param req`
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public ModifyTxIdVO batchModifyTxId(ModifyTxIdListReq req) {
        BusinessException.thorwExceptionIfTrue(req.getModifyTxIdList().size() > 1000,
                ResponseErrorCodeEnum.PARAMS_NOT_NULL);

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .build();

        List<String> failIds = Lists.newArrayList();
        for (ModifyTxIdReq modifyTxIdReq : req.getModifyTxIdList()) {
            //订单模型
            OrderDO orderDO = new OrderDO(userDO, modifyTxIdReq);
            String result = orderDomainService.modifyTxId(orderDO);
            if (!Constants.SUCCESS.equals(result)) {
                failIds.add(modifyTxIdReq.getOrderId());
            }
        }
        return new ModifyTxIdVO(req.getModifyTxIdList().size() - failIds.size(), failIds);
    }

    /**
     * 使用为订单赋值存币哈希接口
     * @param req`
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public String modifyTxId(ModifyTxIdReq req) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .build();

        //订单模型
        OrderDO orderDO = new OrderDO(userDO, req);

        return orderDomainService.modifyTxId(orderDO);
    }

    /**
     * 查询订单状态
     * @param req
     * @return
     */
    public QueryOrderStateVO queryOrderState(QueryOrderStateReq req) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .checkEquipmentNoExist(ResponseErrorCodeEnum.PARAMS_NOT_NULL)
                .checkSourceTypeExist(ResponseErrorCodeEnum.SOURCE_TYPE_NOT_EXIST)
                .checkSessionUuidExist(ResponseErrorCodeEnum.PARAMS_NOT_NULL)
                .build();

        //查询订单
        OrderDO orderDO = coinOrderRepository.findTrade(new OrderDO(userDO, req.getOrderId()));
        orderDO.setUserDO(userDO);
        //封装返回值
        return orderDomainService.buildQueryOrderStateVO
                (
                    orderDO.hideDetailState()
                            .converTradeState()
                );
    }

    public List<QueryOrderStateVO> batchQueryOrderState(BatchQueryOrderStateReq req) {

        //登录模型
        UserLoginDO userDO = new UserLoginDO(req)
                .build();

        String configValue = DataUtils.getConfig(Constants.BATCH_QUERY_ORDER_MAX_COUNT);
        List<String> reqOrderIds = req.getOrderIds(configValue);
        if (reqOrderIds == null || reqOrderIds.isEmpty()) {
            throw new BusinessException(ResponseErrorCodeEnum.PARAMS_NOT_NULL);
        }

        List<OrderDO> orderDos = coinOrderRepository.batchFindTrade(userDO, reqOrderIds);
        List<QueryOrderStateVO> result = new LinkedList<>();
        for (OrderDO orderDo : orderDos) {
            orderDo.setUserDO(userDO);
            QueryOrderStateVO queryOrderStateVO = orderDomainService.buildQueryOrderStateVO(orderDo.hideDetailState().converTradeState());
            result.add(queryOrderStateVO);
        }
        return result;
    }

    /**
     * 查询订单状态接口-widget
     */
    public PayloadVO payload(PayloadReq req) {

        return new PayloadVO(HttpUtil.get(swapApplicationUtils.getXrpPayloaLogindUrl()));
    }

    /**
     * 查询地址信息接口-widget
     */
    public QueryWalletAddressVO queryWalletAddress(QueryWalletAddressReq req) {

        return new QueryWalletAddressVO(HttpUtil.get(swapApplicationUtils.getXrpWalletAddressUrl() + "?uuid=" + req.getUuid()));
    }

    /**
     * 查询地址信息接口-widget
     */
    public String queryChainByConfig(String source) {

        return configDomainService.queryChainByConfig(source);
    }

    /**
     * swapBridgers返回币种列表接口
     */
    public List<QueryChainByCodeResp> queryChainByCode() {

        return coinListRepository.queryChainByCode();
    }

    public List<BlackDo> queryBlackList(QueryBlackListReq req) {
        //构造黑名单模型
        BlackDo blackDo = new BlackDo(
                req.getContent(),
                req.getType(),
                req.getIsIntercept()
        ).isContentNull(req.getContent());

        BlackListDO blackListDO = blackListRepository.find(blackDo);

        return blackListDO.getBlackDoList();
    }


    public QuoteVO quote(QuoteReq req) {

        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
        //策略校验,封装币种模型
        Pair<CoinDO, CoinDO> pair = coinDomainService.buildCoinDO(req);

        //构造订单模型
        OrderDO orderDO = orderDomainService.buildOrderDO(pair, req);

        //call_data模式
        MarketInfoDO marketInfoDO = new MarketInfoDO();
        if(!ObjectUtil.isEmpty(orderDO.getDepositModel().getCode())
                && orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)
                && !ObjectUtil.isEmpty(orderDO.getDepositCoinAmt())){

            //获取币种列表信息
            CoinListPO depositCoin = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            CoinListPO receiveCoin = coinListMapper.selectByCoinCode(orderDO.getReceiveCoinCode().getCoinCode());
            BusinessException.thorwExceptionIfTrue
                    (
                            ObjectUtil.isEmpty(depositCoin.getNftContact())
                                    || ObjectUtil.isEmpty(depositCoin.getMainNetwork())
                                    || ObjectUtil.isEmpty(depositCoin.getCoinDecimal())
                                    || ObjectUtil.isEmpty(receiveCoin.getMainNetwork())
                                    || ObjectUtil.isEmpty(receiveCoin.getNftContact())
                            , ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                    );

            //调用 aggr 询价, 获取接收数量
            orderDO.setDepositCoinAmt(NumberValidationUtils.cutByPoint(orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_6));
            AggrQuoteResp quote = orderDomainService.quoteByAggr(orderDO, depositCoin, receiveCoin);
            marketInfoDO.setInstantRate(NumberValidationUtils.divide(quote.getToAmount(), quote.getFromAmount(), Constants.SYS_DECIMAL_NUMBER_12));
            marketInfoDO.setDepositMax(quote.getDepositMax());
            marketInfoDO.setDepositMin(quote.getDepositMin());
            marketInfoDO.setDepositCoinFeeRate(quote.getFee());
            marketInfoDO.setChainFee(quote.getChainFee());
            marketInfoDO.setReceiveCoinFee(quote.getChainFee());
        }else {
            //根据订单模型获取基本信息数据
            marketInfoDO = new MarketInfoDO(orderDO, req.getWalletAddress());
        }

        if(ObjectUtil.isEmpty(marketInfoDO)){
            log.info("quote.buildMarketInfo  marketInfoDO is null , depositCode is {}, receiveCode is {}", req.getDepositCoinCode(), req.getReceiveCoinCode());
        }
        if(ObjectUtil.isEmpty(marketInfoDO.getInstantRate()) || marketInfoDO.getInstantRate().equals("0")){
            log.info("quote.buildMarketInfo  InstantRate is 0 , depositCode is {}, receiveCode is {}", req.getDepositCoinCode(), req.getReceiveCoinCode());
        }
        return marketInfoService.buildQuoteVO(marketInfoDO, orderDO, req.getWalletAddress(), request.getHeader("Origin"));
    }


    /**
     * 免 gas 兑换
     * @param req
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public NoGasSwapVO noGasSwap(NoGasSwapReq req) {

        //构造数据
        String transactionHash = orderDomainService.noGasSwap(req);

        return new NoGasSwapVO(req.getOrderId(), transactionHash);
    }

    public GetNoGasFeeVO getNoGasfee(GetNoGasfeeReq req) {

        GetNoGasFeeVO vo = new GetNoGasFeeVO();
        CallDataInfoPO callDataInfoPO = callDataInfoMapper.selectByOrderId(req.getOrderId());
        if(!ObjectUtil.isEmpty(callDataInfoPO) && callDataInfoPO.getStatus().equals(Constants.TRADE_STATE_COMPLETE)){
            vo.setOrderId(req.getOrderId());
            vo.setDepositCoinCode(callDataInfoPO.getDepositCoinCode());
            vo.setDepositGasFeeAmt(callDataInfoPO.getDepositGasFeeAmt());
            vo.setGasCode(callDataInfoPO.getGasCode());
//            vo.setGasFee(callDataInfoPO.getGasFee());
            return vo;
        }

        return null;
    }

    public QueryUsdtRateVo getUsdtRate(QueryUsdtRateReq req) {
        QueryUsdtRateVo vo = new QueryUsdtRateVo();
        String transferCoinCode = "";
        if (!StringUtils.isEmpty(req.getDepositCoinCode())){
            transferCoinCode = ExchangeUtils.transferCoinCode(req.getDepositCoinCode());
            if ("USDT".equals(transferCoinCode)){
                return new QueryUsdtRateVo();
            }
        }
        String usdtRate = "";
        if (!StringUtils.isEmpty(transferCoinCode)){
            usdtRate = RateUtils.getNewRate(
                    req.getDepositCoinCode(),
                    "USDT",
                    req.getDepositCoinAmt(),
                    req.getSourceFlag()
            );
        }
        String instantRate = "";
        if (!StringUtils.isEmpty(usdtRate)){
            JSONObject depth = JSON.parseObject(usdtRate).getJSONObject("depth");
            instantRate = depth.getJSONArray("3").getString(1);
        }

        vo.setRate(instantRate);
        vo.setDepositCoinAmt(req.getDepositCoinAmt());
        vo.setDepositCoinCode(req.getDepositCoinCode());

        return vo;
    }


    public QueryOrderDetailsVO queryOrderDetails(QueryOrderDetailsReq req, HttpServletRequest request) {
        String origin = request.getHeader("Origin");
        if (ObjectUtil.isEmpty(origin) ) {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }
        List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.QUERY_ORDER_DOMAIN_NAME).split(",")));
        boolean flag = false;
        for (String s : domainName) {
            if (origin.endsWith(s)) {
                flag = true;
                break;
            }
        }
        if (!flag) {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }

        String source = "";
        String sign = "";
        Integer pageNum = 10;
        Integer pageSize = 1;

        if (!StringUtils.isEmpty(req.getParamKey())) {
            try {
                String plaintext = CryptoJSDecryptor.decrypt(req.getParamKey());
                //pageNum#pageSize#source#sign#时间戳
                String[] split = plaintext.split("#");
                pageNum = Integer.valueOf(split[0]);
                pageSize = Integer.valueOf(split[1]);
                source = split[2];
                sign = split[3];
                String timeStamp = split[4];
                if (com.swftcoin.swap.infrastructure.utils.DateUtil.getIntervalSeconds(new Date(), new Date(Long.parseLong(timeStamp))) > 10) {
                    throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                }
                log.info("queryOrderDetails reqParam is {}", plaintext);
            } catch (Exception e) {
                log.error("queryOrderDetails.decrypt is error" + e);
            }
        } else {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }

        QueryOrderDetailsVO vo = new QueryOrderDetailsVO();
        List<QueryOrderDetailsVOS> vos = new ArrayList<>();

        if (StringUtils.isEmpty(sign) || sign.contains(" ") || StringUtils.isEmpty(source)){
            return vo;
        }

        if ("omnibridge".equals(source)){
            String time = "";
            CoinOrderExtPO coinOrderExtPO = orderDomainService.buildCoinOrderExtPO(sign, time);
            PageMethod.startPage(pageNum, pageSize);
            Page<CoinOrderPO> coinOrderPOs = coinOrderMapper.queryOrderDetails(coinOrderExtPO);
            List<CoinOrderPO> swftList = new ArrayList<>(coinOrderPOs.getResult());
            swftList.sort(Comparator.comparing(
                    CoinOrderPO::getCreateTime,
                    Comparator.nullsLast(Comparator.naturalOrder())
            ));
            for (CoinOrderPO coinOrderPO : swftList) {
                try {
                    QueryOrderDetailsVOS queryOrderDetailsVOS = orderDomainService.buildOrderDetail(coinOrderPO);
                    vos.add(queryOrderDetailsVOS);
                } catch (Exception e) {
                    log.error("queryOrderDetails omni is error orderId is {} Exception is {}", coinOrderPO.getOrderId(), e.getMessage());
                }
            }
            vo.setOrders(vos);
            vo.setTotal(String.valueOf(coinOrderPOs.getTotal()));
            return vo;
        } else if("bridger".equals(source)){
            String time = "";
            SswapExchangeRecordExtPO po = orderDomainService.buildSswapExchangeRecordExtPO(sign, time);
            PageMethod.startPage(pageNum, pageSize);
            Page<SswapExchangeRecordPO> sswapExchangeRecordPOS = sswapExchangeRecordMapper.queryOrderDetails(po);
            List<SswapExchangeRecordPO> sswapList = new ArrayList<>(sswapExchangeRecordPOS.getResult());
            sswapList.sort(Comparator.comparing(
                    SswapExchangeRecordPO::getCreateTime,
                    Comparator.nullsLast(Comparator.naturalOrder())
            ));
            for (SswapExchangeRecordPO sswapExchangeRecordPO : sswapList) {
                try {
                    QueryOrderDetailsVOS data = orderDomainService.buildSswapOrderDetail(sswapExchangeRecordPO);
                    vos.add(data);
                } catch (Exception e) {
                    log.error("queryOrderDetails bridger is error orderId is {} Exception is {}", sswapExchangeRecordPO.getOrderId(), e.getMessage());
                }
            }
            vo.setOrders(vos);
            vo.setTotal(String.valueOf(sswapExchangeRecordPOS.getTotal()));
            return vo;
        } else if("petty".equals(source)){
            String time = "";
            PettyCoinOrderExtPo po = orderDomainService.buildPettyCoinOrderExtPO(sign, time);
            PageMethod.startPage(pageNum, pageSize);
            Page<PettyCoinOrderPO> pettyCoinOrderPOS  = pettyCoinOrderMapper.queryOrderDetails(po);
            List<PettyCoinOrderPO> pettyList = new ArrayList<>(pettyCoinOrderPOS.getResult());
            pettyList.sort(Comparator.comparing(
                    PettyCoinOrderPO::getCreateTime,
                    Comparator.nullsLast(Comparator.naturalOrder())
            ));
            for (PettyCoinOrderPO pettyCoinOrderPO : pettyList) {
                try {
                    QueryOrderDetailsVOS data = orderDomainService.buildPettyCoinOrderDetail(pettyCoinOrderPO);
                    vos.add(data);
                } catch (Exception e) {
                    log.error("queryOrderDetails petty is error orderId is {} Exception is {}", pettyCoinOrderPO.getOrderId(), e.getMessage());
                }
            }
            vo.setOrders(vos);
            vo.setTotal(String.valueOf(pettyCoinOrderPOS.getTotal()));
            return vo;
        }
        return vo;
    }


    public QueryOrderDetailsVO queryOrderDetails2(QueryOrderDetailsReq req, HttpServletRequest request) {
        String remoteIp = DataUtils.getRemoteIp(request);
        log.info("queryOrderDetails2 remoteIp is {}", remoteIp);

        String origin = request.getHeader("Origin");
        if (ObjectUtil.isEmpty(origin) ) {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }
        List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.QUERY_ORDER_DOMAIN_NAME).split(",")));
        boolean flag = false;
        for (String s : domainName) {
            if (origin.endsWith(s)) {
                flag = true;
                break;
            }
        }
        if (!flag) {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }

        String source = "";
        String sign = "";
        Integer pageNum = 10;
        Integer pageSize = 1;

        if (!StringUtils.isEmpty(req.getParamKey())) {
            try {
                String plaintext = CryptoJSDecryptor.decrypt(req.getParamKey());
                //pageNum#pageSize#source#时间戳
                String[] split = plaintext.split("#");
                pageNum = Integer.valueOf(split[0]);
                pageSize = Integer.valueOf(split[1]);
                source = split[2];
                String timeStamp = split[3];
                if (com.swftcoin.swap.infrastructure.utils.DateUtil.getIntervalSeconds(new Date(), new Date(Long.parseLong(timeStamp))) > 10) {
                    throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
                }
                log.info("queryOrderDetails2 reqParam is {}", plaintext);
            } catch (Exception e) {
                log.error("queryOrderDetails2.decrypt is error" + e);
            }
        } else {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }

        QueryOrderDetailsVO vo = new QueryOrderDetailsVO();
        List<QueryOrderDetailsVOS> vos = new ArrayList<>();

        if (StringUtils.isEmpty(source)){
            return vo;
        }

        if ("omnibridge".equals(source)){
            String time = "INTERVAL 30 DAY";
            CoinOrderExtPO coinOrderExtPO = orderDomainService.buildCoinOrderExtPO(sign, time);
            PageMethod.startPage(pageNum, pageSize);
            Page<CoinOrderPO> coinOrderPOs = coinOrderMapper.queryOrderDetails2(coinOrderExtPO);
            List<CoinOrderPO> swftList = coinOrderPOs.getResult();
            for (CoinOrderPO coinOrderPO : swftList) {
                try {
                    QueryOrderDetailsVOS queryOrderDetailsVOS = orderDomainService.buildOrderDetail(coinOrderPO);
                    vos.add(queryOrderDetailsVOS);
                } catch (Exception e) {
                    log.error("queryOrderDetails2 omni is error orderId is {} Exception is {}", coinOrderPO.getOrderId(), e.getMessage());
                }
            }
            vo.setOrders(vos);
            vo.setTotal(String.valueOf(coinOrderPOs.getTotal()));
            return vo;
        } else if("bridger".equals(source)){
            String time = "INTERVAL 30 DAY";
            SswapExchangeRecordExtPO po = orderDomainService.buildSswapExchangeRecordExtPO(sign, time);
            PageMethod.startPage(pageNum, pageSize);
            Page<SswapExchangeRecordPO> sswapExchangeRecordPOS = sswapExchangeRecordMapper.queryOrderDetails2(po);
            List<SswapExchangeRecordPO> sswapList = sswapExchangeRecordPOS.getResult();
            for (SswapExchangeRecordPO sswapExchangeRecordPO : sswapList) {
                try {
                    QueryOrderDetailsVOS data = orderDomainService.buildSswapOrderDetail(sswapExchangeRecordPO);
                    vos.add(data);
                } catch (Exception e) {
                    log.error("queryOrderDetails2 bridger is error orderId is {} Exception is {}", sswapExchangeRecordPO.getOrderId(), e.getMessage());
                }
            }
            vo.setOrders(vos);
            vo.setTotal(String.valueOf(sswapExchangeRecordPOS.getTotal()));
            return vo;
        } else if("petty".equals(source)){
            String time = "INTERVAL 30 DAY";
            PettyCoinOrderExtPo po = orderDomainService.buildPettyCoinOrderExtPO(sign, time);
            PageMethod.startPage(pageNum, pageSize);
            Page<PettyCoinOrderPO> pettyCoinOrderPOS = pettyCoinOrderMapper.queryOrderDetails2(po);
            List<PettyCoinOrderPO> pettyList = pettyCoinOrderPOS.getResult();
            for (PettyCoinOrderPO pettyCoinOrderPO : pettyList) {
                try {
                    QueryOrderDetailsVOS data = orderDomainService.buildPettyCoinOrderDetail(pettyCoinOrderPO);
                    vos.add(data);
                } catch (Exception e) {
                    log.error("queryOrderDetails2 petty is error orderId is {} Exception is {}", pettyCoinOrderPO.getOrderId(), e.getMessage());
                }
            }
            vo.setOrders(vos);
            vo.setTotal(String.valueOf(pettyCoinOrderPOS.getTotal()));
            return vo;
        }
        return vo;
    }

    public JSONObject queryBRC20(QueryBRC20Req req) {
        String s = HttpRequest.get(Constants.BRC20_API + req.getAddress() + "/brc20/" + req.getTicker() + "/transferable-inscriptions").header("Authorization", Constants.BRC20_API_KEY).execute().body();
        return JSON.parseObject(s);
    }
}
