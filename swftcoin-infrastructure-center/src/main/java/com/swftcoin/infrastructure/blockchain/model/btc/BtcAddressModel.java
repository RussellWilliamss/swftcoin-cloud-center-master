package com.swftcoin.infrastructure.blockchain.model.btc;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * 获取BTC钱包新地址实体
 * @ClassName:BtcAddressModel
 * @Description:
 * @author: admin
 *
 */
public class BtcAddressModel extends BaseChainModel {

    /**
     * 账户id
     */
    private String account;

    private String label;
    
    public BtcAddressModel(BaseChainModel model, String account) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.account = account;
    }

    public BtcAddressModel(String serialNo, String timeStamp, String channelNo, String sign, String account) {
        super(serialNo, timeStamp, channelNo, sign);
        this.account = account;
    }

    public BtcAddressModel() {
        super();
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
