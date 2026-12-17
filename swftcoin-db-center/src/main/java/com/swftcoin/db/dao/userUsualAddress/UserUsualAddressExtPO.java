package com.swftcoin.db.dao.userUsualAddress;



import java.util.List;

import lombok.Data;

@Data
public class UserUsualAddressExtPO extends UserUsualAddressPO {

    private String orderBy = "id asc";
    private List<String> coinCodeList;

}