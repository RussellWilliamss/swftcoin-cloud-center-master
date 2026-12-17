package com.swftcoin.swap.infrastructure.client.path;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.api.request.nft.OrderDataNewReq;
import com.swftcoin.swap.api.vo.nft.OrderDataNewVO;
import com.swftcoin.swap.common.base.BaseResponse;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.infrastructure.client.path.resp.BlurPreInfoResp;
import com.swftcoin.swap.infrastructure.client.path.resp.GemPreInfoResp;
import com.swftcoin.swap.infrastructure.client.path.resp.OrderDetailResp;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.Optional;

@Component
@Slf4j
public class NftClient {
    @Autowired
    private SwapApplicationUtils swapApplicationUtils;



    /**
     * 集合列表
     * @param slug
     * @return
     */
    public JSONArray orderDataNew(String slug) {

        JSONObject params = new JSONObject();
        params.put("slug", slug);
        JSONArray data = Optional.ofNullable( HttpUtil.post(swapApplicationUtils.getPathUrl()+"/api/v2/blur/orderDataNew", params.toJSONString()))
                .map(JSONObject::parseObject)
                .filter(x -> x.getString("resCode").equals("100"))
                .filter(x -> x.getString("resMsg").equals("Success"))
                .map(x -> x.getJSONArray("data"))
                .orElse(null);


        return data;
    }


    /**
     * 某个集合下的nft列表
     * @param limit
     * @return
     */
    public JSONArray getCollection(String limit) {

        JSONObject params = new JSONObject();
        params.put("limit", limit);
        JSONArray data = Optional.ofNullable( HttpUtil.get(swapApplicationUtils.getPathUrl()+"/api/v2/gem/getCollection", params))
                .map(JSONObject::parseObject)
                .filter(x -> x.getString("resCode").equals("100"))
                .filter(x -> x.getString("resMsg").equals("Success"))
                .map(x -> x.getJSONArray("data"))
                .orElse(null);
        return data;
    }


    /**
     *  nft询价
     * @param contractAddress
     * @param tokenId
     * @return
     */
    public OrderDetailResp orderDetail(String contractAddress, String tokenId) {
        JSONObject params = new JSONObject();
        params.put("contractAddress", contractAddress);
        params.put("tokenId", tokenId);

        String result = HttpUtil.post(swapApplicationUtils.getPathUrl() + "/api/v2/blur/orderDetail", params.toJSONString());
        OrderDetailResp data = Optional.ofNullable(result)
                .map(JSONObject::parseObject)
                .filter(x -> x.getString("resCode").equals("100"))
                .filter(x -> x.getString("resMsg").equals("Success"))
                .filter(x -> !ObjectUtil.isEmpty(x.getJSONObject("data")))
                .map(x -> x.getJSONObject("data"))
                .map(x-> {
                    OrderDetailResp resp = new OrderDetailResp();
                    resp.setMarket(x.getString("market"));
                    resp.setAddress(x.getString("address"));
                    resp.setTokenId(x.getString("tokenId"));
                    resp.setAmount(x.getInteger("amount"));
                    //只支持eth
                    if(!x.getString("standard").equals("ERC721")){
                        return null;
                    }
                    OrderDetailResp.PriceInfo priceInfo = OrderDetailResp.buildPriceInfo(x.getJSONObject("priceInfo"));
                    if(ObjectUtil.isEmpty(priceInfo)){
                        return null;
                    }
                    resp.setPriceInfo(priceInfo);
                    resp.setBaseCoinCode(Constants.COIN_CODE_ETH);
                    return resp;
                })
                .orElse(null);

        return data;
    }

    public BlurPreInfoResp blurPreInfo() {

        JSONObject params = new JSONObject();
        params.put("walletAddress", "0x647a5c87f536a3620e7c5bce93d70e65d15ca15d");

        String result = HttpUtil.post(swapApplicationUtils.getPathUrl() + "/api/v2/blur/preInfo", params.toJSONString());
        BlurPreInfoResp data = Optional.ofNullable(result)
                .map(JSONObject::parseObject)
                .filter(x -> x.getString("resCode").equals("100"))
                .filter(x -> x.getString("resMsg").equals("Success"))
                .filter(x -> !ObjectUtil.isEmpty(x.getJSONObject("data")))
                .map(x -> x.getJSONObject("data"))
                .map(x-> {
                    BlurPreInfoResp resp = new BlurPreInfoResp();
                    resp.setMessage(x.getString("message"));
                    resp.setWalletAddress(x.getString("walletAddress"));
                    resp.setExpiresOn(x.getString("expiresOn"));
                    resp.setHmac(x.getString("hmac"));
                    return resp;
                })
                .orElse(null);

        return data;
    }

    public GemPreInfoResp gemPreInfo() {
        JSONObject params = new JSONObject();
        params.put("walletAddress", "0x647a5c87f536a3620e7c5bce93d70e65d15ca15d");

        String result = HttpUtil.post(swapApplicationUtils.getPathUrl() + "/api/v2/gem/preInfo", params.toJSONString());
        GemPreInfoResp data = Optional.ofNullable(result)
                .map(JSONObject::parseObject)
                .filter(x -> x.getString("resCode").equals("100"))
                .filter(x -> x.getString("resMsg").equals("Success"))
                .filter(x -> !ObjectUtil.isEmpty(x.getJSONObject("data")))
                .map(x -> x.getJSONObject("data"))
                .map(x-> {
                    GemPreInfoResp resp = new GemPreInfoResp();
                    resp.setMessage(x.getString("message"));
                    return resp;
                })
                .orElse(null);

        return data;
    }
}
