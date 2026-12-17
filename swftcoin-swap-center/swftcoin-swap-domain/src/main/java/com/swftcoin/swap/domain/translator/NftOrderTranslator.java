package com.swftcoin.swap.domain.translator;

import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.Page;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderExtPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderPO;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderListDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class NftOrderTranslator {

    public SwftNftOrderExtPO translator2PO(NftOrderDO nftOrderDO) {
        SwftNftOrderExtPO swftNftOrderPO = new SwftNftOrderExtPO();
        swftNftOrderPO.setId(nftOrderDO.getId());
        swftNftOrderPO.setNftName(nftOrderDO.getNftName());
        swftNftOrderPO.setNftLogoUrl(nftOrderDO.getNftLogoUrl());
        swftNftOrderPO.setDepositCoinCode(nftOrderDO.getDepositCoinCode());
        swftNftOrderPO.setReceiveCoinCode(nftOrderDO.getReceiveCoinCode());
        swftNftOrderPO.setOrderSide(nftOrderDO.getOrderSide().getCode());
        swftNftOrderPO.setDepositAmt(nftOrderDO.getDepositCoinAmt());
        swftNftOrderPO.setReceiveAmt(nftOrderDO.getReceiveCoinAmt());
        swftNftOrderPO.setCreateTime(new Date());
        swftNftOrderPO.setUpdateTime(new Date());
        swftNftOrderPO.setBaseCoinCode(nftOrderDO.getBaseCoinCode().getCoinCode());
        swftNftOrderPO.setPlatformId(nftOrderDO.getPlatformId());
        swftNftOrderPO.setPlatformAddr(nftOrderDO.getPlatformAddr().getAddr());
        swftNftOrderPO.setMainnet(nftOrderDO.getNftChain());
        swftNftOrderPO.setOrderId(nftOrderDO.getOrderId());
        swftNftOrderPO.setTokenId(nftOrderDO.getTokenId());
        swftNftOrderPO.setOrderStatus(nftOrderDO.getOrderStatus().getCode());
        swftNftOrderPO.setSourceflag(nftOrderDO.getSourceFlag());
        swftNftOrderPO.setDepositHash(nftOrderDO.getDepositHash());
        swftNftOrderPO.setTransactionHash(nftOrderDO.getTransactionHash());
        swftNftOrderPO.setRemark(nftOrderDO.getRemark());
        swftNftOrderPO.setRelationOrderId(nftOrderDO.getRelationOrderId());
        swftNftOrderPO.setNftId(nftOrderDO.getNftId());
        swftNftOrderPO.setUserCoinCode(nftOrderDO.getUserCoinCode().getCoinCode());
        swftNftOrderPO.setRefundAmt(nftOrderDO.getRefundCoinAmt());
        swftNftOrderPO.setUserAddr(nftOrderDO.getUserAddr().getAddr());
        swftNftOrderPO.setBaseCoinAmt(nftOrderDO.getBaseCoinAmt());
        swftNftOrderPO.setFeeRate(nftOrderDO.getFeeRate());
        swftNftOrderPO.setFeeAmt(nftOrderDO.getFeeAmt());
        swftNftOrderPO.setChainAmt(nftOrderDO.getChainFeeAmt());
        swftNftOrderPO.setMainCoinCode(nftOrderDO.getMainCoinCode());
        swftNftOrderPO.setRefundAddr(nftOrderDO.getRefundAddr());
        swftNftOrderPO.setNftIndex(nftOrderDO.getIndex());
        swftNftOrderPO.setDex(nftOrderDO.getDex());
        swftNftOrderPO.setNftPlatform(nftOrderDO.getNftPlatform());
        Boolean supportAnyV2 = nftOrderDO.getSupportAnyV2();
        if(!ObjectUtil.isEmpty(supportAnyV2)){
            swftNftOrderPO.setSupportAnyV2(String.valueOf(supportAnyV2));
        }
        if(!ObjectUtil.isEmpty(nftOrderDO.getUserDO())){
            swftNftOrderPO.setEquipmentNo(nftOrderDO.getUserDO().getEquipmentNo());
            UserLoginDO.SourceTypeEnum sourceType = nftOrderDO.getUserDO().getSourceType();
            swftNftOrderPO.setSourcetype(ObjectUtil.isEmpty(sourceType) ? null: sourceType.getCode());
            swftNftOrderPO.setIp(nftOrderDO.getUserDO().getIp());
            Integer port = nftOrderDO.getUserDO().getPort();
            swftNftOrderPO.setPort(ObjectUtil.isEmpty(port) ? null: String.valueOf(port));
        }
        return swftNftOrderPO;
    }

    public List<NftOrderDO> translator2DO(List<SwftNftOrderPO> swftNftOrderPOList) {
        List<NftOrderDO> list = new ArrayList<>();
        Optional.ofNullable(swftNftOrderPOList)
                .filter(x -> !CollectionUtils.isEmpty(x))
                .ifPresent(
                        x -> x.forEach(item -> list.add(translator2DO(item)))
                );

        return list;
    }

    private NftOrderDO translator2DO(SwftNftOrderPO po) {
        NftOrderDO nftOrderDO = new NftOrderDO();
        nftOrderDO.setId(po.getId());
        nftOrderDO.setUserDO(new UserLoginDO(null, po.getEquipmentNo(), po.getSourcetype(), po.getIp(), po.getPort()));
        nftOrderDO.setOrderId(po.getOrderId());
        nftOrderDO.setNftId(po.getNftId());
        nftOrderDO.setDepositHash(po.getDepositHash());
        nftOrderDO.setTransactionHash(po.getTransactionHash());
        nftOrderDO.setRemark(po.getRemark());
        nftOrderDO.setOrderId(po.getOrderId());
        nftOrderDO.setRelationOrderId(po.getRelationOrderId());
        nftOrderDO.setUserCoinCode(new CoinDO(po.getUserCoinCode()));
        nftOrderDO.setBaseCoinCode(new CoinDO(po.getBaseCoinCode()));
        nftOrderDO.setCreateTime(po.getCreateTime());
        nftOrderDO.setDepositCoinCode(po.getDepositCoinCode());
        nftOrderDO.setDepositCoinAmt(po.getDepositAmt());
        nftOrderDO.setReceiveCoinCode(po.getReceiveCoinCode());
        nftOrderDO.setReceiveCoinAmt(po.getReceiveAmt());
        nftOrderDO.setPlatformId(po.getPlatformId());
        nftOrderDO.setRefundCoinAmt(po.getRefundAmt());
        nftOrderDO.setOrderStatus(NftOrderDO.OrderStatusEnum.getEnumByMsg(po.getOrderStatus()));
        nftOrderDO.setPlatformAddr(new AddressDO(po.getPlatformAddr()));
        nftOrderDO.setOrderSide(NftOrderDO.OrderSideEnum.getEnumByMsg(po.getOrderSide()));
        nftOrderDO.setUserAddr(new AddressDO(po.getUserAddr()));
        nftOrderDO.setNftChain(po.getMainnet());
        nftOrderDO.setTokenId(po.getTokenId());
        nftOrderDO.setSourceFlag(po.getSourceflag());
        nftOrderDO.setBaseCoinAmt(po.getBaseCoinAmt());
        nftOrderDO.setFeeAmt(po.getFeeAmt());
        nftOrderDO.setFeeRate(po.getFeeRate());
        nftOrderDO.setChainFeeAmt(po.getChainAmt());
        nftOrderDO.setMainCoinCode(po.getMainCoinCode());
        nftOrderDO.setNftName(po.getNftName());
        nftOrderDO.setNftLogoUrl(po.getNftLogoUrl());
        nftOrderDO.setRefundAddr(po.getRefundAddr());
        return nftOrderDO;
    }

    public PageInfo<List<NftOrderDO>> translator2PageDO(Page<SwftNftOrderPO> page) {
        PageInfo<List<NftOrderDO>> pageOrderListDO = new PageInfo<>();
        pageOrderListDO.setPageNo(page.getPageNum());
        pageOrderListDO.setPageSize(page.getPageSize());
        pageOrderListDO.setTotalCount(page.getTotal());
        pageOrderListDO.setTotalPage(page.getPages());
        pageOrderListDO.setPageContent(translator2DO(page.getResult()));
        return pageOrderListDO;
    }
}
