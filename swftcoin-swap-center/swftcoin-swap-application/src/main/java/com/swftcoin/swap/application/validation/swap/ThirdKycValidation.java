package com.swftcoin.swap.application.validation.swap;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.vo.swap.AccountExchangeVO;
import com.swftcoin.swap.domain.aggr.OrderKycAggr;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.coin.CoinListDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.repository.CoinListRepository;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Slf4j
@Order(3)
public class ThirdKycValidation implements SwapValidation{


    @Autowired
    private CoinListRepository coinListRepository;




    /**
     * 三方 kyc 校验
     * @param orderDO
     */
    @Override
    public void verify(OrderDO orderDO) {

        try {
            log.info("ThirdKycValidation.verify begin, orderId is {}", orderDO.getOrderId());
            Optional.ofNullable(orderDO)
                    .filter(x -> ObjectUtil.isEmpty(x.getDepositModel()) || !x.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA))
                    .filter(x -> new OrderKycAggr(orderDO).getKycTypeEnum().equals(OrderKycAggr.KycTypeEnum.THIRD))
                    .ifPresent(x ->{
                        String kycEnable = DataUtils.getConfig(Constants.THIRD_KYC_ENABLE);

                        // 校验三方是否需要KYC
                        Optional.ofNullable(kycEnable)
                                .filter(v -> v.equals(Constants.FLAG_Y) && !new OrderKycAggr(orderDO).checkIsKYC())
                                .ifPresent(v -> {
                                    String kycUrl = DataUtils.getConfig(Constants.THIRD_KYC_URL);
                                    CoinDO coinDO = new CoinDO();
                                    coinDO.setCoinCode(x.getReceiveCoinCode().getCoinCode());
                                    CoinListDO coinListDO = coinListRepository.find(coinDO);

                                    String equipmentNo = orderDO.getUserDO().getEquipmentNo();
                                    String addr = orderDO.getDestinationAddr().getAddr();
                                    if(equipmentNo.equalsIgnoreCase(addr)){
                                        equipmentNo += "-equipmentNo";
                                    }
                                    kycUrl += "?equipmentNo="+ equipmentNo
                                            +"&address="+ addr
                                            +"&network="+ coinListDO.getCoinDOList().get(0).getMainNetwork();

                                    AccountExchangeVO vo = new AccountExchangeVO();
                                    vo.setKycUrl(kycUrl);

                                    throw new BusinessException(ResponseErrorCodeEnum.LIMIT_REACHES, vo);
                                });
                    });
            log.info("ThirdKycValidation.verify end, orderId is {}", orderDO.getOrderId());
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("ThirdKycValidation.verify has error", e);
            throw e;
        }
    }
}
