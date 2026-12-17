package com.swftcoin.db.dao.platformExAddress;

import lombok.Data;

import java.util.List;

@Data
public class PlatformExAddressExtPO extends PlatformExAddressPO{
    private String orderBy;
    private List<String> coinCodeIn;
    private Integer limit = 50;

}
