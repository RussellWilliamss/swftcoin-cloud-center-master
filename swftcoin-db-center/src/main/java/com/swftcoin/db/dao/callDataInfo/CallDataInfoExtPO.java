package com.swftcoin.db.dao.callDataInfo;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class CallDataInfoExtPO extends CallDataInfoPO{
    private String minCreateTime;
    private List<String> statusIn;

}
