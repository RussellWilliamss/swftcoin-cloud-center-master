package com.swftcoin.swap.domain.repository;

import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderExtPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderMapper;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderPO;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderListDO;
import com.swftcoin.swap.domain.translator.NftOrderTranslator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class SwftNftOrderRepository {

    @Autowired
    private SwftNftOrderMapper swftNftOrderMapper;

    @Autowired
    private NftOrderTranslator nftOrderTranslator;


    public void save(NftOrderDO nftOrderDO) {
        SwftNftOrderExtPO swftNftOrderPO = nftOrderTranslator.translator2PO(nftOrderDO);
        swftNftOrderMapper.insertSelective(swftNftOrderPO);
    }

    public List<NftOrderDO> find(NftOrderDO nftOrderDO) {
        SwftNftOrderExtPO swftNftOrderPO = nftOrderTranslator.translator2PO(nftOrderDO);
        List<SwftNftOrderPO> swftNftOrderPOList =  swftNftOrderMapper.selectByParams(swftNftOrderPO);
        return nftOrderTranslator.translator2DO(swftNftOrderPOList);
    }

    public Integer updateDepositTxid(Long id, String modifyDepositHash) {
        return swftNftOrderMapper.updateDepositTxid(id, modifyDepositHash);
    }

    public PageInfo<List<NftOrderDO>> findTradePage(NftOrderDO nftOrderDO, Integer pageNum, Integer pageSize) {
        SwftNftOrderExtPO swftNftOrderPO = nftOrderTranslator.translator2PO(nftOrderDO);
        PageHelper.startPage(pageNum,pageSize );
        Page<SwftNftOrderPO> coinOrderPOList = swftNftOrderMapper.selectByParamsPage(swftNftOrderPO);
        return nftOrderTranslator.translator2PageDO(coinOrderPOList);

    }
}
