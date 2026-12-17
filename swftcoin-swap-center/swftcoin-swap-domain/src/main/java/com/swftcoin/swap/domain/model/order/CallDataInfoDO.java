package com.swftcoin.swap.domain.model.order;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.swap.api.request.swap.NoGasSwapReq;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

@Data
@Slf4j
public class CallDataInfoDO {

    private Date createTime;

    private Date updateTime;

    private String r;

    private String s;

    private String v;

    private String relationOrderId;

    private CoinOrderPO coinOrderPO;

    private String callData;

    private CoinListPO gasCode;

    private String mainnet;

    private String gasFee;

    private String gasHash;

    private String callDataHash;

    private StatusEnum status;

    private String depositCoinCode;

    private String userAddress;

    private String transactionHash;

    private String messageHash;

    private String rawTransaction;



    public CallDataInfoDO(CoinOrderPO coinOrderPO, NoGasSwapReq req, CoinListPO coinListPO, CoinListPO gasCode) {
        this.coinOrderPO = coinOrderPO;
        this.createTime = new Date();
        this.updateTime = new Date();
        this.r = req.getR();
        this.s = req.getS();
        this.v = req.getV();
        this.relationOrderId = coinOrderPO.getOrderId();
        this.gasCode = gasCode;
        this.mainnet = coinListPO.getMainNetwork();
        this.status = StatusEnum.wait_detect;
        this.depositCoinCode = coinOrderPO.getDepositCoinCode();
        this.userAddress = coinOrderPO.getRefundAddr();
        this.rawTransaction = req.getRawTransaction();

    }

    public CallDataInfoDO() {

    }




    public enum StatusEnum {

        wait_detect("wait_detect", "等待检测"),
        wait_activation("wait_activation", "等待激活"),

        ;

        private String code;


        private String value;

        StatusEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static StatusEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (StatusEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }
}
