package com.swftcoin.db.dao.platformNonreusableAddress;

import lombok.Data;

import java.util.List;

@Data
public class PlatformNonreusableAddressExtPO extends PlatformNonreusableAddressPO{

    private String orderBy;

    private Integer limit = 20;

    private String coinCodeNullOrEmpty;

    private String addressNullOrEmpty;

    private List<String> swapTypeListIn;

    private String minUpdateTime;

    private String maxUpdateTime;


}
