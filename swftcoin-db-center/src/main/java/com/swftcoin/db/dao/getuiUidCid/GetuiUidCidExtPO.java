package com.swftcoin.db.dao.getuiUidCid;

import lombok.Data;

import java.util.Date;

@Data
public class GetuiUidCidExtPO extends GetuiUidCidPO {

    private String orderBy = "id asc";

    private String minCreateTime;

    private String maxCreateTime;

}