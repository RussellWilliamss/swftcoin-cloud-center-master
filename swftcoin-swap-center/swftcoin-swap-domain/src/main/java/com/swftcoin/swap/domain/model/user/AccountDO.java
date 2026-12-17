package com.swftcoin.swap.domain.model.user;

import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.BaseReqModel;
import com.swftcoin.swap.api.request.scatter.PlaceOrderReq;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户实体
 */
@Data
public class AccountDO  {

    private UserLoginDO userLoginDO;


    private List<UserAssetsInfoDO> userAssetsInfoDoList;



    public AccountDO() {
    }

    public AccountDO(UserLoginDO userDO) {
        this.userLoginDO = userDO;
    }


    /**
     * 用户碎币兑换创建订单
     * @param req
     * @return
     */
    public List<ScatterOrderDO> createScatterOrder(PlaceOrderReq req, String batchNo) {
        List<PlaceOrderReq.OrderInfo> orderInfoList = req.getOrderInfoList();
        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(orderInfoList), ResponseErrorCodeEnum.PARAMS_NOT_NULL);

        List<ScatterOrderDO> scatterOrderDOList = new ArrayList<>();
        orderInfoList.forEach(x -> {
            ScatterOrderDO scatterOrderDO = new ScatterOrderDO();
            scatterOrderDO.setDepositCoinAmt(NumberValidationUtils.cutByPoint(x.getDepositCoinAmt(), Constants.NUMBER_6));
            scatterOrderDO.setDepositCoinCode(new CoinDO(x.getDepositCoinCode()));
            scatterOrderDO.setBatchNo(batchNo);
            scatterOrderDO.setUserDO(userLoginDO);
            scatterOrderDOList.add(scatterOrderDO);
        });

        return scatterOrderDOList;
    }
}
