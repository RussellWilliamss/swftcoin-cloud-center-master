package com.swftcoin.swap.domain.model.nft;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.path.GetListReq;
import lombok.Data;

@Data
public class NftListDO {

    private Integer page = 1;

    private Integer pageSize = 10;

    private NftTypeEmun sourceType;

    private String keyId;

    private String keywords;

    private String priceOrder;

    private String buyNow;

    private String chain;


    public NftListDO(GetListReq req) {
        this.setPage(req.getPage());
        this.setPageSize(req.getPageSize());
        this.setSourceType(NftTypeEmun.getEnumByMsg(req.getType()));
        this.setKeyId(req.getKeyId());
        this.setPriceOrder(req.getPriceOrder());
        this.setBuyNow(req.getBuyNow());
        this.setChain(req.getChain());
        this.setKeywords(req.getKeywords());
    }





}
