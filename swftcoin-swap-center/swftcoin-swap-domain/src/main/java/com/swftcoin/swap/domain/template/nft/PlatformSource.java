package com.swftcoin.swap.domain.template.nft;

import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.swap.api.vo.path.GetBaseInfoVO;
import com.swftcoin.swap.api.vo.path.GetListVO;
import com.swftcoin.swap.domain.model.nft.NftBaseInfoDO;
import com.swftcoin.swap.domain.model.nft.NftListDO;
import com.swftcoin.swap.domain.model.nft.NftTypeEmun;
import com.swftcoin.swap.infrastructure.client.path.PathClient;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftCollectionsReq;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftItemReq;
import com.swftcoin.swap.infrastructure.client.path.req.QueryNftPlatformReq;
import com.swftcoin.swap.infrastructure.client.path.resp.QueryNftCollectionsResp;
import com.swftcoin.swap.infrastructure.client.path.resp.QueryNftItemResp;
import com.swftcoin.swap.infrastructure.client.path.resp.QueryNftPlatformResp;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class PlatformSource extends AbsSource{


    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private PathClient pathClient;



    @Override
    public NftTypeEmun getSourceType() {
        return NftTypeEmun.platform;
    }

    @Override
    public GetBaseInfoVO getBaseInfo(NftBaseInfoDO nftBaseInfoDO) {

        QueryNftPlatformReq req = new QueryNftPlatformReq();
        req.setOrderBy("sort ASC");
        req.setKeywords(nftBaseInfoDO.getKeywords());
        req.setIsGamefi("0");
        req.setPage(nftBaseInfoDO.getPage());
        req.setPageSize(nftBaseInfoDO.getPageSize());
        QueryNftPlatformResp resp = pathClient.queryNftPlatformPage(req);
        List<QueryNftPlatformResp.Assets> list = resp.getAssets();
        if(CollectionUtils.isEmpty(list)){
            return new GetBaseInfoVO();
        }

        List<GetBaseInfoVO.Info> lists = new ArrayList<>();
        list.forEach(x ->{
            GetBaseInfoVO.Info info = new GetBaseInfoVO.Info();
            info.setId(String.valueOf(x.getId()));
            info.setImageUrl(x.getImageUrl());
            info.setItemNum(String.valueOf(x.getItemNum()));
            info.setName(x.getName());
            info.setType(this.getSourceType().getCode());
            lists.add(info);
        });

        return new GetBaseInfoVO(Long.parseLong(resp.getTotal()), lists);
    }


    @Override
    public GetListVO getList(NftListDO nftListDO) {
        //查询列表数据
        QueryNftItemResp queryNftItemResp = queryItem(nftListDO);
        if(CollectionUtils.isEmpty(queryNftItemResp.getAssets())){
            return new GetListVO();
        }

        //查询集合
        List<QueryNftCollectionsResp.Assets> queryCollections = queryCollections(queryNftItemResp.getAssets());

        //查询平台
        Map<Long, QueryNftPlatformResp.Assets> map = queryPlatform(queryNftItemResp.getAssets());

        //查询合约对应币种
//        List<CoinListPO> coinListPOList = queryCoinList();

        //封装返回值
        return buildVO(queryNftItemResp, queryCollections, map);
    }

    private Map<Long, QueryNftPlatformResp.Assets> queryPlatform(List<QueryNftItemResp.Assets> list) {

        List<Long> platformIds = list.stream()
                .filter(x -> !ObjectUtil.isEmpty(x.getPlatformId()))
                .map(QueryNftItemResp.Assets::getLongPlatformId).distinct()
                .collect(Collectors.toList());

        if(CollectionUtils.isEmpty(platformIds)){
            return new HashMap<>();
        }

        QueryNftPlatformReq req = new QueryNftPlatformReq();
        req.setIdIn(StringUtils.join(platformIds, ","));
        QueryNftPlatformResp resp = pathClient.queryNftPlatform(req);
        return Optional.ofNullable(resp)
                .map(QueryNftPlatformResp::getAssets)
                .map(x -> x.stream().collect(Collectors.toMap(QueryNftPlatformResp.Assets::getLongId, Function.identity())))
                .orElse(new HashMap<>());
    }

    private GetListVO buildVO(QueryNftItemResp queryNftItemResp,
                              List<QueryNftCollectionsResp.Assets> queryCollections,
                              Map<Long, QueryNftPlatformResp.Assets> map) {

        List<GetListVO.Info> lists = new ArrayList<>();
        for (QueryNftItemResp.Assets swftNftItemsPO : queryNftItemResp.getAssets()) {
            GetListVO.Info info = new GetListVO.Info();
            info.setContractAddress(swftNftItemsPO.getContractAddress());
            info.setCurrentPrice(swftNftItemsPO.getCurrentPrice());
            info.setId(String.valueOf(swftNftItemsPO.getId()));
            info.setImageUrl(swftNftItemsPO.getImageUrl());
            info.setMainnet(swftNftItemsPO.getMainnet());
            info.setName(swftNftItemsPO.getName());
            info.setOwnerAddress(swftNftItemsPO.getOwnerAddress());
            info.setPaymentContract(swftNftItemsPO.getPaymentContract());
            info.setPaymentDecimals(String.valueOf(swftNftItemsPO.getPaymentDecimals()));
            info.setPaymentUrl(swftNftItemsPO.getPaymentUrl());
            info.setPlatformId(String.valueOf(swftNftItemsPO.getPlatformId()));
            info.setTokenId(swftNftItemsPO.getTokenId());
            if(map.containsKey(swftNftItemsPO.getLongPlatformId())){
                info.setIsSupportAny(
                        Integer.parseInt(
                                map.get(swftNftItemsPO.getLongPlatformId()).getIsSupportAny()
                        )
                );
                info.setPlatformUrl(map.get(swftNftItemsPO.getLongPlatformId()).getImageUrl());
            }

            String coinCode = redisUtil.hget("coinList", swftNftItemsPO.getMainnet() + "-" + swftNftItemsPO.getPaymentContract());
            if(ObjectUtil.isEmpty(coinCode) && !ObjectUtil.isEmpty(swftNftItemsPO.getPaymentContract())){
                continue;
            }
            info.setPaymentTokenName(coinCode);

            lists.add(info);
        }

        List<GetListVO.Collection> collectionlist = new ArrayList<>();

        for (QueryNftCollectionsResp.Assets assets : queryCollections) {
            GetListVO.Collection collection = new GetListVO.Collection();
            collection.setCollectionId(String.valueOf(assets.getId()));
            collection.setName(assets.getName());
            collection.setImageUrl(assets.getImageUrl());
            collectionlist.add(collection);
        }
        return new GetListVO(CollectionUtils.isEmpty(lists) ? 0 : Long.parseLong(queryNftItemResp.getTotal()), lists, collectionlist);
    }


    private List<CoinListPO> queryCoinList() {
        CoinListExtPO coinListPO = new CoinListExtPO();
        return  coinListMapper.selectByParams(coinListPO);
    }

    private List<QueryNftCollectionsResp.Assets> queryCollections(List<QueryNftItemResp.Assets> list) {
        List<Long> collectionId = list.stream()
                .filter(x -> !ObjectUtil.isEmpty(x.getCollectionId()))
                .map(QueryNftItemResp.Assets::getLongCollectionId)
                .distinct()
                .collect(Collectors.toList());
        if(CollectionUtils.isEmpty(collectionId)){
            return new ArrayList<>();
        }
        QueryNftCollectionsReq req = new QueryNftCollectionsReq();
        req.setIdIn(StringUtils.join(collectionId, ","));
        QueryNftCollectionsResp resp = pathClient.queryNftCollections(req);
        return Optional.ofNullable(resp)
                .map(QueryNftCollectionsResp::getAssets)
                .orElse(new ArrayList<>());
    }

    private QueryNftItemResp queryItem(NftListDO nftListDO) {
        QueryNftItemReq req = new QueryNftItemReq();
        req.setPlatformId(Long.parseLong(nftListDO.getKeyId()));
        req.setOrderBy("current_price DESC");
        req.setPage(nftListDO.getPage());
        req.setPageSize(nftListDO.getPageSize());
        if(!ObjectUtil.isEmpty(nftListDO.getBuyNow())){
            req.setBuyNow("true");
//            po.setNeedExistContact(true);
        }
        req.setKeywords(nftListDO.getKeywords());
        if(nftListDO.getPriceOrder().equals("asc")){
            req.setOrderBy("current_price ASC");
        }

        return pathClient.queryNftItemPage(req);
    }
}
