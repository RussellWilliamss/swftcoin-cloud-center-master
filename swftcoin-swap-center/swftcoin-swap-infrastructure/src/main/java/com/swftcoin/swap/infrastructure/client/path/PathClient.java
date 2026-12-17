package com.swftcoin.swap.infrastructure.client.path;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.exception.SystemInnerException;
import com.swftcoin.swap.infrastructure.client.path.req.*;
import com.swftcoin.swap.infrastructure.client.path.resp.*;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import com.swftcoin.swap.infrastructure.utils.VerifyUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Slf4j
public class PathClient {


    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private CoinListMapper coinListMapper;

//    @Autowired
//    private SwftNftItemsMapper swftNftItemsMapper;


    /**
     * 调用 path 获取txData
     * @param req
     * @return
     */
    public SwapResp swap(SwapReq req){
        try {
            String pathSwapUrl = swapApplicationUtils.getPathSwapUrl();
            String params = JSON.toJSONString(req);
            log.info("PathClient.swap request url is {}, params is {}", pathSwapUrl, params);
            String result = HttpUtil.post(pathSwapUrl, params);
            log.info("PathClient.swap response is {} ", result);
            if(ObjectUtil.isEmpty(result)){
                return null;
            }

            JSONObject jsonObject = JSON.parseObject(result);
            if(jsonObject.getString("resCode").equals("100")){
                SwapResp resp = new SwapResp();
                JSONObject txData = jsonObject.getJSONObject("data").getJSONObject("txData");
                resp.setFrom(txData.getString("from"));
                resp.setTo(txData.getString("to"));
                resp.setValue(txData.getString("value"));
                resp.setGas(txData.getInteger("gas"));
                resp.setData(txData.getString("data"));
                return resp;
            }
        }catch (SystemInnerException e) {
            throw e;
        } catch (Exception e) {
            log.error("PathClient.swap has a error", e);
        }
        return null;
    }

    /**
     * 询价
     * @param req
     * @return
     */
    public PathQuoteResp quote(PathQuoteReq req){
        try {

            CoinListExtPO coinListPO = new CoinListExtPO();

            if(req.getOrderSide().equals("1")){
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getNftId()));

                QueryNftItemReq queryNftItemReq = new QueryNftItemReq();
                queryNftItemReq.setId(Long.parseLong(req.getNftId()));
                queryNftItemReq.setMainnet(req.getMainnet());
                queryNftItemReq.setIndex(req.getIndex());
                queryNftItemReq.setBuyNow("true");
                QueryNftItemResp queryNftItemResp = queryNftItem(queryNftItemReq);

                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(queryNftItemResp), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(queryNftItemResp.getAssets()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                QueryNftItemResp.Assets assets = queryNftItemResp.getAssets().get(0);
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(assets.getPaymentContract()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(assets.getCurrentPrice()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

                req.setFromTokenAddress(assets.getPaymentContract());
                req.setFromTokenChain(assets.getMainnet());
                req.setTokenId(assets.getTokenId());
                req.setPlatformId(String.valueOf(assets.getPlatformId()));

                if(assets.getMainnet().equals("AVALANCHE")){
                    assets.setMainnet("AVAXC");
                }
                coinListPO.setMainNetwork(assets.getMainnet());
                coinListPO.setNftContact(assets.getPaymentContract());
            }else {
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getFromTokenAddress()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getFromTokenChain()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getTokenId()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getPlatformId()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getPaymentContract()));

                req.setFromTokenAddress(req.getFromTokenAddress());
                req.setFromTokenChain(req.getFromTokenChain());
                req.setTokenId(req.getTokenId());
                req.setPlatformId(String.valueOf(req.getPlatformId()));

                coinListPO.setMainNetwork(req.getFromTokenChain());
                coinListPO.setNftContact(req.getPaymentContract());
            }


            List<CoinListPO> coinListPOS = coinListMapper.selectByParams(coinListPO);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(coinListPOS), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);


            String pathQuoteUrl = swapApplicationUtils.getPathQuoteUrl();
            JSONObject params = JSON.parseObject(JSON.toJSONString(req));
            log.info("PathClient.quote request url is {}, params is {}", pathQuoteUrl, params.toJSONString());
            String resp = HttpUtil.get(pathQuoteUrl, params, 10000);
            log.info("PathClient.quote response is {} ", resp);

            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(resp), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            JSONObject jsonObject = JSON.parseObject(resp);
            BusinessException.thorwExceptionIfTrue(!jsonObject.getString("resCode").equals("100"), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(jsonObject.getJSONObject("data")), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(jsonObject.getJSONObject("data").getJSONArray("txData")), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);

            //只取第一条
            JSONObject txData = jsonObject.getJSONObject("data").getJSONArray("txData").getJSONObject(0);
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(txData), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            PathQuoteResp pathQuoteResp = JSON.parseObject(txData.toJSONString(), PathQuoteResp.class);


            //设置基本币
            pathQuoteResp.setBaseCoinCodeAddress(coinListPOS.get(0).getNftContact());
            pathQuoteResp.setBaseCoinCode(coinListPOS.get(0).getCoinCode());
            pathQuoteResp.setBaseCoinChain(coinListPOS.get(0).getMainNetwork());
            return pathQuoteResp;
        }catch (SystemInnerException e) {
            throw e;
        }  catch (Exception e) {
            log.error("PathClient.quote has a error", e);
            return null;
        }
    }


    /**
     * 询价
     * @param req
     * @return
     */
    public List<PathQuoteResp> quote2(PathQuoteReq req){
        try {

            CoinListExtPO coinListPO = new CoinListExtPO();

            if(req.getOrderSide().equals("1")){
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getNftId()));

                QueryNftItemReq queryNftItemReq = new QueryNftItemReq();
                queryNftItemReq.setId(Long.parseLong(req.getNftId()));
                queryNftItemReq.setMainnet(req.getMainnet());
                queryNftItemReq.setIndex(req.getIndex());
                queryNftItemReq.setBuyNow("true");
                QueryNftItemResp queryNftItemResp = queryNftItem(queryNftItemReq);
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(queryNftItemResp), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(queryNftItemResp.getAssets()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                QueryNftItemResp.Assets assets = queryNftItemResp.getAssets().get(0);
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(assets.getPaymentContract()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(assets.getCurrentPrice()), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);


                req.setFromTokenAddress(assets.getPaymentContract());
                req.setFromTokenChain(assets.getMainnet());
                req.setTokenId(assets.getTokenId());
                req.setPlatformId(String.valueOf(assets.getPlatformId()));

                coinListPO.setMainNetwork(assets.getMainnet());
                coinListPO.setNftContact(assets.getPaymentContract());
            }else {
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getFromTokenAddress()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getFromTokenChain()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getTokenId()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getPlatformId()));
                BusinessException.thorwExceptionIfEmpty(ObjectUtil.isEmpty(req.getPaymentContract()));

                req.setFromTokenAddress(req.getFromTokenAddress());
                req.setFromTokenChain(req.getFromTokenChain());
                req.setTokenId(req.getTokenId());
                req.setPlatformId(String.valueOf(req.getPlatformId()));

                coinListPO.setMainNetwork(req.getFromTokenChain());
                coinListPO.setNftContact(req.getPaymentContract());
            }


            List<CoinListPO> coinListPOS = coinListMapper.selectByParams(coinListPO);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(coinListPOS), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);


            String pathQuoteUrl = swapApplicationUtils.getPathQuoteUrl();
            //path 不兼容 trx 地址,转换成 evm 地址
            if(VerifyUtils.verifyAddressByCode(req.getFromAddress(), "TRX")){
                req.setFromAddress("0xee9abec5e9810b3c749a8e77d529521b32430cb4");
            }
            JSONObject params = JSON.parseObject(JSON.toJSONString(req));
            log.info("PathClient.quote request url is {}, params is {}", pathQuoteUrl, params.toJSONString());
            String resp = HttpUtil.get(pathQuoteUrl, params, 10000);
            log.info("PathClient.quote response is {} ", resp);

            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(resp), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            JSONObject jsonObject = JSON.parseObject(resp);

            BusinessException.thorwExceptionIfTrue(!jsonObject.getString("resCode").equals("100"), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(jsonObject.getJSONObject("data")), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
            BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(jsonObject.getJSONObject("data").getJSONArray("txData")), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);


            JSONArray txDataArray = jsonObject.getJSONObject("data").getJSONArray("txData");
            List<PathQuoteResp> pathQuoteRespList = new ArrayList<>();
            for (Object o : txDataArray) {
                JSONObject txData = (JSONObject)o;
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(txData), ResponseErrorCodeEnum.NFT_NOT_SUPPOT_SWAP);
                PathQuoteResp pathQuoteResp = JSON.parseObject(txData.toJSONString(), PathQuoteResp.class);
                //设置基本币
                pathQuoteResp.setBaseCoinCodeAddress(coinListPOS.get(0).getNftContact());
                pathQuoteResp.setBaseCoinCode(coinListPOS.get(0).getCoinCode());
                pathQuoteResp.setBaseCoinChain(coinListPOS.get(0).getMainNetwork());
                pathQuoteRespList.add(pathQuoteResp);
            }

//            pathQuoteRespList = pathQuoteRespList.stream().sorted(Comparator.comparing(PathQuoteResp::getFromTokenAmount))
//                    .collect(Collectors.toList());

            return pathQuoteRespList;
        }catch (SystemInnerException e) {
            throw e;
        }  catch (Exception e) {
            log.error("PathClient.quote has a error", e);
            return null;
        }
    }

    /**
     * 获取地址拥有的 nft
     * @param req
     * @return
     */
    public PathGetOwnedAssetsResp getOwnedAssets(PathGetOwnedAssetsReq req) {
        String pathGetOwnedAssetsUrl = swapApplicationUtils.getPathGetOwnedAssetsUrl();
        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.getOwnedAssets request url is {}, params is {}", pathGetOwnedAssetsUrl, params.toJSONString());
        String resp = HttpUtil.get(pathGetOwnedAssetsUrl, params, 10000);
        log.info("PathClient.getOwnedAssets response is {} ", resp);

        PathGetOwnedAssetsResp vo = new PathGetOwnedAssetsResp();
        List<PathGetOwnedAssetsResp.Assets> assetsList = new ArrayList<>();
        if(!ObjectUtil.isEmpty(resp)){
            JSONObject jsonObject = JSON.parseObject(resp);
            Optional.ofNullable(jsonObject)
                    .filter(x -> jsonObject.getJSONObject("data") != null)
                    .filter(x -> !CollectionUtils.isEmpty(jsonObject.getJSONObject("data").getJSONArray("assets")))
                    .ifPresent(x ->{
                        JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONArray("assets");
                        jsonArray.forEach(v -> {
                            JSONObject jsonObj = (JSONObject)v;
                            PathGetOwnedAssetsResp.Assets assets = new PathGetOwnedAssetsResp.Assets();
                            assets.setTokenId(jsonObj.getString("tokenId"));
                            assets.setContractAddr(jsonObj.getString("contractAddr"));
                            assets.setName(jsonObj.getString("name"));
                            assets.setImageUrl(jsonObj.getString("imageUrl"));
                            assets.setCanSell(jsonObj.getString("canSell"));
                            assets.setPlatformId(jsonObj.getString("platformId"));
                            assets.setMainnet(jsonObj.getString("mainnet"));
                            assets.setIndex(jsonObj.getString("ind"));
                            assets.setPaymentInfo(jsonObj.getJSONObject("paymentInfo"));
                            assetsList.add(assets);
                        });

                    });
        }
        vo.setAssets(assetsList);
        return vo;
    }



    /**
     * 查询Collections
     * @param req
     * @return
     */
    public QueryNftCollectionsResp queryNftCollectionsPage(QueryNftCollectionsReq req) {
        String pathQueryNftCollectionsPageUrl = swapApplicationUtils.getPathQueryNftCollectionsPageUrl();
//        String pathQueryNftCollectionsPageUrl = "https://api.paths.finance/api/inner/queryNftCollectionsPage";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.queryNftCollectionsPage request url is {}, params is {}", pathQueryNftCollectionsPageUrl, params.toJSONString());
        String resp = HttpUtil.get(pathQueryNftCollectionsPageUrl, params, 10000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("assets"))
                .map(x ->{
                    List<QueryNftCollectionsResp.Assets> list = new ArrayList<>();
                    JSONArray jsonArray = x.getJSONArray("lists");
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        QueryNftCollectionsResp.Assets assets = new QueryNftCollectionsResp.Assets();
                        assets.setId(jsonObj.getString("id"));
                        assets.setName(jsonObj.getString("name"));
                        assets.setContractAddress(jsonObj.getString("contractAddress"));
                        assets.setImageUrl(jsonObj.getString("imageUrl"));
                        assets.setItemNum(jsonObj.getInteger("itemNum"));
                        assets.setType(jsonObj.getString("type"));
                        list.add(assets);
                    });
                    return new QueryNftCollectionsResp(list, x.getString("total"));
                }).orElse(new QueryNftCollectionsResp());
    }


    /**
     * 查询Collections
     * @param req
     * @return
     */
    public QueryNftCollectionsResp queryNftCollections(QueryNftCollectionsReq req) {
        String pathQueryNftCollectionsUrl = swapApplicationUtils.getPathQueryNftCollectionsUrl();
//        String pathQueryNftCollectionsUrl = "https://api.paths.finance/api/inner/queryNftCollectionsPage";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.pathQueryNftCollectionsUrl request url is {}, params is {}", pathQueryNftCollectionsUrl, params.toJSONString());
        String resp = HttpUtil.get(pathQueryNftCollectionsUrl, params, 10000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("assets"))
                .map(x ->{
                    List<QueryNftCollectionsResp.Assets> list = new ArrayList<>();
                    JSONArray jsonArray = x.getJSONArray("lists");
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        QueryNftCollectionsResp.Assets assets = new QueryNftCollectionsResp.Assets();
                        assets.setId(jsonObj.getString("id"));
                        assets.setName(jsonObj.getString("name"));
                        assets.setContractAddress(jsonObj.getString("contractAddress"));
                        assets.setImageUrl(jsonObj.getString("imageUrl"));
                        assets.setItemNum(jsonObj.getInteger("itemNum"));
                        assets.setType(jsonObj.getString("type"));
                        list.add(assets);
                    });
                    return new QueryNftCollectionsResp(list, x.getString("total"));
                }).orElse(new QueryNftCollectionsResp());
    }

    /**
     * 查询 Platform
     * @param req
     * @return
     */
    public QueryNftPlatformResp queryNftPlatformPage(QueryNftPlatformReq req) {
        String pathQueryNftPlatformPageUrl = swapApplicationUtils.getPathQueryNftPlatformPageUrl();
//        String pathQueryNftPlatformPageUrl = "https://api.paths.finance/api/inner/queryNftPlatformPage";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.queryNftPlatformPage request url is {}, params is {}", pathQueryNftPlatformPageUrl, params.toJSONString());
        String resp = HttpUtil.get(pathQueryNftPlatformPageUrl, params, 10000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("assets"))
                .map(x ->{
                    List<QueryNftPlatformResp.Assets> list = new ArrayList<>();
                    JSONArray jsonArray = x.getJSONArray("lists");
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        QueryNftPlatformResp.Assets assets = new QueryNftPlatformResp.Assets();
                        assets.setId(jsonObj.getString("id"));
                        assets.setName(jsonObj.getString("name"));
                        assets.setImageUrl(jsonObj.getString("imageUrl"));
                        assets.setItemNum(jsonObj.getInteger("itemNum"));
                        assets.setType(jsonObj.getString("type"));
                        list.add(assets);
                    });
                    return new QueryNftPlatformResp(list, x.getString("total"));
                }).orElse(new QueryNftPlatformResp());
    }


    /**
     * 查询 Platform
     * @param req
     * @return
     */
    public QueryNftPlatformResp queryNftPlatform(QueryNftPlatformReq req) {
        String pathQueryNftPlatformUrl = swapApplicationUtils.getPathQueryNftPlatformUrl();
//        String pathQueryNftPlatformUrl = "https://api.paths.finance/api/inner/queryNftPlatform";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.pathQueryNftPlatformUrl request url is {}, params is {}", pathQueryNftPlatformUrl, params.toJSONString());
        String resp = HttpUtil.get(pathQueryNftPlatformUrl, params, 10000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("assets"))
                .map(x ->{
                    List<QueryNftPlatformResp.Assets> list = new ArrayList<>();
                    JSONArray jsonArray = x.getJSONArray("lists");
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        QueryNftPlatformResp.Assets assets = new QueryNftPlatformResp.Assets();
                        assets.setId(jsonObj.getString("id"));
                        assets.setName(jsonObj.getString("name"));
                        assets.setImageUrl(jsonObj.getString("imageUrl"));
                        assets.setItemNum(jsonObj.getInteger("itemNum"));
                        assets.setType(jsonObj.getString("type"));
                        assets.setIsSupportAny(jsonObj.getString("isSupportAny"));
                        list.add(assets);
                    });
                    return new QueryNftPlatformResp(list, x.getString("total"));
                }).orElse(new QueryNftPlatformResp());
    }

    /**
     * 查询 Item
     * @param req
     * @return
     */
    public QueryNftItemResp queryNftItemPage(QueryNftItemReq req) {
        String pathQueryNftItemPageUrl = swapApplicationUtils.getPathQueryNftItemPageUrl();
//        String pathQueryNftItemPageUrl = "https://api.paths.finance/api/inner/queryNftItemPage";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.queryNftItemPage request url is {}, params is {}", pathQueryNftItemPageUrl, params.toJSONString());
        String resp = HttpUtil.get(pathQueryNftItemPageUrl, params, 30000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("assets"))
                .map(x ->{
                    List<QueryNftItemResp.Assets> list = new ArrayList<>();
                    JSONArray jsonArray = x.getJSONArray("lists");
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        QueryNftItemResp.Assets assets = new QueryNftItemResp.Assets();
                        assets.setId(jsonObj.getString("id"));
                        assets.setName(jsonObj.getString("name"));
                        assets.setPlatformId(jsonObj.getString("platformId"));
                        assets.setContractAddress(jsonObj.getString("contractAddress"));
                        assets.setTokenId(jsonObj.getString("tokenId"));
                        assets.setCurrentPrice(jsonObj.getString("currentPrice"));
                        assets.setPaymentContract(jsonObj.getString("paymentContract"));
                        assets.setPaymentDecimals(jsonObj.getInteger("paymentDecimals"));
                        assets.setPaymentUrl(jsonObj.getString("paymentUrl"));
                        assets.setOwnerAddress(jsonObj.getString("ownerAddress"));
                        assets.setImageUrl(jsonObj.getString("imageUrl"));
                        assets.setMainnet(jsonObj.getString("mainnet"));
                        assets.setIndex(jsonObj.getString("ind"));
                        list.add(assets);
                    });
                    return new QueryNftItemResp(list, x.getString("total"));
                }).orElse(new QueryNftItemResp());
    }


    /**
     * 查询 Item
     * @param req
     * @return
     */
    public QueryNftItemResp queryNftItem(QueryNftItemReq req) {
        String pathQueryNftItemUrl = swapApplicationUtils.getPathQueryNftItemUrl();
//        String pathQueryNftItemUrl = "https://api.paths.finance/api/inner/pathQueryNftItemUrl";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.queryNftItem request url is {}, params is {}", pathQueryNftItemUrl, params.toJSONString());
        String resp = HttpUtil.get(pathQueryNftItemUrl, params, 30000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("assets"))
                .map(x ->{
                    List<QueryNftItemResp.Assets> list = new ArrayList<>();
                    JSONArray jsonArray = x.getJSONArray("lists");
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        QueryNftItemResp.Assets assets = new QueryNftItemResp.Assets();
                        assets.setId(jsonObj.getString("id"));
                        assets.setName(jsonObj.getString("name"));
                        assets.setPlatformId(jsonObj.getString("platformId"));
                        assets.setContractAddress(jsonObj.getString("contractAddress"));
                        assets.setTokenId(jsonObj.getString("tokenId"));
                        assets.setCurrentPrice(jsonObj.getString("currentPrice"));
                        assets.setPaymentContract(jsonObj.getString("paymentContract"));
                        assets.setPaymentDecimals(jsonObj.getInteger("paymentDecimals"));
                        assets.setPaymentUrl(jsonObj.getString("paymentUrl"));
                        assets.setOwnerAddress(jsonObj.getString("ownerAddress"));
                        assets.setImageUrl(jsonObj.getString("imageUrl"));
                        assets.setMainnet(jsonObj.getString("mainnet"));
                        assets.setIndex(jsonObj.getString("ind"));
                        list.add(assets);
                    });
                    return new QueryNftItemResp(list, x.getString("total"));
                }).orElse(new QueryNftItemResp());
    }



    /**
     * 兑换询价
     * @param req
     * @return
     */
    public List<MultiQuoteResp> multiQuote(MultiQuoteReq req) {
        String pathMultiQuoteUrl = swapApplicationUtils.getPathMultiQuoteUrl();
//        String pathMultiQuoteUrl = "https://api.paths.finance/api/multiQuote";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.multiQuote request url is {}, params is {}", pathMultiQuoteUrl, params.toJSONString());

        String resp = HttpUtil.get(pathMultiQuoteUrl, params, 30000);

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x ->{
                    JSONArray jsonArray = x.getJSONArray("txData");
                    List<MultiQuoteResp> list = new ArrayList<>();
                    jsonArray.forEach(v -> {
                        JSONObject jsonObj = (JSONObject)v;
                        list.add(MultiQuoteResp.builder()
                                .fromTokenAmount(jsonObj.getString("fromTokenAmount"))
                                .fromTokenDecimal(jsonObj.getInteger("fromTokenDecimal"))
                                .toTokenAmount(jsonObj.getString("toTokenAmount"))
                                .toTokenDecimal(jsonObj.getInteger("toTokenDecimal"))
                                .dex(jsonObj.getString("dex"))
                                .path(jsonObj.getJSONArray("path"))
                                .fee(jsonObj.getString("fee"))
                                .feeToken(jsonObj.getString("feeToken"))
                                .contractAddress(jsonObj.getString("contractAddress"))
                                .amountOutMin(jsonObj.getString("amountOutMin"))
                                .logoUrl(jsonObj.getString("logoUrl"))
                                .dexStatus(jsonObj.getString("dexStatus"))
                                .estimatedTime(jsonObj.getInteger("estimatedTime"))
                                .depositMin(jsonObj.getString("depositMin"))
                                .depositMax(jsonObj.getString("depositMax"))
                                .chainFee(jsonObj.getString("chainFee"))
                                .fromAmountOutMin(jsonObj.getString("fromAmountOutMin"))
                                .receiveTokenAmount(jsonObj.getString("receiveTokenAmount"))
                                .build());
                    });
                    return list;
                }).orElse(new ArrayList<>());
    }


    /**
     * 兑换询价
     * @param req
     * @return
     */
    public CommonSwapResp commonSwap(CommonSwapReq req) {
        String pathCommonSwapUrl = swapApplicationUtils.getPathCommonSwapUrl();
//        String pathCommonSwapUrl = "https://api.paths.finance/api/commonSwap";

        JSONObject params = JSON.parseObject(JSON.toJSONString(req));
        log.info("PathClient.commonSwap request url is {}, params is {}", pathCommonSwapUrl, params.toJSONString());
        String resp = HttpUtil.post(pathCommonSwapUrl, params, 30000);
        log.info("PathClient.commonSwap response is {}, params is {}", resp, params.toJSONString());

        return Optional.ofNullable(resp)
                .filter(JSONUtil::isJson)
                .map(JSON::parseObject)
                .map(x -> x.getJSONObject("data"))
                .map(x -> x.getJSONObject("txData"))
                .map(x ->{

                    CommonSwapResp commonSwapResp = CommonSwapResp.builder()
                            .orderId(x.getString("orderId"))
                            .from(x.getString("from"))
                            .to(x.getString("to"))
                            .value(x.getString("value"))
                            .gas(x.getString("gas"))
                            .gasPrice(x.getString("gasPrice"))
                            .data(x.getString("data"))
                            .build();
                    if(!ObjectUtil.isEmpty(x.getJSONObject("transferData"))){
                        commonSwapResp.setTransferData(CommonSwapResp.TransferData.builder()
                                .fromAddress(x.getJSONObject("transferData").getString("fromAddress"))
                                .fromTokenAddress(x.getJSONObject("transferData").getString("fromTokenAddress"))
                                .fromTokenAmount(x.getJSONObject("transferData").getString("fromTokenAmount"))
                                .fromChainId(x.getJSONObject("transferData").getLong("fromChainId"))
                                .toChainId(x.getJSONObject("transferData").getLong("toChainId"))
                                .timestamp(x.getJSONObject("transferData").getLong("timestamp"))
                                .build());
                    }
                    return commonSwapResp;
                }).orElse(CommonSwapResp.builder().build());
    }

}
