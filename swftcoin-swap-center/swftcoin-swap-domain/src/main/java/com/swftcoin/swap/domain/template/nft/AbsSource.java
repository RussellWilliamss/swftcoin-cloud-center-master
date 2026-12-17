package com.swftcoin.swap.domain.template.nft;

import com.swftcoin.swap.api.request.path.GetBaseInfoReq;
import com.swftcoin.swap.domain.model.nft.NftBaseInfoDO;
import com.swftcoin.swap.domain.model.nft.NftTypeEmun;
import org.springframework.lang.NonNull;

public abstract class AbsSource implements NftAction{

    @NonNull
    public abstract NftTypeEmun getSourceType();
}
