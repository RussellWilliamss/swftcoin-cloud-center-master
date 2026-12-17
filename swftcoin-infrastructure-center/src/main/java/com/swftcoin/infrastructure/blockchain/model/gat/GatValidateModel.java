package com.swftcoin.infrastructure.blockchain.model.gat;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * @ClassName:GatValidateModel
 * @Description:
 * @author: Boris
 */
public class GatValidateModel extends BaseChainModel {

    private String account;
    
    public GatValidateModel(String serialNo, String timeStamp, String channelNo, String sign, String account) {
        super(serialNo, timeStamp, channelNo, sign);
        this.account = account;
    }

    public GatValidateModel(BaseChainModel model, String account) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.account = account;
    }

    public GatValidateModel() {
        super();
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}
