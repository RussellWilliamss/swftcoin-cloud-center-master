package com.swftcoin.infrastructure.blockchain.model.mobi;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * 
 * @ClassName:MobiusBalanceModel
 * @Description:
 * @author: Boris
 *
 */
public class MobiusBalanceModel extends BaseChainModel {

    /**
     * 获取余额时的账户id
     */
    private String accountId;
    
    private String currency;

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public MobiusBalanceModel() {
        super();
    }

    public MobiusBalanceModel(String serialNo, String timeStamp, String channelNo, String sign, String accountId) {
        super(serialNo, timeStamp, channelNo, sign);
        this.accountId = accountId;
    }
    
    public MobiusBalanceModel(BaseChainModel model, String accountId) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.accountId = accountId;
    }
}
