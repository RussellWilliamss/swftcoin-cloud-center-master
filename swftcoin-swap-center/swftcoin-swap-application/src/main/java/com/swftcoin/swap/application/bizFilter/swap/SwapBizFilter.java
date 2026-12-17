package com.swftcoin.swap.application.bizFilter.swap;

import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderDO;

public interface SwapBizFilter<T extends OrderDO> {

    void filter(T OrderDO);
}
