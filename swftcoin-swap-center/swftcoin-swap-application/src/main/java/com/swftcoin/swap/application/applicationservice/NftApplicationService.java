package com.swftcoin.swap.application.applicationservice;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.nft.QuoteReq;
import com.swftcoin.swap.api.request.nft.SwapReq;
import com.swftcoin.swap.api.vo.nft.QuoteVO;
import com.swftcoin.swap.api.vo.nft.SwapVO;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.domain.domainservice.NftDomainService;
import com.swftcoin.swap.domain.model.nft.NftCoinQuoteDO;
import com.swftcoin.swap.domain.model.nft.NftEthQuoteDO;
import com.swftcoin.swap.infrastructure.client.path.NftClient;
import com.swftcoin.swap.infrastructure.client.path.resp.BlurPreInfoResp;
import com.swftcoin.swap.infrastructure.client.path.resp.GemPreInfoResp;
import com.swftcoin.swap.infrastructure.client.path.resp.OrderDetailResp;
import javafx.util.Pair;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NftApplicationService {
    @Autowired
    private NftClient nftClient;
    @Autowired
    private NftDomainService nftDomainService;
    @Autowired
    private CoinListMapper coinListMapper;



    public QuoteVO quote(QuoteReq req) {
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinListMapper.selectByCoinCode(req.getDepositCoinCode())), ResponseErrorCodeEnum.LLEGAL_REQUEST);

        //暂时不支持卖
        if(!req.getSide().equals("buy")){
            return null;
        }

        OrderDetailResp orderDetailResp = nftClient.orderDetail(req.getContractAddress(), req.getTokenId());
        if(ObjectUtil.isEmpty(orderDetailResp)){
            return null;
        }
        //基本币走对应的逻辑
        if(orderDetailResp.getBaseCoinCode().equals(req.getDepositCoinCode())){
            //计算eth上浮
            NftEthQuoteDO nftEthQuoteDO = nftDomainService.converEthAmt(orderDetailResp);
            return QuoteVO.build(nftEthQuoteDO.getGaseFee(), nftEthQuoteDO.getTransactionFee(), nftEthQuoteDO.getBaseCoinCode(), nftEthQuoteDO.getPrice());
        }

        //代币走对应的逻辑
        //计算eth上浮
        NftEthQuoteDO nftEthQuoteDO = nftDomainService.converEthAmt(orderDetailResp);
        //转换成存币的数量
        NftCoinQuoteDO nftCoinQuoteDO = nftDomainService.converDepositAmt(req.getDepositCoinCode(), nftEthQuoteDO);

        return QuoteVO.build(nftCoinQuoteDO.getGaseFee(), nftCoinQuoteDO.getTransactionFee(), nftCoinQuoteDO.getDepositCoinCode(), nftEthQuoteDO.getPrice());
    }

    public SwapVO swap(SwapReq req) {

        this.swapCheck(req);

        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                Constants.LOCK_API_PREFIX  + "NFTSWAP_" + req.getReceiveAddress(),
                0,
                5)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }

        //主币
        OrderDetailResp orderDetailResp = nftClient.orderDetail(req.getContractAddress(), req.getTokenId());
        if(ObjectUtil.isEmpty(orderDetailResp)){
            return null;
        }
        //暂不支持基本币, 基本币走path平添
        if(orderDetailResp.getBaseCoinCode().equals(req.getDepositCoinCode())){
//            return swapNftByEth(req, orderDetailResp);
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }

        //代币走对应的逻辑
        return swapNftByToken(req, orderDetailResp);

    }

    private void swapCheck(SwapReq req) {
        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinListMapper.selectByCoinCode(req.getDepositCoinCode())), ResponseErrorCodeEnum.LLEGAL_REQUEST);
        //暂时不支持卖
        BusinessException.thorwExceptionIfTrue(!req.getSide().equals("buy"), ResponseErrorCodeEnum.LLEGAL_REQUEST);
        //同一个 nft只能有一笔进行中的订单记录
        BusinessException.thorwExceptionIfTrue(isNftHasOrder(), ResponseErrorCodeEnum.BUY_NFT_NOT_SUPPORT);


    }

    private boolean isNftHasOrder() {
        return false;
    }

    private SwapVO swapNftByToken(SwapReq req, OrderDetailResp orderDetailResp) {
        //计算eth上浮
        NftEthQuoteDO nftEthQuoteDO = nftDomainService.converEthAmt(orderDetailResp);
        //转换成存币的数量
        NftCoinQuoteDO nftCoinQuoteDO = nftDomainService.converDepositAmt(req.getDepositCoinCode(), nftEthQuoteDO);
       //调用path获取兑换的call_Data


        return SwapVO.build();
    }

    private Pair<String, String> getBlurAndGemToken() {
        BlurPreInfoResp blurPreInfoResp = this.getBlurPreInfo();
        GemPreInfoResp gemPreInfoResp = this.getGemPreInfo();
        String blurToken = this.signBlurMessge(blurPreInfoResp);
        String gemToken = this.signGemMessge(gemPreInfoResp);

        return null;
    }

    private SwapVO swapNftByEth(SwapReq req, OrderDetailResp orderDetailResp) {
        //计算eth上浮
        NftEthQuoteDO nftEthQuoteDO = nftDomainService.converEthAmt(orderDetailResp);
        //获取gem和blur的token
//        Pair<String, String> blurAndGemToken = getBlurAndGemToken();

        //调用合约存币方法

        return SwapVO.build();
    }

    private String signGemMessge(GemPreInfoResp gemPreInfoResp) {
        return null;
    }

    private String signBlurMessge(BlurPreInfoResp blurPreInfoResp) {
        return null;
    }

    private GemPreInfoResp getGemPreInfo() {
        return nftClient.gemPreInfo();
    }

    private BlurPreInfoResp getBlurPreInfo() {
        return nftClient.blurPreInfo();
    }
}
