package com.swftcoin.swap.domain.translator;

import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.Page;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderExtPO;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderPO;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderListDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class ScatterOrderTranslator {

    public ScatterOrderExtPO translator2PO(ScatterOrderDO scatterOrderDO) {
        ScatterOrderExtPO po = new ScatterOrderExtPO();
        Optional.ofNullable(scatterOrderDO)
                .ifPresent(x -> {
                    if(!ObjectUtil.isEmpty(x.getUserDO())){
                        po.setUserNo(x.getUserDO().getUserNo());
                        po.setEquipmentNo(x.getUserDO().getEquipmentNo());
                        UserLoginDO.SourceTypeEnum sourceType = x.getUserDO().getSourceType();
                        po.setSourceType(ObjectUtil.isEmpty(sourceType) ? null:sourceType.getCode());
                        po.setIp(x.getUserDO().getIp());
                        Integer port = x.getUserDO().getPort();
                        po.setPort(ObjectUtil.isEmpty(port) ? null:String.valueOf(port));
                    }
                    po.setOrderId(x.getOrderId());
                    po.setDepositCoinAmt(x.getDepositCoinAmt());
                    po.setDepositCoinCode(x.getDepositCoinCode().getCoinCode());
                    po.setReceiveCoinCode(x.getReceiveCoinCode().getCoinCode());
                    po.setReceiveCoinAmt(x.getReceiveCoinAmt());
                    po.setCreateTime(x.getCreateTime());
                    po.setUpdateTime(x.getUpdateTime());
                    po.setDealFinishTime(x.getDealFinishTime());
                    po.setFee(x.getFee());
                    po.setOrderState(x.getOrderState().getCode());
                    po.setFeeRate(x.getFeeRate());
                    po.setBatchNo(x.getBatchNo());
                });

        return po;
    }

    public PageInfo<ScatterOrderListDO> translator2PageDO(Page<ScatterOrderPO> page) {
        PageInfo<ScatterOrderListDO> pageOrderListDO = new PageInfo<>();
        pageOrderListDO.setPageNo(page.getPageNum());
        pageOrderListDO.setPageSize(page.getPageSize());
        pageOrderListDO.setTotalCount(page.getTotal());
        pageOrderListDO.setTotalPage(page.getPages());
        pageOrderListDO.setPageContent(translator2DO(page.getResult()));
        return pageOrderListDO;
    }

    public ScatterOrderListDO translator2DO(List<ScatterOrderPO> scatterOrderPOList) {
        ScatterOrderListDO orderListDO = new ScatterOrderListDO();
        List<ScatterOrderDO> orderDOList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(scatterOrderPOList)){
            scatterOrderPOList.forEach(x ->{
                ScatterOrderDO orderDO = translator2DO(x);
                orderDOList.add(orderDO);
            });
            orderListDO.setScatterOrderDOList(orderDOList);
        }
        return orderListDO;
    }

    private ScatterOrderDO translator2DO(ScatterOrderPO po) {
        ScatterOrderDO scatterOrderDO = new ScatterOrderDO();
        Optional.ofNullable(po)
                .ifPresent(x ->{
                    scatterOrderDO.setUserDO(new UserLoginDO(x.getUserNo(), x.getEquipmentNo(), x.getSourceType(), x.getIp(), x.getPort()));
                    scatterOrderDO.setOrderId(x.getOrderId());
                    scatterOrderDO.setDepositCoinAmt(x.getDepositCoinAmt());
                    scatterOrderDO.setDepositCoinCode(new CoinDO(x.getDepositCoinCode()));
                    scatterOrderDO.setReceiveCoinAmt(x.getReceiveCoinAmt());
                    scatterOrderDO.setReceiveCoinCode(new CoinDO(x.getReceiveCoinCode()));
                    scatterOrderDO.setId(x.getId());
                    scatterOrderDO.setFee(x.getFee());
                    scatterOrderDO.setCreateTime(x.getCreateTime());
                    scatterOrderDO.setUpdateTime(x.getUpdateTime());
                    scatterOrderDO.setDealFinishTime(x.getDealFinishTime());
                    scatterOrderDO.setRemark(x.getRemark());
                    scatterOrderDO.setBatchNo(x.getBatchNo());
                    scatterOrderDO.setOrderState(ScatterOrderDO.OrderStateEnum.getEnumByCode(x.getOrderState()));
                    scatterOrderDO.setFeeRate(x.getFeeRate());
                });
        return scatterOrderDO;
    }

    public List<ScatterOrderExtPO> translator2PO(List<ScatterOrderDO> scatterOrderDOList) {
        List<ScatterOrderExtPO> list = new ArrayList<>();
        scatterOrderDOList.forEach(x -> list.add(translator2PO(x)));
        return list;
    }
}
