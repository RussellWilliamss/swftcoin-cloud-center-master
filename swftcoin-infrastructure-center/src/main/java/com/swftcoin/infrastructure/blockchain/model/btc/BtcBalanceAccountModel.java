package com.swftcoin.infrastructure.blockchain.model.btc;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * 获取BTC余额实体
 * @ClassName:EthAddressModel
 * @Description:
 * @author: admin
 *
 */
public class BtcBalanceAccountModel extends BaseChainModel {

    /**
     * 获取余额时的地址
     */
    private String account;
    private String address;

    public BtcBalanceAccountModel(BaseChainModel model, String account, String address) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.account = account;
        this.address = address;
    }

    public BtcBalanceAccountModel() {
        super();
    }
    
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}
