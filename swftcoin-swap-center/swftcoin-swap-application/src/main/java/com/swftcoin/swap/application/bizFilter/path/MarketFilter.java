package com.swftcoin.swap.application.bizFilter.path;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.path.QuoteReq;
import com.swftcoin.swap.domain.domainservice.MarketInfoDomainService;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.PathQuoteReq;
import com.swftcoin.swap.infrastructure.client.path.resp.PathQuoteResp;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class MarketFilter implements PathBizFilter{

    @Autowired
    private PathClient pathClient;


    @Autowired
    private MarketInfoDomainService marketInfoDomainService;

    @SneakyThrows
    @Override
    public void filter(NftOrderDO nftOrderDO) {
        PathQuoteReq req = new PathQuoteReq();
        CoinDO coinCode = null;
        String nftId = null;

        if(nftOrderDO.getOrderSide().equals(NftOrderDO.OrderSideEnum.buy)){
            coinCode = new CoinDO(nftOrderDO.getDepositCoinCode());
            nftId = nftOrderDO.getReceiveCoinCode();
            nftOrderDO.setNftId(nftId);
        }else {
            coinCode = new CoinDO(nftOrderDO.getReceiveCoinCode());
        }

        //冗余数据,方便之后调用
        nftOrderDO.setUserCoinCode(coinCode);

        //查询汇率, 买 nft 只需要传递 nftId; 其余参数为卖 nft 时候传递的
        req.setNftId(nftId);
        req.setOrderSide(nftOrderDO.getOrderSide().getCode());
        req.setFromAddress(nftOrderDO.getUserAddr().getAddr());
        //卖nft:depositCoinCode表示该 nft 的合约
        req.setFromTokenAddress(nftOrderDO.getDepositCoinCode());
        req.setFromTokenChain(nftOrderDO.getNftChain());
        req.setTokenId(nftOrderDO.getTokenId());
        req.setPlatformId(String.valueOf(nftOrderDO.getPlatformId()));
        req.setPaymentContract(nftOrderDO.getPaymentContract());
        req.setIndex(nftOrderDO.getIndex());
        req.setMainnet(nftOrderDO.getMainnet());
        PathQuoteResp quoteResp = pathClient.quote(req);
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(quoteResp), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

        //计算数量
        nftOrderDO.setBaseCoinCode(new CoinDO(quoteResp.getBaseCoinCode()));
        nftOrderDO.setBaseCoinCodeChain(quoteResp.getBaseCoinChain());
        marketInfoDomainService.convertRate(quoteResp, req.getOrderSide(), coinCode.getCoinCode(), true, true, nftOrderDO);
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(nftOrderDO.getCommonSwapResp()), ResponseErrorCodeEnum.CODE50010);

        nftOrderDO.setFeeRate(quoteResp.getFeeRate());
        nftOrderDO.setFeeAmt(quoteResp.getFeeAmt());
        nftOrderDO.setChainFeeAmt(quoteResp.getChainFeeAmt());
        nftOrderDO.setMainCoinCode(quoteResp.getMainCoinCode());
        nftOrderDO.setBaseCoinAmt(quoteResp.getBaseCoinAmt());
        nftOrderDO.setTxInfo(quoteResp.getTxInfo());
        nftOrderDO.setNftPlatform(quoteResp.getDex());
        nftOrderDO.setSupportAnyV2(quoteResp.getSupportAnyV2());

        //使用 path 返回的PlatformId
        nftOrderDO.setPlatformId(quoteResp.getPlatformId());
        if(nftOrderDO.getOrderSide().equals(NftOrderDO.OrderSideEnum.buy)){
            nftOrderDO.setReceiveCoinAmt("1");
            nftOrderDO.setDepositCoinAmt(quoteResp.getUserCoinAmt());
        }else {
            nftOrderDO.setReceiveCoinAmt(quoteResp.getUserCoinAmt());
            nftOrderDO.setDepositCoinAmt("1");
        }

        //校验用户地址
        BusinessException.thorwExceptionIfTrue(!nftOrderDO.getUserAddr().verifyAddressByCode(quoteResp.getMainCoinCode()), ResponseErrorCodeEnum.DESTINATION_ADDR_INVALID);
    }
}
