package com.swftcoin.swap.api.vo.petty;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

public class PettyCoinOrderVos implements Serializable {

    private String totalCount;
    private List<PettyCoinOrderVo> pageContent;

    public String getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(String totalCount) {
        this.totalCount = totalCount;
    }

    public List<PettyCoinOrderVo> getPageContent() {
        return pageContent;
    }

    public void setPageContent(List<PettyCoinOrderVo> pageContent) {
        this.pageContent = pageContent;
    }
}
