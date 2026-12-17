package com.swftcoin.infrastructure.blockchain.model;

public class EthAddressCodeModel extends BaseChainModel {

    private String address;

    public EthAddressCodeModel(BaseChainModel model, String address) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}