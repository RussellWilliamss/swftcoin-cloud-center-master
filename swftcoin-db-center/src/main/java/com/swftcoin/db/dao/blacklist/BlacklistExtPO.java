package com.swftcoin.db.dao.blacklist;

import java.util.Date;
import java.util.List;

public class BlacklistExtPO extends BlacklistPO{
    public List<String> contentList;

    @Override
    public String toString() {
        return "BlacklistExtPO{" +
                "contentList=" + contentList +
                '}';
    }

    public List<String> getContentList() {
        return contentList;
    }

    public void setContentList(List<String> contentList) {
        this.contentList = contentList;
    }
}