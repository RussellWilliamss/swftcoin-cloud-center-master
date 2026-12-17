package com.swftcoin.swap.application.validation.swap;

import com.swftcoin.swap.domain.model.order.OrderDO;

public interface SwapValidation {

    void verify(OrderDO orderDO);

}
