package com.swftcoin.swap.application.bizFilter.path;

import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderDO;

public interface PathBizFilter {

    void filter(NftOrderDO orderDO);
}
