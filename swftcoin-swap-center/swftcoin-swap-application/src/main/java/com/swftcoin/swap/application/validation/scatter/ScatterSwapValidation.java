package com.swftcoin.swap.application.validation.scatter;

import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;

import java.util.List;

public interface ScatterSwapValidation {

    void verify(List<ScatterOrderDO> scatterOrderDOList);

}
