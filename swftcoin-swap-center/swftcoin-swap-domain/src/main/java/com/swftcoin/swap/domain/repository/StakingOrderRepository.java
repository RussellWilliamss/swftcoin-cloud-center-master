package com.swftcoin.swap.domain.repository;

import com.swftcoin.db.dao.stakingOrder.StakingOrderExtPO;
import com.swftcoin.db.dao.stakingOrder.StakingOrderMapper;
import com.swftcoin.db.dao.stakingOrder.StakingOrderPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderExtPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderPO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.staking.StakingOrderDO;
import com.swftcoin.swap.domain.translator.StakingOrderTranslator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class StakingOrderRepository {
    @Autowired
    private StakingOrderMapper stakingOrderMapper;
    @Autowired
    private StakingOrderTranslator stakingOrderTranslator;

    public void save(StakingOrderDO stakingOrderDO) {
        StakingOrderExtPO orderExtPO = stakingOrderTranslator.translator2PO(stakingOrderDO);
        stakingOrderMapper.insertSelective(orderExtPO);
    }

    public List<StakingOrderDO> find(StakingOrderDO stakingOrderDO) {
        StakingOrderExtPO orderExtPO = stakingOrderTranslator.translator2PO(stakingOrderDO);
        List<StakingOrderPO> orderPOList =  stakingOrderMapper.selectByParams(orderExtPO);
        return stakingOrderTranslator.translator2DO(orderPOList);
    }

}
