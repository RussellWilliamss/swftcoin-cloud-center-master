package com.swftcoin.swap.domain.translator;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.stakingOrder.StakingOrderExtPO;
import com.swftcoin.db.dao.stakingOrder.StakingOrderPO;
import com.swftcoin.swap.domain.model.staking.StakingOrderDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class StakingOrderTranslator {

    public StakingOrderExtPO translator2PO(StakingOrderDO orderDO) {
        StakingOrderExtPO orderExtPO = new StakingOrderExtPO();
        orderExtPO.setId(orderDO.getId());
        orderExtPO.setOrderId(orderDO.getOrderId());
        orderExtPO.setHash(orderDO.getHash());
        orderExtPO.setAmount(orderDO.getAmount());
        orderExtPO.setAddress(orderDO.getAddress());
        orderExtPO.setCoinCode(orderDO.getCoinCode());
        orderExtPO.setStatus(orderDO.getStatus());
        orderExtPO.setNonce(orderDO.getNonce());
        orderExtPO.setTotalRevenue(orderDO.getTotalRevenue());
        orderExtPO.setInterestRate(orderDO.getInterestRate());
        orderExtPO.setToAddress(orderDO.getToAddress());
        orderExtPO.setRedemptionDays(orderDO.getRedemptionDays());
        orderExtPO.setCreateTime(orderDO.getCreateTime());
        orderExtPO.setDepositTime(orderDO.getDepositTime());
        orderExtPO.setUnreceivedRevenue(orderDO.getUnreceivedRevenue());
        orderExtPO.setLastRevenue(orderDO.getLastRevenue());
        orderExtPO.setUtmSource(orderDO.getUtmSource());
        orderExtPO.setPlatformSource(orderDO.getPlatformSource());
        orderExtPO.setSource(orderDO.getSource());
        orderExtPO.setStakingAddress(orderDO.getStakingAddress());
        orderExtPO.setResourceCode(orderDO.getResourceCode());
        orderExtPO.setRenewalDays(orderDO.getRenewalDays());
        if(!ObjectUtil.isEmpty(orderDO.getUserDO())){
            orderExtPO.setIpAddress(orderDO.getUserDO().getIp());
            Integer port = orderDO.getUserDO().getPort();
            orderExtPO.setPort(ObjectUtil.isEmpty(port) ? null: String.valueOf(port));
        }
        return orderExtPO;
    }

    public List<StakingOrderDO> translator2DO(List<StakingOrderPO> orderPOList) {
        List<StakingOrderDO> list = new ArrayList<>();
        Optional.ofNullable(orderPOList)
                .filter(x -> !CollectionUtils.isEmpty(x))
                .ifPresent(
                        x -> x.forEach(item -> list.add(translator2DO(item)))
                );

        return list;
    }


    private StakingOrderDO translator2DO(StakingOrderPO po) {
        StakingOrderDO orderDO = new StakingOrderDO();
        orderDO.setId(po.getId());
        orderDO.setUserDO(new UserLoginDO(null, null, po.getSource(), po.getIpAddress(), po.getPort()));
        orderDO.setOrderId(po.getOrderId());
        orderDO.setHash(po.getHash());
        orderDO.setAmount(po.getAmount());
        orderDO.setAddress(po.getAddress());
        orderDO.setCoinCode(po.getCoinCode());
        orderDO.setNonce(po.getNonce());
        orderDO.setIpAddress(po.getIpAddress());

        return orderDO;
    }
}
