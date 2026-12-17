package com.swftcoin.swap.application.validation.path;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderExtPO;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderMapper;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderPO;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.domain.domainservice.CoinDomainService;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.nft.NftOrderDO;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftItemReq;
import com.swftcoin.swap.infrastructure.client.path.resp.QueryNftItemResp;
import com.swftcoin.swap.infrastructure.utils.CoinListUtils;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.nio.Buffer;
import java.util.List;
import java.util.Map;

@Component
public class PathCoinValidation implements PathSwapValidation{

    @Autowired
    private CoinDomainService coinDomainService;

    @Autowired
    private SwftNftOrderMapper swftNftOrderMapper;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;


    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private PathClient pathClient;



    @Override
    public void verify(NftOrderDO nftOrderDO) {

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(nftOrderDO.getOrderSide()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
        //是否开启买和卖
        String nftOpenInfo = swapApplicationUtils.getNftOpenInfo();
        JSONObject jsonObject = JSON.parseObject(nftOpenInfo);
        if(jsonObject.getString(nftOrderDO.getOrderSide().getValue()).equalsIgnoreCase("N")){
            BusinessException.thorwExceptionIfTrue(nftOrderDO.getOrderSide().getCode().equalsIgnoreCase("1"), ResponseErrorCodeEnum.BUY_NFT_NOT_SUPPORT);
            BusinessException.thorwExceptionIfTrue(nftOrderDO.getOrderSide().getCode().equalsIgnoreCase("0"), ResponseErrorCodeEnum.SELL_NFT_NOT_SUPPORT);
        }

        CoinDO coinCode = null;


        if(nftOrderDO.getOrderSide().equals(NftOrderDO.OrderSideEnum.buy)){

            BusinessException.thorwExceptionIfEmpty(nftOrderDO.getNftId());

            //设置订单基本信息
            QueryNftItemReq req = new QueryNftItemReq();
            req.setId(Long.parseLong(nftOrderDO.getNftId()));
//            req.setIndex(nftOrderDO.getIndex());
//            req.setMainnet(nftOrderDO.getMainnet());
            QueryNftItemResp queryNftItemResp = pathClient.queryNftItem(req);
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(queryNftItemResp), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(queryNftItemResp.getAssets()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

            nftOrderDO.setTokenId(queryNftItemResp.getAssets().get(0).getTokenId());
            nftOrderDO.setPlatformId(String.valueOf(queryNftItemResp.getAssets().get(0).getPlatformId()));
            nftOrderDO.setNftChain(queryNftItemResp.getAssets().get(0).getMainnet());
            nftOrderDO.setNftName(queryNftItemResp.getAssets().get(0).getName());
            nftOrderDO.setNftLogoUrl(queryNftItemResp.getAssets().get(0).getImageUrl());

            //用户自定义币种
            coinCode = new CoinDO(nftOrderDO.getDepositCoinCode());


            SwftNftOrderExtPO swftNftOrderPO = new SwftNftOrderExtPO();
            swftNftOrderPO.setNftId(nftOrderDO.getNftId());
            swftNftOrderPO.setReceiveCoinCode(nftOrderDO.getReceiveCoinCode());
            //同一个 nft只能有一笔进行中的订单记录
            List<SwftNftOrderPO> swftNftOrderPOS = swftNftOrderMapper.selectByParams(swftNftOrderPO);
            if(!CollectionUtils.isEmpty(swftNftOrderPOS)){
                swftNftOrderPOS.forEach(x -> BusinessException.thorwExceptionIfTrue
                        (
                                !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.complete.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.wait_detect.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.wait_approve.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.wait_approve_ing.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.fail.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.timeout.getCode()) ,
                                ResponseErrorCodeEnum.REQUEST_LIMIT
                        ));
            }
        }else {

            //校验卖 nft 的参数
            BusinessException.thorwExceptionIfEmpty(
                    nftOrderDO.getNftChain(),
                    nftOrderDO.getTokenId(),
                    nftOrderDO.getPlatformId(),
                    nftOrderDO.getPlatformAddr(),
                    nftOrderDO.getPaymentContract()

            );

            //根据基本币种合约查询币种名称
            CoinListExtPO coinListPO = new CoinListExtPO();
            coinListPO.setMainNetwork(nftOrderDO.getNftChain());
            coinListPO.setNftContact(nftOrderDO.getPaymentContract());
            coinListPO.setIsSupportAdvanced("Y");
            List<CoinListPO> coinListPOS = coinListMapper.selectByParams(coinListPO);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(coinListPOS), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

            //用户自定义币种
            coinCode = new CoinDO(nftOrderDO.getReceiveCoinCode());

            SwftNftOrderExtPO swftNftOrderPO = new SwftNftOrderExtPO();
            swftNftOrderPO.setDepositCoinCode(nftOrderDO.getDepositCoinCode());
            swftNftOrderPO.setTokenId(nftOrderDO.getTokenId());
            swftNftOrderPO.setMainnet(nftOrderDO.getNftChain());
            swftNftOrderPO.setPlatformId(nftOrderDO.getPlatformId());
            //同一个 nft只能有一笔进行中的订单记录
            List<SwftNftOrderPO> swftNftOrderPOS = swftNftOrderMapper.selectByParams(swftNftOrderPO);
            if(!CollectionUtils.isEmpty(swftNftOrderPOS)){
                swftNftOrderPOS.forEach(x -> BusinessException.thorwExceptionIfTrue
                        (
                                !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.complete.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.fail.getCode())
                                        && !x.getOrderStatus().equals(NftOrderDO.OrderStatusEnum.timeout.getCode()) ,
                                ResponseErrorCodeEnum.REQUEST_LIMIT
                        ));
            }
        }

        //校验用户自定义币种是否支持
        List<String> coinDOList = CoinListUtils.getAllCodesList();
        BusinessException.thorwExceptionIfFalse(coinDOList.contains(coinCode.getCoinCode()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
    }
}
