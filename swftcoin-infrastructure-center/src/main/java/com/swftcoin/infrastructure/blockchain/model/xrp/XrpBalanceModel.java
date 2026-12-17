package com.swftcoin.infrastructure.blockchain.model.xrp;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.model.TokenContractModel;

/**
 * 获取ETH余额实体
 * @ClassName:EthBalanceModel
 * @Description:
 * @author: admin
 *
 */
public class XrpBalanceModel extends BaseChainModel {

    /**
     * 获取余额的地址
     */
    private String account;

    private String contractAddress;


    private String currency;
    private String coinCode;


    public XrpBalanceModel(String serialNo, String timeStamp, String channelNo, String sign, String account, TokenContractModel contractModel) {
        super(serialNo, timeStamp, channelNo, sign);
        this.account = account;
        this.contractAddress = contractModel.getContractAddress();
    }
    public XrpBalanceModel(BaseChainModel model, String account) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.account = account;
    }
    public XrpBalanceModel(BaseChainModel model, String account, TokenContractModel contractModel) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.account = account;
        this.contractAddress = contractModel.getContractAddress();
        this.currency = contractModel.getContractCode();
        this.coinCode = contractModel.getCoinCode();
    }

    public XrpBalanceModel() {
        super();
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }
}
