package com.swftcoin.db.dao.swftNftOrder;

import lombok.Data;

@Data
public class SwftNftOrderExtPO extends SwftNftOrderPO{

    private String orderBy = "create_time desc";
}
