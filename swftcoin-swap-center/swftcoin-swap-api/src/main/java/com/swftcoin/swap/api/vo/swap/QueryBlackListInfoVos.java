package com.swftcoin.swap.api.vo.swap;

import java.util.List;

public class QueryBlackListInfoVos {
    private List<QueryBlackListInfoVo> blackListInfo;
    private String pageNum;
    private String total;

    public List<QueryBlackListInfoVo> getBlackListInfo() {
        return blackListInfo;
    }

    public void setBlackListInfo(List<QueryBlackListInfoVo> blackListInfo) {
        this.blackListInfo = blackListInfo;
    }

    public String getPageNum() {
        return pageNum;
    }

    public void setPageNum(String pageNum) {
        this.pageNum = pageNum;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "QueryBlackListInfoVos{" +
                "blackListInfo=" + blackListInfo +
                ", pageNum='" + pageNum + '\'' +
                ", total='" + total + '\'' +
                '}';
    }
}
