package com.swftcoin.swap.domain.event.listener;

import com.swftcoin.swap.domain.event.PlaceScatterOrderEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class PlaceScatterOrderListener implements ApplicationListener<PlaceScatterOrderEvent> {


    /**
     * 下单事件-扩展
     * @param placeScatterOrderEvent
     */
    @Override
    public void onApplicationEvent(PlaceScatterOrderEvent placeScatterOrderEvent) {

    }
}
