package com.swftcoin.db.dao.officialNotice;

import java.util.Date;

public class OfficialNoticePO {
    private Integer id;

    private String language;

    private String title;

    private String ebShorttitle;

    private String ebMetatitle;

    private String keywords;

    private String description;

    private String thumb;

    private String tpl;

    private String ebUrl;

    private String filename;

    private Integer click;

    private Date updateTime;

    private Date createTime;

    private Byte status;

    private String ebStyle;

    private Byte sort;

    private String body;

    private String isPush;

    private String ext;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language == null ? null : language.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    public String getEbShorttitle() {
        return ebShorttitle;
    }

    public void setEbShorttitle(String ebShorttitle) {
        this.ebShorttitle = ebShorttitle == null ? null : ebShorttitle.trim();
    }

    public String getEbMetatitle() {
        return ebMetatitle;
    }

    public void setEbMetatitle(String ebMetatitle) {
        this.ebMetatitle = ebMetatitle == null ? null : ebMetatitle.trim();
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords == null ? null : keywords.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    public String getThumb() {
        return thumb;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb == null ? null : thumb.trim();
    }

    public String getTpl() {
        return tpl;
    }

    public void setTpl(String tpl) {
        this.tpl = tpl == null ? null : tpl.trim();
    }

    public String getEbUrl() {
        return ebUrl;
    }

    public void setEbUrl(String ebUrl) {
        this.ebUrl = ebUrl == null ? null : ebUrl.trim();
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename == null ? null : filename.trim();
    }

    public Integer getClick() {
        return click;
    }

    public void setClick(Integer click) {
        this.click = click;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public String getEbStyle() {
        return ebStyle;
    }

    public void setEbStyle(String ebStyle) {
        this.ebStyle = ebStyle == null ? null : ebStyle.trim();
    }

    public Byte getSort() {
        return sort;
    }

    public void setSort(Byte sort) {
        this.sort = sort;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body == null ? null : body.trim();
    }

    public String getIsPush() {
        return isPush;
    }

    public void setIsPush(String isPush) {
        this.isPush = isPush == null ? null : isPush.trim();
    }

    public String getExt() {
        return ext;
    }

    public void setExt(String ext) {
        this.ext = ext == null ? null : ext.trim();
    }
}