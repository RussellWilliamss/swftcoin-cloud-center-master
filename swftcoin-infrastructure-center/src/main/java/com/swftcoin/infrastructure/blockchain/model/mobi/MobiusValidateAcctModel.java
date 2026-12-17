package com.swftcoin.infrastructure.blockchain.model.mobi;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;
import com.swftcoin.infrastructure.blockchain.model.TokenContractModel;

/**
 * 
 * @ClassName:MobiusValidateAcctModel
 * @Description:
 * @author: Boris
 *
 */
public class MobiusValidateAcctModel extends BaseChainModel {

    private String accountId;
    /**
     * 币种类型
     */
    private String currency;

    /**
     * 币种类型
     */
    private String contractAddress;


	public MobiusValidateAcctModel() {
		super();
	}

    public MobiusValidateAcctModel(String serialNo, String timeStamp, String channelNo, String sign, String accountId) {
        super(serialNo, timeStamp, channelNo, sign);
        this.accountId = accountId;
    }

    public MobiusValidateAcctModel(BaseChainModel model, String currency , String account,
                                   TokenContractModel contractModel) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.accountId = account;
        this.contractAddress = contractModel.getContractAddress();
        this.currency = currency;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }
}
