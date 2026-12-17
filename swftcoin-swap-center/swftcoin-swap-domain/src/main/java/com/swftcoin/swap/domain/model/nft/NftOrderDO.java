package com.swftcoin.swap.domain.model.nft;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.api.request.path.ModifyOrderTxIdReq;
import com.swftcoin.swap.api.request.path.PlaceNftOrderReq;
import com.swftcoin.swap.api.request.path.QueryAllNftTradeReq;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.infrastructure.client.path.resp.CommonSwapResp;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class NftOrderDO {

    private Long id;

    private UserLoginDO userDO;

    private String paymentContract;

    private String orderId;

    private String baseCoinCodeChain;

    private String fromTokenAddress;

    private String nftId;

    private String nftName;

    private String nftLogoUrl;

    private String depositHash;

    private String modifyDepositHash;

    private String transactionHash;

    private String remark;

    private Date createTime;

    private String relationOrderId;

    private CoinDO userCoinCode;

    private CoinDO baseCoinCode;

    private String depositCoinCode;

    private String depositCoinAmt;

    private String refundCoinAmt;

    private String receiveCoinCode;

    private String receiveCoinAmt;

    private String platformId;

    private OrderStatusEnum orderStatus;

    private AddressDO platformAddr;

    private OrderSideEnum orderSide;

    private AddressDO userAddr;

    private String nftChain;

    private String tokenId;

    private String sourceFlag;

    private String baseCoinAmt;

    private JSONObject txInfo;

    private String feeRate;
    private String feeAmt;
    private String chainFeeAmt;
    private String mainCoinCode;
    private String refundAddr;
    private String amountOutMin;
    private String dex;
    private String nftPlatform;
    private Boolean supportAnyV2;
    private String mainnet;
    private String index;
    private CommonSwapResp commonSwapResp;

    public NftOrderDO() {
    }

    public NftOrderDO(PlaceNftOrderReq req, UserLoginDO userDO) {
        this.depositCoinCode = req.getDepositCoinCode();
        this.receiveCoinCode = req.getReceiveCoinCode();
        this.orderSide = OrderSideEnum.getEnumByMsg(req.getOrderSide());
        this.userAddr = new AddressDO(req.getUserAddr());
        this.orderId = UUID.randomUUID().toString();
        this.sourceFlag = req.getSourceFlag();
        this.tokenId = req.getTokenId();
        this.platformId = req.getPlatformId();
        this.nftChain = req.getFromTokenChain();
        this.paymentContract = req.getPaymentContract();
        this.refundAddr = req.getRefundAddr();
        this.index = req.getNftIndex();
        this.mainnet = req.getNftMainnet();

        this.setUserDO(userDO);
        this.setNftName(req.getNftName());
        this.setNftLogoUrl(req.getNftLogoUrl());
        if(req.getOrderSide().equals("1")){
            this.nftId = req.getReceiveCoinCode();
        }
    }

    public NftOrderDO(ModifyOrderTxIdReq req, UserLoginDO userDO) {
        this.orderId = req.getOrderId();
        this.userAddr = new AddressDO(req.getUserAddress());
        this.refundAddr = req.getRefundAddress();
        this.modifyDepositHash = req.getDepositTxid();
        this.setUserDO(userDO);
    }

    public NftOrderDO(UserLoginDO userDO, String orderId) {
        this.setUserDO(userDO);
        this.orderId = orderId;
    }

    public NftOrderDO(QueryAllNftTradeReq req, UserLoginDO userDO) {
        this.setUserDO(userDO);
        this.setOrderSide(OrderSideEnum.getEnumByMsg(req.getOrderSide()));
    }

    public NftOrderDO hideDetailState() {

        if(!ObjectUtil.isEmpty(orderStatus)){
            if(orderStatus.equals(OrderStatusEnum.wait_approve) || orderStatus.equals(OrderStatusEnum.wait_approve_error)
                    || orderStatus.equals(OrderStatusEnum.wait_approve_ing) || orderStatus.equals(OrderStatusEnum.wait_approve_ing_error)
                    || orderStatus.equals(OrderStatusEnum.wait_detect_error)){
                orderStatus = OrderStatusEnum.wait_detect;

            }else if(orderStatus.equals(OrderStatusEnum.wait_exchange_error) || orderStatus.equals(OrderStatusEnum.wait_exchange_ing)
                    || orderStatus.equals(OrderStatusEnum.wait_exchange_ing_error) || orderStatus.equals(OrderStatusEnum.error)
                    || orderStatus.equals(OrderStatusEnum.empty)){

                orderStatus = OrderStatusEnum.wait_exchange;
            }else if(orderStatus.equals(OrderStatusEnum.wait_send_error) || orderStatus.equals(OrderStatusEnum.wait_send_ing)
                    || orderStatus.equals(OrderStatusEnum.wait_send_ing_error)){

                orderStatus = OrderStatusEnum.wait_send;
            }else if(orderStatus.equals(OrderStatusEnum.wait_refund_error) || orderStatus.equals(OrderStatusEnum.wait_refund_ing)
                    || orderStatus.equals(OrderStatusEnum.wait_refund_ing_error)){

                orderStatus = OrderStatusEnum.wait_refund;
            }


        }
        return this;
    }

    public NftOrderDO build() {
        return this;
    }


    public enum OrderSideEnum {
        buy("1","buy"),
        sell("0","sell"),
        empty("", "")
        ;

        private final String code;

        private final String value;



        OrderSideEnum(String code,String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }


        public static OrderSideEnum getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderSideEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return OrderSideEnum.empty;
        }
    }

    public enum OrderStatusEnum {
        wait_approve("wait_approve","等待授权"),
        wait_approve_error("wait_approve_error","授权异常"),
        wait_approve_ing("wait_approve_ing","授权中"),
        wait_approve_ing_error("wait_approve_ing_error","授权中异常"),
        wait_detect("wait_detect","等待检测"),
        wait_detect_error("wait_detect_error","检测异常"),
        wait_exchange("wait_exchange","等待交易"),
        wait_exchange_error("wait_exchange_error","交易异常"),
        wait_exchange_ing("wait_exchange_ing","交易中"),
        wait_exchange_ing_error("wait_exchange_ing_error","交易中异常"),
        wait_send("wait_send","等待发币"),
        wait_send_error("wait_send_error","发币异常"),
        wait_send_ing("wait_send_ing","发币中"),
        wait_send_ing_error("wait_send_ing_error","发币中异常"),
        wait_refund("wait_refund","等待退币"),
        wait_refund_error("wait_refund_error","退币异常"),
        wait_refund_ing("wait_refund_ing","退币中"),
        wait_refund_ing_error("wait_refund_ing_error","退币中异常"),
        complete("complete","交易完成"),
        fail("fail","交易失败,已退币"),
        error("error","系统错误"),
        timeout("timeout","超时"),
        empty(null,""),

        ;

        private final String code;

        private final String value;



        OrderStatusEnum(String code,String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }


        public static OrderStatusEnum getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderStatusEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return OrderStatusEnum.empty;
        }
    }

    public OrderSideEnum getOrderSide() {
        return orderSide == null ? OrderSideEnum.empty : orderSide;
    }

    public OrderStatusEnum getOrderStatus() {
        return orderStatus == null ? OrderStatusEnum.empty : orderStatus;
    }

    public CoinDO getUserCoinCode() {
        return userCoinCode == null ? new CoinDO() : userCoinCode;
    }

    public CoinDO getBaseCoinCode() {
        return baseCoinCode == null ? new CoinDO() : baseCoinCode;
    }

    public AddressDO getPlatformAddr() {
        return platformAddr == null ? new AddressDO() : platformAddr;
    }

    public AddressDO getUserAddr() {
        return userAddr == null ? new AddressDO() : userAddr;
    }

    public UserLoginDO getUserDO() {
        return userDO == null ? new UserLoginDO() : userDO;
    }
}
