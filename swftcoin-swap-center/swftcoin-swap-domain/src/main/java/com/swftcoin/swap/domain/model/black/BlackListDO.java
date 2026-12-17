package com.swftcoin.swap.domain.model.black;

import lombok.Data;

import java.util.List;


/**
 * 黑名单实体
 */
@Data
public class BlackListDO {
    private List<BlackDo> blackDoList;

    public BlackListDO(List<BlackDo> blackDoList) {
        this.blackDoList = blackDoList;
    }

    public BlackListDO() {
    }
}
