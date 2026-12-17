package com.swftcoin.infrastructure.blockchain.model;

import com.swftcoin.infrastructure.common.Constants;
import org.springframework.util.StringUtils;

/**
 * 请求区块链系统的基本实体
 * @ClassName:BaseChainModel
 * @Description:
 * @author: admin
 *
 */
public class BaseChainModel {

    // 请求序列号
    private String serialNo;
    
    // 请求时间戳
    private String timeStamp;
    
    // 渠道编号
    private String channelNo;
    
    // 签名串 MD5(channelNo + timeStamp + privateKey)
    private String  sign;

    private String tradeType;

    private String orderId;

    public BaseChainModel(String serialNo, String timeStamp, String channelNo, String sign) {
        super();
        this.serialNo = serialNo;
        this.timeStamp = timeStamp;
        this.channelNo = channelNo;
        this.sign = sign;
    }

    public BaseChainModel() {
        super();
    }

    public BaseChainModel(String serialNo, String timeStamp, String channelNo, String sign, String tradeType) {
        super();
        this.serialNo = serialNo;
        this.timeStamp = timeStamp;
        this.channelNo = channelNo;
        this.sign = sign;
        this.tradeType = tradeType;
    }

    public String getTradeType() {
        if(StringUtils.isEmpty(tradeType)){
            tradeType = Constants.TRADE_TYPE_1;
        }
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public BaseChainModel setSerialNo(String serialNo) {
        this.serialNo = serialNo;
        return this;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public BaseChainModel setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
        return this;
    }

    public String getChannelNo() {
        return channelNo;
    }

    public BaseChainModel setChannelNo(String channelNo) {
        this.channelNo = channelNo;
        return this;
    }

    public String getSign() {
        return sign;
    }

    public BaseChainModel setSign(String sign) {
        this.sign = sign;
        return this;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
