package com.swftcoin.db.dao.contractPlatformAddress;

import java.util.Date;
import java.util.List;

public class ContractPlatformAddressExtPO extends ContractPlatformAddressPO{

    private List<String> addressListIn;

    public List<String> getAddressListIn() {
        return addressListIn;
    }

    public void setAddressListIn(List<String> addressListIn) {
        this.addressListIn = addressListIn;
    }
}