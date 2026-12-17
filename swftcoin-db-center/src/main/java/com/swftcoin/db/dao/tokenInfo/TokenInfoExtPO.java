package com.swftcoin.db.dao.tokenInfo;

import lombok.Data;

import java.util.List;

@Data
public class TokenInfoExtPO extends TokenInfoPO {
    private String keywords;

    private String holderAddress;

    private String userAddress;

    private List<String> statusListIn;

    private List<String> tokenAddressListIn;

    private String orderBy = "id desc";

    private String createTimeStart;
}
