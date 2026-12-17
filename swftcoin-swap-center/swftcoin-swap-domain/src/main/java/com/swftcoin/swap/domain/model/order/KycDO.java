package com.swftcoin.swap.domain.model.order;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Data
public class KycDO {


    private String depositCode;
    private String depositAmt;
    private String sourceFlag;
    private String equipmentNo;
    private String ip;
    private String receAddr;


    public KycDO(OrderDO orderDO) {
        this.depositCode = orderDO.getDepositCoinCode().getCoinCode();
        this.depositAmt = orderDO.getDepositCoinAmt();
        this.sourceFlag = orderDO.getSourceFlag();
        this.equipmentNo = orderDO.getUserDO().getEquipmentNo();
        this.ip = orderDO.getUserDO().getIp();
        this.receAddr = orderDO.getDestinationAddr().getAddr();
    }
}
