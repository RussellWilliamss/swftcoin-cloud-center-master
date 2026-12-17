package com.swftcoin.swap.api.vo.swap;

public class QueryBlackListInfoVo {

    private String content;
    private String type;
    private String addTime;
    private String isMd5;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAddTime() {
        return addTime;
    }

    public void setAddTime(String addTime) {
        this.addTime = addTime;
    }

    public String getIsMd5() {
        return isMd5;
    }

    public void setIsMd5(String isMd5) {
        this.isMd5 = isMd5;
    }
}
