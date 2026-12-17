package com.swftcoin.swap.domain.model.nft;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.path.GetBaseInfoReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Max;

@Data
public class NftBaseInfoDO {

    private Integer page = 1;

    private Integer pageSize = 10;

    private NftTypeEmun sourceType;

    private String keywords;

    public NftBaseInfoDO(GetBaseInfoReq req) {
        this.setPageSize(req.getPageSize());
        this.setPage(req.getPage());
        this.setSourceType(NftTypeEmun.getEnumByMsg(req.getType()));
        this.setKeywords(req.getKeywords());
    }




}
