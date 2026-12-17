package com.swftcoin.swap.domain.model.order;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.scatter.QueryScatterOrderStateReq;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.Data;

import java.util.Date;

@Data
public class ScatterOrderDO {

    //用户登录信息
    private UserLoginDO userDO;

    private String orderId;

    private String depositCoinAmt;

    private CoinDO depositCoinCode;

    private String receiveCoinAmt;

    private CoinDO receiveCoinCode;

    private Long id;

    private String fee;

    private String feeRate;

    private Date createTime;

    private Date updateTime;

    private Date dealFinishTime;

    private String remark;

    private OrderStateEnum orderState;

    private String batchNo;


    public ScatterOrderDO(UserLoginDO userDO) {
        this.userDO = userDO;
    }

    public ScatterOrderDO() {
    }

    public ScatterOrderDO(UserLoginDO userDO, QueryScatterOrderStateReq req) {
        this.userDO = userDO;
        this.batchNo = req.getBatchNo();
    }


    /**
     * 隐藏异常状态
     * @return
     */
    public ScatterOrderDO hideErrorState() {
        if(ObjectUtil.isEmpty(orderState)){
            return this;
        }

        if (this.orderState.equals(OrderStateEnum.ERROR)) {

            this.setOrderState(OrderStateEnum.WAIT_EXCHANGE);

        }

        return this;
    }

    public ScatterOrderDO build() {
        return this;
    }


    public enum OrderStateEnum {
        WAIT_EXCHANGE("wait_exchange", "等待交易"),
        COMPLETE("complete", "兑换完成"),
        FAIL("fail", "兑换失败"),
        ERROR("ERROR", "兑换异常"),
        EMPTY("", ""),

        ;

        private String code;


        private String value;

        OrderStateEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderStateEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderStateEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }


    public UserLoginDO getUserDO() {
        return userDO == null ? new UserLoginDO() : userDO;
    }

    public CoinDO getDepositCoinCode() {
        return depositCoinCode == null? new CoinDO() : depositCoinCode;
    }

    public String getDepositCoinCodeString() {
        return depositCoinCode == null ? null : depositCoinCode.getCoinCode();
    }

    public CoinDO getReceiveCoinCode() {
        return receiveCoinCode == null? new CoinDO() : receiveCoinCode;
    }

    public OrderStateEnum getOrderState() {
        return orderState == null ? OrderStateEnum.EMPTY : orderState;
    }


}
