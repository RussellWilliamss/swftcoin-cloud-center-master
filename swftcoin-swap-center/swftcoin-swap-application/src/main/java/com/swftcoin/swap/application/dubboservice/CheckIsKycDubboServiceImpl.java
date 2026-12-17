package com.swftcoin.swap.application.dubboservice;

import com.swftcoin.swap.api.service.CheckIsKycDubboService;
import com.swftcoin.swap.domain.aggr.OrderKycAggr;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;


@Component
@DubboService(timeout = 30000, retries = 0, version = "1.0.0", interfaceClass = CheckIsKycDubboService.class)
public class CheckIsKycDubboServiceImpl implements CheckIsKycDubboService {


    @Override
    public Boolean checkIsKYC (String equipmentNo,
                               String destinationAddr,
                               String sourceType,
                               String sourceFlag,
                               String refundAddr,
                               String depositCoinCode,
                               String depositCoinAmt,
                               String receiveCoinCode) {


        OrderDO orderDO = new OrderDO();

        UserLoginDO userDO =  new UserLoginDO();
        userDO.setEquipmentNo(equipmentNo);
        userDO.setSourceType(UserLoginDO.SourceTypeEnum.getEnumByCode(sourceType));
        AddressDO destinationDO = new AddressDO(destinationAddr) ;
        AddressDO refundDO = new AddressDO(refundAddr) ;
        CoinDO depositCoinCodeDO = new CoinDO(depositCoinCode);
        CoinDO receiveCoinCodeDO = new CoinDO(receiveCoinCode);
        orderDO.setUserDO(userDO);
        orderDO.setDestinationAddr(destinationDO);
        orderDO.setRefundAddr(refundDO);
        orderDO.setDepositCoinCode(depositCoinCodeDO);
        orderDO.setDepositCoinAmt(depositCoinAmt);
        orderDO.setReceiveCoinCode(receiveCoinCodeDO);


        return new OrderKycAggr(orderDO).checkIsKYC();
    }
}
