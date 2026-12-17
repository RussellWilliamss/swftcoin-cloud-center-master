package com.swftcoin.swap.application.validation.swap;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.userAccount.UserAccountMapper;
import com.swftcoin.db.dao.userAccount.UserAccountPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.domain.aggr.OrderKycAggr;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.repository.CoinListRepository;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Optional;

@Component
@Slf4j
@Order(4)
public class SwftKycValidation implements SwapValidation{


    @Autowired
    private CoinListRepository coinListRepository;

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private UserAccountMapper userAccountMapper;

    @Autowired
    private RedisUtil redisUtil;

    /**
     * swft渠道用户 kyc 校验
     * @param orderDO
     */
    @Override
    public void verify(OrderDO orderDO) {

        try {
            log.info("SwftKycValidation.verify begin, orderId is {}", orderDO.getOrderId());
            OrderKycAggr orderKycAggr = new OrderKycAggr(orderDO);
            Optional.ofNullable(orderDO)
                    .filter(x -> orderKycAggr.getKycTypeEnum().equals(OrderKycAggr.KycTypeEnum.SWFT))
                    .filter(x -> ObjectUtil.isEmpty(x.getDepositModel()) || !x.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA))
                    .filter(x -> !x.getUserDO().isLogin()
                            || !userAccountMapper.selectByUserNo(x.getUserDO().getUserNo()).getKycState().equals(Constants.FLAG_Y))
                    .ifPresent(x ->{
                        String kycEnable = DataUtils.getConfig(Constants.THIRD_KYC_ENABLE);

                        if ("true".equals(redisUtil.get(Constants.KYC_ADVANCE))
                                || (kycEnable.equals(Constants.FLAG_Y) && !new OrderKycAggr(orderDO).checkIsKYC())) {

                            BusinessException.thorwExceptionIfTrue(!x.getUserDO().isLogin(), ResponseErrorCodeEnum.NEED_KYC);

                            UserAccountPO userAccountPO = userAccountMapper.selectByUserNo(x.getUserDO().getUserNo());
                            String kycState = userAccountPO.getKycState();
                            if (StringUtils.isEmpty(kycState) || !kycState.equals(Constants.FLAG_Y)) {
                                if(kycState.equals(Constants.FLAG_S)){
                                    throw new BusinessException(ResponseErrorCodeEnum.WAIT_KYC_CHECK);
                                } else if (kycState.equals(Constants.FLAG_F)) {
                                    throw new BusinessException(ResponseErrorCodeEnum.CHECK_KYC_FAIL);
                                } else {
                                    throw new BusinessException(ResponseErrorCodeEnum.PLS_DO_KYC);
                                }
                            }
                        }
                    });
            log.info("SwftKycValidation.verify end, orderId is {}", orderDO.getOrderId());
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("SwftKycValidation.verify has error", e);
            throw e;
        }
    }
}
