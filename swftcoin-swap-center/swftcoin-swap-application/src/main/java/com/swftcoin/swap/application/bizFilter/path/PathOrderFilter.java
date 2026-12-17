//package com.swftcoin.swap.application.bizFilter.path;
//
//import cn.hutool.core.util.ObjectUtil;
//import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
//import com.swftcoin.infrastructure.exception.BusinessException;
//import com.swftcoin.swap.domain.domainservice.AddressDomainService;
//import com.swftcoin.swap.domain.model.coin.AddressDO;
//import com.swftcoin.swap.domain.model.nft.NftOrderDO;
//import com.swftcoin.swap.domain.model.order.OrderDO;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.util.StringUtils;
//
////@Component
////@Order(2)
//@Slf4j
//public class PathOrderFilter implements PathBizFilter{
//
//
//    @Autowired
//    private AddressDomainService addressDomainService;
//
//
//
//    @Override
//    public void filter(NftOrderDO nftOrderDO) {
//
//        String platformAddr = null;
//        if(nftOrderDO.getOrderSide().equals(NftOrderDO.OrderSideEnum.buy)){
//            platformAddr = addressDomainService.chooseOwnPlatformAddr(nftOrderDO.getUserCoinCode());
//
//        }else {
//            //nft 复用地址采用基本户
//            platformAddr = addressDomainService.chooseOwnBaseAddr(nftOrderDO.getBaseCoinCode());
//        }
//
//        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(platformAddr), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
//        nftOrderDO.setPlatformAddr(new AddressDO(platformAddr));
//    }
//}
