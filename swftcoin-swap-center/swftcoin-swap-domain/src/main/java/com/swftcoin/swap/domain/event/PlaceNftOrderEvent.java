package com.swftcoin.swap.domain.event;

import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import org.springframework.context.ApplicationEvent;

import java.io.Serializable;
import java.util.List;

public class PlaceNftOrderEvent extends ApplicationEvent implements Serializable {

    private NftOrderDO nftorderDO;

    public PlaceNftOrderEvent(Object source) {
        super(source);
    }

    public static ApplicationEvent buildEvent(NftOrderDO nftOrderDO) {
        PlaceNftOrderEvent event = new PlaceNftOrderEvent("");
        event.setNftorderDO(nftOrderDO);
        return event;
    }

    public NftOrderDO getNftorderDO() {
        return nftorderDO;
    }

    public void setNftorderDO(NftOrderDO nftorderDO) {
        this.nftorderDO = nftorderDO;
    }
}
