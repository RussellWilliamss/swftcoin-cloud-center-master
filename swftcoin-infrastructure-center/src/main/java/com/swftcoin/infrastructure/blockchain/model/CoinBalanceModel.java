package com.swftcoin.infrastructure.blockchain.model;

public class CoinBalanceModel extends BaseChainModel {

	/**
	 * 获取余额的地址
	 */
	private String address;
	private String account;
	private String accountId;
	
	private String coinCode;
	private String contractAddress;
	private String precision;

	public CoinBalanceModel(BaseChainModel model, String address) {
		super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
		this.address = address;
		this.account = address;
		this.accountId = address;
	}
	
	public CoinBalanceModel(BaseChainModel model, String address, TokenContractModel contractModel) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.address = address;
        this.account = address;
        this.accountId = address;
        this.coinCode = contractModel.getCoinCode();
        this.contractAddress = contractModel.getContractAddress();
        this.precision = contractModel.getPrecision();
    }

	public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public String getPrecision() {
        return precision;
    }

    public void setPrecision(String precision) {
        this.precision = precision;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public CoinBalanceModel() {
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
