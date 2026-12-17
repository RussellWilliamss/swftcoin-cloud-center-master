package com.swftcoin.swap.domain.model.staking;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.staking.AddOrderReq;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class StakingTxRecordDO {

    private Long id;
    private String uuid;
    private String address;
    private String coinCode;
    private OperationTypeEnum operationType;
    private String hash;
    private String changeBalance;
    private String changeBefore;
    private String changeAfter;
    private String flowType;
    private StatusEnum status;
    private Date createTime;

    public StakingTxRecordDO() {
    }

    public enum StatusEnum {
        pending("pending","待执行"),
        complete("complete","完成"),
        empty(null,"");

        private final String code;

        private final String value;

        StatusEnum(String code,String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }


        public static StakingTxRecordDO.StatusEnum getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (StakingTxRecordDO.StatusEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return StakingTxRecordDO.StatusEnum.empty;
        }
    }
    public enum OperationTypeEnum {
        IN("IN","进账"),
        OUT("OUT","出帐"),
        empty(null,"");

        private final String code;

        private final String value;

        OperationTypeEnum(String code,String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }


        public static StakingTxRecordDO.OperationTypeEnum getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (StakingTxRecordDO.OperationTypeEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return StakingTxRecordDO.OperationTypeEnum.empty;
        }
    }
    public enum FlowTypeEnum {
        deposit_send("deposit_send","存币"),
        earnings_withdraw("earnings_withdraw","提取收益"),
        earnings_send("earnings_send","发放收益"),
        receive_send("receive_send","提取本金"),
        empty(null,"");

        private final String code;

        private final String value;

        FlowTypeEnum(String code,String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }


        public static StakingTxRecordDO.FlowTypeEnum getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (StakingTxRecordDO.FlowTypeEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return StakingTxRecordDO.FlowTypeEnum.empty;
        }
    }
}
