package com.swftcoin.infrastructure.blockchain.model.xrp;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * @ClassName:GatValidateModel
 * @Description:
 * @author: Boris
 */
public class XrpValidateModel extends BaseChainModel {

    private String account;

    public XrpValidateModel(String serialNo, String timeStamp, String channelNo, String sign, String account) {
        super(serialNo, timeStamp, channelNo, sign);
        this.account = account;
    }

    public XrpValidateModel(BaseChainModel model, String account) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.account = account;
    }

    public XrpValidateModel() {
        super();
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}
