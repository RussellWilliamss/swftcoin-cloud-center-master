package com.swftcoin.swap.domain.model.order;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.path.ModifyTransactionIdReq;
import com.swftcoin.swap.api.request.swap.*;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.infrastructure.utils.CoinListUtils;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ExchangeUtils;
import com.swftcoin.swap.infrastructure.utils.ServiceUtilMS;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * 订单模型
 */
@Data
@Slf4j
public class OrderDO {

    private UserLoginDO userDO;

    private CoinDO depositCoinCode;

    private ChangeTypeEnum changeType;

    private CoinDO receiveCoinCode;

    private Long id;

    private String orderId;

    private String depositCoinAmt;

    private String receiveCoinAmt;

    private String exName;

    private String swapType;

    private String remark;

    private DetailStateEnum detailState;

    private AddressDO destinationAddr;

    private AddressDO refundAddr;

    private String dealResult;

    private String expectReceiveCoinAmt;

    private AddressDO swftRefundAddr;

    private String receiveSwftAmt;

    private AddressDO platformAddr;

    private AddressDO swftReceiveAddr;

    private String instantRate;

    private String orderState;

    private String transactionId;

    private String dealInstantRate;

    private String backDepositCoinAmt;

    private ChoiseFeeTypeEnum choiseFeeType;

    private String dealDepositCoinAmt;

    private String refundCoinAmt;

    private String refundSwftAmt;

    private String refundSwftMinerFee;

    private String sourceFlag;

    private Date createTime;

    private Date updateTime;

    private String depositCoinFeeAmt;

    private String chainFeeAmt;

    private String nftUrl;

    private String isNft = "";

    private String payTokenUrl;

    private CoinDO toCoinCode;

    private CoinDO fromCoinCode;

    private CoinDO feeCoinCode;

    private String feeCoinAmt;

    private TradeStateEnum tradeState;

    private String percentChange;

    private MarketInfoDO marketInfoDO;

    private String depositTxid;

    private String modifyDepositTxid;

    // 是否展示复用地址
    private String timeoutShowPlatformAddr;

    private String dealReceiveCoinAmt;

    private String depositCoinFeeRate;

    private String swftCoinState;

    private String refundCoinMinerFee;

    private String refundDepositTxid;

    private Date dealFinishTime;

    private String kycUrl;

    private String depositCoinState;

    private String swftCoinFeeRate;

    private String developerId;

    private String feeUsdtAmt;

    private String swapUsdtAmt;

    private String partialSuccess;

    private String isDiscount = "N";

    private String startTime;

    private String endTime;

    private String flag;

    private String platformSource;

    private String dex;


    private DepositModelEnum depositModel;

    private String slippage = "1";

    private String thirdPlatformId;

    private boolean isNoGas;

    private String noGasTxInfo;

    private String feeModel;

    private String feeDetails;

    private String utmSource;

    private String refundReason;

    private String ipCountry;

    private String advancedSlippage;


    // 退币地址评分
    private String slowmistRefundScore;

    private String slowmistToScore;

    private String relateOrderId;

    private String btcMemo;

    private String source;

    /**
     * 构造查询订单模型
     * @param req
     * @param userDO
     */
    public OrderDO(QueryAllTradeReq req, UserLoginDO userDO) {
        this.setChangeType(ChangeTypeEnum.getEnumByCode(req.getChangeType()));
        this.setUserDO(userDO);
    }

    public OrderDO(QueryOrderWithDate req, UserLoginDO userDO) {
        this.setUserDO(userDO);
    }

    public OrderDO() {
    }

    public OrderDO(CoinDO depositCoinCode, CoinDO receiveCoinCode, String changeType, String sourceFlag) {
        this.setDepositCoinCode(depositCoinCode);
        this.setReceiveCoinCode(receiveCoinCode);
        this.setChangeType(ChangeTypeEnum.getEnumByCode(changeType));
        this.setSourceFlag(sourceFlag);
    }


    public OrderDO(CoinDO depositCoinCode, CoinDO receiveCoinCode, String changeType, String sourceFlag, String depositCoinAmt) {
        this.setDepositCoinCode(depositCoinCode);
        this.setReceiveCoinCode(receiveCoinCode);
        this.setChangeType(ChangeTypeEnum.getEnumByCode(changeType));
        this.setSourceFlag(sourceFlag);
        this.setDepositCoinAmt(depositCoinAmt);
        this.setDepositModel(chooseDepositModel(depositCoinCode, receiveCoinCode, depositCoinAmt));

    }

    public OrderDO(CoinDO depositCoinCode, CoinDO receiveCoinCode, String changeType, String sourceFlag, String depositCoinAmt, String source) {
        this.setDepositCoinCode(depositCoinCode);
        this.setReceiveCoinCode(receiveCoinCode);
        this.setChangeType(ChangeTypeEnum.getEnumByCode(changeType));
        this.setSourceFlag(sourceFlag);
        this.setDepositCoinAmt(depositCoinAmt);
        this.setDepositModel(chooseDepositModel(depositCoinCode, receiveCoinCode, depositCoinAmt));
        this.setSource(source);
    }



    private DepositModelEnum chooseDepositModel(CoinDO depositCoinCode, CoinDO receiveCoinCode, String depositCoinAmt) {

        //是否callDex模式
        String callDexCoin = DataUtils.getConfig(Constants.CONFIG_CODE_CALL_DATA_COIN_AGGR);
        String callDexEnable = DataUtils.getConfig(Constants.CONFIG_CODE_CALL_DATA_ENABLE);
//        String callDexCoin = "USDT(BSC),BNB(BSC)";
//        String callDexEnable = "Y";
        List<String> callDexCoinList = Arrays.asList(callDexCoin.split(","));
        if(!ObjectUtil.isEmpty(callDexEnable)
                && callDexEnable.equalsIgnoreCase(Constants.FLAG_Y)
                && !ObjectUtil.isEmpty(depositCoinAmt)
                && callDexCoinList.contains(depositCoinCode.getCoinCode())
                && callDexCoinList.contains(receiveCoinCode.getCoinCode())){

            return DepositModelEnum.call_data;
        }

        return DepositModelEnum.empty;
    }

    public OrderDO(UserLoginDO userDO, ModifyTxIdReq req) {
        this.setUserDO(userDO);
        this.setOrderId(req.getOrderId());
        this.setRefundAddr(new AddressDO(req.getDepositAddress()));
        this.setDestinationAddr(new AddressDO(req.getTargetAddress()));
        this.setModifyDepositTxid(req.getDepositTxid());
        this.setSlippage(req.getSlippage());
    }

    public OrderDO(UserLoginDO userDO, String orderId) {
        this.setOrderId(orderId);
        this.setUserDO(userDO);
    }

    public OrderDO(AccountExchangeReq req, UserLoginDO userDO) {
        String fromChainId = req.getFromChainId() + "";
        String toChainId = req.getToChainId() + "";

        if (!StringUtils.isEmpty(req.getDepositCoinCode()) && !StringUtils.isEmpty(req.getFromTokenAddress()) && !StringUtils.isEmpty(fromChainId) ){
            throw  new BusinessException(ResponseErrorCodeEnum.COIN_NOT_EXIST);
        }

        if (!StringUtils.isEmpty(req.getReceiveCoinCode()) && !StringUtils.isEmpty(req.getToTokenAddress()) && !StringUtils.isEmpty(toChainId) ){
            throw  new BusinessException(ResponseErrorCodeEnum.COIN_NOT_EXIST);
        }

        if (StringUtils.isEmpty(req.getDepositCoinCode())){
            if (StringUtils.isEmpty(req.getFromTokenAddress()) || StringUtils.isEmpty(fromChainId)){
                throw  new BusinessException(ResponseErrorCodeEnum.DEPOSIT_COIN_NOT_EXIST);
            }
            this.setDepositCoinCode(new CoinDO(req.getFromChainId(),req.getFromTokenAddress()).checkOnline(ResponseErrorCodeEnum.DEPOSIT_COIN_NOT_EXIST));
            this.setRefundAddr(new AddressDO(depositCoinCode.getCoinCode(), req.getRefundAddr()));
        }else {
            this.setDepositCoinCode(new CoinDO(req.getDepositCoinCode()).checkOnline(ResponseErrorCodeEnum.DEPOSIT_COIN_NOT_EXIST));
            this.setRefundAddr(new AddressDO(req.getDepositCoinCode(), req.getRefundAddr()));
        }

        if (StringUtils.isEmpty(req.getReceiveCoinCode())){
            if (StringUtils.isEmpty(req.getToTokenAddress()) || StringUtils.isEmpty(toChainId)){
                throw  new BusinessException(ResponseErrorCodeEnum.RECEIVE_COIN_NOT_EXIST);
            }
            this.setReceiveCoinCode(new CoinDO(req.getToChainId(),req.getToTokenAddress()).checkOnline(ResponseErrorCodeEnum.RECEIVE_COIN_NOT_EXIST));
            this.setDestinationAddr(new AddressDO(receiveCoinCode.getCoinCode(), req.getDestinationAddr()));
        }else {
            this.setReceiveCoinCode(new CoinDO(req.getReceiveCoinCode()).checkOnline(ResponseErrorCodeEnum.RECEIVE_COIN_NOT_EXIST));
            this.setDestinationAddr(new AddressDO(req.getReceiveCoinCode(), req.getDestinationAddr()));
        }


        this.setUserDO(userDO);
        this.setDepositCoinAmt(req.getDepositCoinAmt());
        this.setReceiveCoinAmt(req.getReceiveCoinAmt());
        this.setReceiveSwftAmt(req.getReceiveSwftAmt());
        this.setChoiseFeeType(ChoiseFeeTypeEnum.getEnumByCode(req.getChoiseFeeType()));
        this.setSourceFlag(req.getSourceFlag());
        this.setDeveloperId(req.getDeveloperId());
        this.setOrderId(UUID.randomUUID().toString());
        String platformSource = req.getPlatformSource();
        this.setNoGas(req.getIsNoGas());
        this.setUtmSource(req.getUtmSource());
        this.setDepositModel(chooseDepositModel(req.getSwapModel(), req));
        this.setSource(req.getSource());

        if (StringUtils.isEmpty(platformSource)) {
            String host = "";
            platformSource  = userDO.getRequest().getHeader("Origin");
            if (!StringUtils.isEmpty(platformSource)) {
                // https://defi.swftc.pro
                host = platformSource.substring(platformSource.indexOf("//") + 2).split(":")[0];
            }
            if(StringUtils.isEmpty(host)){
                platformSource = "api" + "_swft_" + this.getSourceFlag();
            }else {
                platformSource = host + "_swft_" + this.getSourceFlag();
            }
            if (StringUtils.isEmpty(req.getUtmSource())){
                platformSource = platformSource + "_" + "null";
            }else {
                platformSource = platformSource + "_" + req.getUtmSource();
            }
        }
        this.setPlatformSource(platformSource);
        try {
            if (!StringUtils.isEmpty(req.getSlippage()) && req.getSlippage().matches("-?\\d+(\\.\\d+)?")
                    && NumberValidationUtils.compare(req.getSlippage(), "1") < 0 && NumberValidationUtils.compare(req.getSlippage(), "0") > 0) {
                this.setAdvancedSlippage(req.getSlippage());
            }
        } catch (Exception e){
            log.error("AccountExchange.OrderDo is error = {}", e.getMessage());
        }
    }

    private DepositModelEnum chooseDepositModel(String swapModel, AccountExchangeReq req) {
        if(!ObjectUtil.isEmpty(swapModel) && swapModel.equalsIgnoreCase(DepositModelEnum.frontcalldata.getCode())){
            String enableFrontCallData = DataUtils.getConfig(Constants.ENABLE_FRONT_CALL_DATA);
            String v3Coins = ServiceUtilMS.getManagerUtils().getRedisUtil().get("v3_coins") == null ? "":  ServiceUtilMS.getManagerUtils().getRedisUtil().get("v3_coins");
            List<String> coins = new ArrayList<>(Arrays.asList(v3Coins.split(",")));

            if(ObjectUtil.isEmpty(enableFrontCallData)
                    || !enableFrontCallData.equalsIgnoreCase(Constants.FLAG_Y)
                    || !coins.contains(ExchangeUtils.transferCoinCode(req.getDepositCoinCode()).toLowerCase())){
                throw new BusinessException(ResponseErrorCodeEnum.CODE50028);
            }
        }
        return DepositModelEnum.getEnumByCode(swapModel);
    }


    public OrderDO(SwapReq req, UserLoginDO userDO) {
        this.setUserDO(userDO);
        this.setDepositCoinCode(new CoinDO(req.getDepositCoinCode()).checkOnline(ResponseErrorCodeEnum.DEPOSIT_COIN_NOT_EXIST));
        this.setReceiveCoinCode(new CoinDO(req.getReceiveCoinCode()).checkOnline(ResponseErrorCodeEnum.RECEIVE_COIN_NOT_EXIST));
        this.setDepositCoinAmt(req.getDepositCoinAmt());
        this.setReceiveCoinAmt(req.getReceiveCoinAmt());
        this.setDestinationAddr(new AddressDO(req.getReceiveCoinCode(), req.getDestinationAddr()));
        this.setRefundAddr(new AddressDO(req.getDepositCoinCode(), req.getRefundAddr()));
        this.setSourceFlag(req.getSourceFlag());
        this.setOrderId(UUID.randomUUID().toString());
        String platformSource = req.getPlatformSource();
        if (StringUtils.isEmpty(platformSource)) {
            String host = "";
            platformSource  = userDO.getRequest().getHeader("Origin");
            if (!StringUtils.isEmpty(platformSource)) {
                // https://defi.swftc.pro
                host = platformSource.substring(platformSource.indexOf("//") + 2).split(":")[0];
            }
            if(StringUtils.isEmpty(host)){
                platformSource = "api" + "_swft_" + this.getSourceFlag();
            }else {
                platformSource = host + "_swft_" + this.getSourceFlag();
            }

        }
        this.setPlatformSource(platformSource);
        this.setDepositModel(chooseDepositModel(this.getDepositCoinCode(), this.getReceiveCoinCode(), req.getDepositCoinAmt()));
        this.setSlippage(req.getSlippage());
    }

    public OrderDO(ModifyTransactionIdReq req) {
        this.setDestinationAddr(new AddressDO(req.getDestinationAddr()));
        this.setReceiveCoinAmt(req.getReceiveCoinAmt());
        this.setTransactionId(req.getTransactionId());
    }

    public OrderDO(QueryAllTradeV3Req req, UserLoginDO userDO) {
        this.setChangeType(ChangeTypeEnum.getEnumByCode(req.getChangeType()));
        this.setUserDO(userDO);
        this.setDepositCoinCode(new CoinDO(req.getDepositCoinCode()));
        this.setReceiveCoinCode(new CoinDO(req.getReceiveCoinCode()));
        this.setStartTime(req.getStartTime());
        this.setEndTime(req.getEndTime());
        this.setRefundAddr(new AddressDO(req.getRefundAddr()));
        if(userDO.isLogin()){
            String configVal = DataUtils.getConfig(RedisKeyContants.THIRD_PART_BIND_ORDER);
            JSONObject config = JSONObject.parseObject(configVal);
            String bindSourceFlag = config.getString(userDO.getUserNo());
            this.setSourceFlag(bindSourceFlag);
        }

    }

    /**
     * 校验订单是否完成
     * @return
     */
    public boolean checkCompleteState() {

        if(ObjectUtil.isEmpty(detailState)){
            return false;
        }

        //如果是超时,退货完成,发币完成则视为已完成
        if (detailState.equals(DetailStateEnum.DETAIL_STATE_timeout) || detailState.equals(DetailStateEnum.DETAIL_STATE_refund_complete)
                || detailState.equals(DetailStateEnum.DETAIL_STATE_receive_complete)
                || detailState.equals(DetailStateEnum.DETAIL_STATE_partial_complete)) {

           return true;
        }

        return false;
    }


    /**
     * 隐藏内部敏感状态
     * @return
     */
    public OrderDO hideDetailState() {

        if(ObjectUtil.isEmpty(this.getDetailState())){
            return this;
        }

        if (this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_delay)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_ERROR)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_refund_send_ing)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_refund_send)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_enough_send)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_exchange_return_error)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_exchange_return_fail)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_exchange_return_success)
                || this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_for_information)) {

            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_exchange_return);
            this.setDealResult("");
            this.setOrderState(Constants.TRADE_STATE_EXCHANGE);

        } else if(this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_receive_confirm_error)) {
            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_receive_confirm);
        } else if(this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_refund_confirm_error)) {
            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_refund_confirm);
        } else if (this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_account_deduct)) {
            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_exchange_push);
        }else if (this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_partial_send_confirm_error)) {
            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_partial_send_confirm);
        } else if (this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_partial_refund_confirm_error)) {
            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_partial_refund_confirm);
        }

        if ("path2".equals(this.getSourceFlag()) && this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_receive_confirm)) {
            this.setDetailState(DetailStateEnum.DETAIL_STATE_wait_deposit_send);
        }

        return this;
    }

    /**
     * 转换为适配IOS的订单查询状态
     * @return
     */
    public OrderDO converTradeState() {

        //如果是 nft,直接去 nft 的状态
        if(!ObjectUtil.isEmpty(this.getIsNft()) && !ObjectUtil.isEmpty(this.getDealResult())){
            this.tradeState = TradeStateEnum.getEnumByCode(this.getDealResult());
            this.detailState = OrderDO.DetailStateEnum.getEnumByCode(this.getDealResult());
            return this;
        }

        if(ObjectUtil.isEmpty(this.getDetailState())){
            this.tradeState = TradeStateEnum.TRADE_STATE_EXCHANGE;
            return this;
        }
        if(this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_wait_deposit_send)){
            this.tradeState = TradeStateEnum.TRADE_STATE_WAIT_DEPOSITS;
        }else if(this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_timeout)){
            this.tradeState = TradeStateEnum.TRADE_STATE_timeout;
        }else if(this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_receive_complete)){
            this.tradeState = TradeStateEnum.TRADE_STATE_COMPLETE;
        }else if(this.getDetailState().equals(DetailStateEnum.DETAIL_STATE_refund_complete)){
            this.tradeState = TradeStateEnum.TRADE_STATE_REFUND_COMPLETE;
        }else {
            this.tradeState = TradeStateEnum.TRADE_STATE_EXCHANGE;
        }

        return this;
    }

    public OrderDO build() {
        return this;
    }

    public enum ChoiseFeeTypeEnum {

        CHOISE_FEE_TYPE_3("3", "账户系统原币作为手续费方式"),
        CHOISE_FEE_TYPE_4("4", "账户系统速币作为手续费方式"),
        CHOISE_FEE_TYPE_5("5", "使用rpd其他币种作为手续费"),
        EMPTY(null, ""),

        ;

        private String code;


        private String value;

        ChoiseFeeTypeEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderDO.ChoiseFeeTypeEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderDO.ChoiseFeeTypeEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }

    public enum ChangeTypeEnum {

        simple("simple", "简单兑换"),
        advanced("advanced", "高级兑换"),
        limited("limited", "限价兑换"),
        limit("limit", "限价兑换"),
        empty(null, ""),

        ;

        private String code;


        private String value;

        ChangeTypeEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderDO.ChangeTypeEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderDO.ChangeTypeEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }

    public enum DepositModelEnum {
        common("common", "普通"),
        contract("contract", "合约地址模式"),
        cex("cex", "交易所模式"),
        multi_cex("multi_cex", "多交易所模式"),
        call_data("call_data", "callData模式"),
        changenow("changenow", "changenow第三方"),
        frontcalldata("frontcalldata", "frontCallData模式"),
        multi_contract("multi_contract", "多合约地址模式"),
        sub_cex("sub_cex", "子账户复用模式"),

        empty("", ""),
        ;
        private String code;
        private String value;

        DepositModelEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderDO.DepositModelEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }
            for (OrderDO.DepositModelEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }

        @Override
        public String toString() {
            return "DepositModelEnum{" +
                    "code='" + code + '\'' +
                    ", value='" + value + '\'' +
                    '}';
        }
    }

    public enum DetailStateEnum {

        DETAIL_STATE_wait_delay("wait_delay", "兑换等待"),
        DETAIL_STATE_ERROR("ERROR", "错误"),
        DETAIL_STATE_ERROR2("error", "错误"),
        DETAIL_STATE_refund_send_ing("refund_sending", "退币中"),
        DETAIL_STATE_wait_refund_send("wait_refund_send", "等待退币"),
        DETAIL_STATE_wait_enough_send("wait_enough_send", "等待补充币池"),
        DETAIL_STATE_wait_exchange_return_error("wait_exchange_return_error", "交易系统返回错误"),
        DETAIL_STATE_wait_exchange_return_fail("wait_exchange_return_fail", "交易失败"),
        DETAIL_STATE_wait_exchange_return_success("wait_exchange_return_success", "交易成功"),
        DETAIL_STATE_wait_for_information("wait_for_information", "等待补充信息"),
        DETAIL_STATE_wait_exchange_return("wait_exchange_return", "等待交易"),
        DETAIL_STATE_wait_receive_confirm_error("wait_receive_confirm_error", "发币失败"),
        DETAIL_STATE_wait_receive_confirm("wait_receive_confirm", "等待链上确认"),
        DETAIL_STATE_wait_refund_confirm_error("wait_refund_confirm_error", "退币链上失败"),
        DETAIL_STATE_wait_refund_confirm("wait_refund_confirm", "等待退币"),
        DETAIL_STATE_wait_account_deduct("wait_account_deduct", "等待扣币"),
        DETAIL_STATE_wait_exchange_push("wait_exchange_push", "等待兑换"),
        DETAIL_STATE_wait_deposit_send("wait_deposit_send", "等待发币"),
        DETAIL_STATE_timeout("timeout", "超时"),
        DETAIL_STATE_receive_complete("receive_complete", "完成"),
        DETAIL_STATE_refund_complete("refund_complete", "退币完成"),
        DETAIL_STATE_WAIT_KYC("WAIT_KYC", "等待实名"),
        DETAIL_STATE_wait_receive_send("wait_receive_send", "等待发币"),
        DETAIL_STATE_wait_partial_send("wait_partial_send", "部分成交发币中"),
        DETAIL_STATE_wait_partial_send_confirm("wait_partial_send_confirm", "部分成交发币确认中"),
        DETAIL_STATE_wait_partial_refund("wait_partial_refund", "部分成交退币中"),
        DETAIL_STATE_wait_partial_refund_confirm("wait_partial_refund_confirm ", "部分成交退币确认中"),
        DETAIL_STATE_wait_partial_complete("partial_complete", "已完成"),
        DETAIL_STATE_wait_partial_send_confirm_error("wait_partial_send_confirm_error", "部分成交发币确认中"),
        DETAIL_STATE_wait_partial_refund_confirm_error("wait_partial_refund_confirm_error", "部分成交发币确认中"),
        DETAIL_STATE_partial_complete("partial_complete", "完成"),

        EMPTY("", ""),

        ;

        private String code;


        private String value;

        DetailStateEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderDO.DetailStateEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderDO.DetailStateEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }


    /**
     * 是否支持币种兑换
     * @return
     */
    public OrderDO checkSupportCoin() {

        BusinessException.thorwExceptionIfEmpty(depositCoinCode, receiveCoinCode);

        String noSupportCoin = ServiceUtilMS.getManagerUtils().getRedisUtil().get(depositCoinCode.getTransferCoinCode() + Constants.NO_EX_COIN);
        if(!StringUtils.isEmpty(noSupportCoin)){
            List<String> noSupportList = new ArrayList<>(Arrays.asList(noSupportCoin.split(",")));
            if(noSupportList.contains(receiveCoinCode.getCoinCode())){
                throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            }
        }
        return this;
    }

    /**
     * 是否支持币种兑换
     * @return
     */
    public OrderDO checkEquals() {

        BusinessException.thorwExceptionIfEmpty(depositCoinCode, receiveCoinCode);

        //如果在配置中, 就允许相同币种兑换
        String config = DataUtils.getConfig(Constants.OMNI_SAME_CURRENCY_EXCHANGE);
        if(ObjectUtil.isEmpty(config)
                || !new ArrayList<>(Arrays.asList(config.split(","))).contains(depositCoinCode.getCoinCode())

        ){
            //不能是相同币种
            BusinessException.thorwExceptionIfTrue(
                    depositCoinCode.getCoinCode().equals(receiveCoinCode.getCoinCode()),
                    ResponseErrorCodeEnum.COIN_NOT_EQUALS
            );
        }


        return this;
    }

    /**
     * 校验订单金额
     * @return
     */
    public OrderDO checkAmt() {

        BusinessException.thorwExceptionIfEmpty(depositCoinAmt, receiveCoinAmt);

        //校验金额
        BusinessException.thorwExceptionIfFalse(NumberValidationUtils.isCoinAmt(depositCoinAmt), ResponseErrorCodeEnum.DEPOSIT_AMT_INVALID );
        BusinessException.thorwExceptionIfFalse(NumberValidationUtils.isCoinAmt(receiveCoinAmt), ResponseErrorCodeEnum.RECEIVE_AMT_INVALID );

        if(NumberValidationUtils.wipeEndzero(depositCoinAmt).contains(".")){
            String subEndDepositAmt = depositCoinAmt.substring(depositCoinAmt.indexOf(".") + 1);
            if (subEndDepositAmt.length() > 8) {
                log.warn("{Deposit Amount point is to long} Param is " + this.toString());
                throw new BusinessException(ResponseErrorCodeEnum.DEPOSIT_AMT_INVALID_2 );
            }
        }
        return this;
    }


    public enum TradeStateEnum {


        TRADE_STATE_EXCHANGE("exchange", "交换中"),
        TRADE_STATE_WAIT_DEPOSITS("wait_deposits", "待存币"),
        TRADE_STATE_COMPLETE("complete", "完成"),
        TRADE_STATE_SUCCESS("success", "完成"),
        TRADE_STATE_FAIL("fail", "完成"),
        TRADE_STATE_timeout("timeout", "超时"),
        TRADE_STATE_REFUND_COMPLETE("refund_complete", "退币"),
        EMPTY("", ""),
        ;

        private String code;


        private String value;

        TradeStateEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderDO.TradeStateEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderDO.TradeStateEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }

    public AddressDO getDestinationAddr() {
        return destinationAddr == null ? new AddressDO(): destinationAddr;
    }

    public AddressDO getSwftRefundAddr() {
        return swftRefundAddr == null ? new AddressDO(): swftRefundAddr;
    }

    public AddressDO getPlatformAddr() {
        return platformAddr == null ? new AddressDO(): platformAddr;
    }

    public AddressDO getSwftReceiveAddr() {
        return swftReceiveAddr == null ? new AddressDO(): swftReceiveAddr;
    }

    public AddressDO getRefundAddr() {
        return refundAddr == null ? new AddressDO(): refundAddr;
    }

    @Override
    public String toString() {
        return "OrderDO{" +
                "userDO=" + userDO +
                ", depositCoinCode=" + depositCoinCode +
                ", changeType=" + changeType +
                ", receiveCoinCode=" + receiveCoinCode +
                ", id=" + id +
                ", orderId='" + orderId + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", exName='" + exName + '\'' +
                ", swapType='" + swapType + '\'' +
                ", remark='" + remark + '\'' +
                ", detailState=" + detailState +
                ", destinationAddr=" + destinationAddr +
                ", refundAddr=" + refundAddr +
                ", dealResult='" + dealResult + '\'' +
                ", expectReceiveCoinAmt='" + expectReceiveCoinAmt + '\'' +
                ", swftRefundAddr=" + swftRefundAddr +
                ", receiveSwftAmt='" + receiveSwftAmt + '\'' +
                ", platformAddr=" + platformAddr +
                ", swftReceiveAddr=" + swftReceiveAddr +
                ", instantRate='" + instantRate + '\'' +
                ", orderState='" + orderState + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", dealInstantRate='" + dealInstantRate + '\'' +
                ", backDepositCoinAmt='" + backDepositCoinAmt + '\'' +
                ", choiseFeeType=" + choiseFeeType +
                ", dealDepositCoinAmt='" + dealDepositCoinAmt + '\'' +
                ", refundCoinAmt='" + refundCoinAmt + '\'' +
                ", refundSwftAmt='" + refundSwftAmt + '\'' +
                ", refundSwftMinerFee='" + refundSwftMinerFee + '\'' +
                ", sourceFlag='" + sourceFlag + '\'' +
                ", createTime=" + createTime +
                ", depositCoinFeeAmt='" + depositCoinFeeAmt + '\'' +
                ", chainFeeAmt='" + chainFeeAmt + '\'' +
                ", nftUrl='" + nftUrl + '\'' +
                ", isNft='" + isNft + '\'' +
                ", payTokenUrl='" + payTokenUrl + '\'' +
                ", toCoinCode=" + toCoinCode +
                ", fromCoinCode=" + fromCoinCode +
                ", feeCoinCode=" + feeCoinCode +
                ", feeCoinAmt='" + feeCoinAmt + '\'' +
                ", tradeState=" + tradeState +
                ", percentChange='" + percentChange + '\'' +
                ", marketInfoDO=" + marketInfoDO +
                ", depositTxid='" + depositTxid + '\'' +
                ", modifyDepositTxid='" + modifyDepositTxid + '\'' +
                ", timeoutShowPlatformAddr='" + timeoutShowPlatformAddr + '\'' +
                ", dealReceiveCoinAmt='" + dealReceiveCoinAmt + '\'' +
                ", depositCoinFeeRate='" + depositCoinFeeRate + '\'' +
                ", swftCoinState='" + swftCoinState + '\'' +
                ", refundCoinMinerFee='" + refundCoinMinerFee + '\'' +
                ", refundDepositTxid='" + refundDepositTxid + '\'' +
                ", dealFinishTime=" + dealFinishTime +
                ", kycUrl='" + kycUrl + '\'' +
                ", depositCoinState='" + depositCoinState + '\'' +
                ", swftCoinFeeRate='" + swftCoinFeeRate + '\'' +
                ", developerId='" + developerId + '\'' +
                ", feeUsdtAmt='" + feeUsdtAmt + '\'' +
                ", swapUsdtAmt='" + swapUsdtAmt + '\'' +
                ", partialSuccess='" + partialSuccess + '\'' +
                ", isDiscount='" + isDiscount + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", flag='" + flag + '\'' +
                ", platformSource='" + platformSource + '\'' +
                ", dex='" + dex + '\'' +
                ", depositModel=" + depositModel +
                ", slippage='" + slippage + '\'' +
                ", thirdPlatformId='" + thirdPlatformId + '\'' +
                ", isNoGas=" + isNoGas +
                ", noGasTxInfo='" + noGasTxInfo + '\'' +
                ", feeModel='" + feeModel + '\'' +
                ", feeDetails='" + feeDetails + '\'' +
                ", utmSource='" + utmSource + '\'' +
                ", refundReason='" + refundReason + '\'' +
                ", ipCountry='" + ipCountry + '\'' +
                '}';
    }

    public UserLoginDO getUserDO() {
        return userDO == null ? new UserLoginDO() : userDO;
    }

    public CoinDO getDepositCoinCode() {
        return depositCoinCode == null? new CoinDO() : depositCoinCode;
    }

    public CoinDO getReceiveCoinCode() {
        return receiveCoinCode == null? new CoinDO() : receiveCoinCode;
    }

    public CoinDO getToCoinCode() {
        return toCoinCode == null? new CoinDO() : toCoinCode;
    }

    public CoinDO getFromCoinCode() {
        return fromCoinCode == null? new CoinDO() : fromCoinCode;
    }

    public CoinDO getFeeCoinCode() {
        return feeCoinCode == null? new CoinDO() : feeCoinCode;
    }

    public ChangeTypeEnum getChangeType() {
        return changeType == null ? ChangeTypeEnum.empty : changeType;
    }

    public DetailStateEnum getDetailState() {
        return detailState == null ? DetailStateEnum.EMPTY : detailState;
    }

    public ChoiseFeeTypeEnum getChoiseFeeType() {
        return choiseFeeType == null ? ChoiseFeeTypeEnum.EMPTY : choiseFeeType;
    }

    public TradeStateEnum getTradeState() {
        return tradeState == null ? TradeStateEnum.EMPTY : tradeState;
    }

    public DepositModelEnum getDepositModel() {
        return depositModel == null ? DepositModelEnum.empty : depositModel;
    }

    public static boolean isXmr(OrderDO orderDO) {
        return CoinListUtils.getXmrSeriesCode().contains(orderDO.getDepositCoinCode().getTransferCoinCode())
                || CoinListUtils.getXmrSeriesCode().contains(orderDO.getReceiveCoinCode().getTransferCoinCode());
    }
}
