package com.swftcoin.infrastructure.blockchain.model.btc;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * Btc地址校验
 * @ClassName:EthSendCoinModel
 * @Description:
 * @author: admin
 *
 */
public class BtcCheckAddressModel extends BaseChainModel {

    /**
     * 要校验的Btc地址
     */
    private String address;

    
    public BtcCheckAddressModel(String serialNo, String timeStamp, String channelNo, String sign, String address) {
        super(serialNo, timeStamp, channelNo, sign);
        this.address = address;
    }

    public BtcCheckAddressModel() {
        super();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
