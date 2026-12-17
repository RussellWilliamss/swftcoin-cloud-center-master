package com.swftcoin.swap.application.validation.scatter;

import cn.hutool.core.date.DateUtil;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderExtPO;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderMapper;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderPO;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.domain.domainservice.CoinDomainService;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Component
@Order(0)
public class ScatterCoinValidation implements ScatterSwapValidation{

    @Autowired
    private CoinDomainService coinDomainService;

    @Autowired
    private ScatterOrderMapper scatterOrderMapper;

    /**
     * 校验币种是否支持兑换
     * @param scatterOrderDOList
     */
    @Override
    public void verify(List<ScatterOrderDO> scatterOrderDOList) {
        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(scatterOrderDOList), ResponseErrorCodeEnum.PARAMS_NOT_NULL);

        Map<String, CoinDO> availableMap = coinDomainService.findAvailableMap();
        for (ScatterOrderDO scatterOrderDO : scatterOrderDOList) {
            BusinessException.thorwExceptionIfTrue(
                    !availableMap.containsKey(scatterOrderDO.getDepositCoinCodeString()),
                    ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
            );
        }

        //24 小时只能兑换一次
        ScatterOrderExtPO scatterOrderExtPO = new ScatterOrderExtPO();
        scatterOrderExtPO.setCreateTimeGt(DateUtil.offsetDay(new Date(), -1));
        scatterOrderExtPO.setUserNo(scatterOrderDOList.get(0).getUserDO().getUserNo());
        List<ScatterOrderPO> scatterOrderPOS = scatterOrderMapper.selectByParams(scatterOrderExtPO);
        BusinessException.thorwExceptionIfTrue(!CollectionUtils.isEmpty(scatterOrderPOS),
                ResponseErrorCodeEnum.PLACE_ORDER_OVER_LIMIT);
    }


}
