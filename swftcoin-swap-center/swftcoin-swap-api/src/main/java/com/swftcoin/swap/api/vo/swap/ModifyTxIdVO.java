package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;
import java.util.List;

public class ModifyTxIdVO implements Serializable {

    private Integer successNum;

    private List<String> failIds;

    public ModifyTxIdVO() {
    }

    public ModifyTxIdVO(Integer successNum, List<String> failIds) {
        this.successNum = successNum;
        this.failIds = failIds;
    }

    public Integer getSuccessNum() {
        return successNum;
    }

    public void setSuccessNum(Integer successNum) {
        this.successNum = successNum;
    }

    public List<String> getFailIds() {
        return failIds;
    }

    public void setFailIds(List<String> failIds) {
        this.failIds = failIds;
    }
}
