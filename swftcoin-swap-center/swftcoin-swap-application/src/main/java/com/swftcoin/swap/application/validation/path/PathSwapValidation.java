package com.swftcoin.swap.application.validation.path;

import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderDO;

public interface PathSwapValidation {

    void verify(NftOrderDO nftOrderDO);

}
