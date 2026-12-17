package com.swftcoin.swap.domain.event;

import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import lombok.Data;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

public class PlaceScatterOrderEvent extends ApplicationEvent implements Serializable {

    private List<ScatterOrderDO> scatterOrderDO;


    public PlaceScatterOrderEvent(Object source) {
        super(source);
    }

    public static ApplicationEvent buildEvent(List<ScatterOrderDO> scatterOrderDOList) {
        PlaceScatterOrderEvent event = new PlaceScatterOrderEvent("");
        event.setScatterOrderDO(scatterOrderDOList);
        return event;
    }

    public List<ScatterOrderDO> getScatterOrderDO() {
        return scatterOrderDO;
    }

    public void setScatterOrderDO(List<ScatterOrderDO> scatterOrderDO) {
        this.scatterOrderDO = scatterOrderDO;
    }
}
