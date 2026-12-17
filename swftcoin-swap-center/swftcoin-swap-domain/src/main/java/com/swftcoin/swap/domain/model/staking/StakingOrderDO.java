package com.swftcoin.swap.domain.model.staking;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.staking.AddOrderReq;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class StakingOrderDO {

    private Long id;
    private UserLoginDO userDO;
    private String orderId;
    private String address;
    private String coinCode;
    private String amount;
    private String hash;
    private String toAddress;
    private String interestRate;
    private String nonce;
    private Date depositTime;
    private Date ransomTime;
    private String totalRevenue;
    private String unreceivedRevenue;
    private String lastRevenue;
    private String status;
    private String redemptionDays;
    private String source;
    private String ipAddress;
    private String port;
    private String remark;
    private OrderStatusEnum orderStatus;
    private Date createTime;
    private String utmSource;
    private String platformSource;
    private String stakingAddress;
    private String resourceCode;
    private String renewalDays;

    public StakingOrderDO() {
    }

    public StakingOrderDO(AddOrderReq req, UserLoginDO userDO) {
        this.orderId = "stake-"+ UUID.randomUUID().toString();
        this.address = req.getUserAddress();
        this.coinCode = req.getDepositCoinCode();
        this.hash = req.getHash();
        this.amount = req.getDepositCoinAmt();
        this.toAddress = req.getToAddress();
        this.utmSource = req.getUtmSource();

        this.setUserDO(userDO);
    }

    public enum OrderStatusEnum {
        assign_address("assign_address","分配质押地址"),
        wait_manage_push("wait_manage_push","待理财"),
        management_proceed("management_proceed","理财中"),
        wait_receive_send("wait_receive_send","本金可提取"),
        wait_receive_confirm("wait_receive_confirm","本金提取确认中"),
        wait_receive_error("wait_receive_error","本金提取失败"),
        receive_complete("receive_complete","本金提取成功"),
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


        public static StakingOrderDO.OrderStatusEnum getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (StakingOrderDO.OrderStatusEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return StakingOrderDO.OrderStatusEnum.empty;
        }
    }
}
