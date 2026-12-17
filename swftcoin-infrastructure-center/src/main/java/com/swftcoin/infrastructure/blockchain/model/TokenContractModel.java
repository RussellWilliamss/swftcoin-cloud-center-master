package com.swftcoin.infrastructure.blockchain.model;

public class TokenContractModel {

	private String coinCode;
	private String contractAddress;
	private String precision;
    private String contractCode;

    public TokenContractModel() {
        super();
    }
    
    public TokenContractModel(String coinCode, String contractAddress, String precision) {
        super();
        this.coinCode = coinCode;
        this.contractAddress = contractAddress;
        this.precision = precision;
    }

    public TokenContractModel(String coinCode, String contractAddress, String precision, String contractCode) {
        super();
        this.coinCode = coinCode;
        this.contractAddress = contractAddress;
        this.precision = precision;
        this.contractCode = contractCode;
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

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }
}
