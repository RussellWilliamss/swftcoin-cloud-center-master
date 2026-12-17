package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotEmpty;
import java.util.List;

public class ModifyTxIdListReq extends BaseReqModel {

    @ApiModelProperty(value = "订单号", required = true)
    @NotEmpty(message = "必填字段为空")
    private List<ModifyTxIdReq> modifyTxIdList;

    public List<ModifyTxIdReq> getModifyTxIdList() {
        return modifyTxIdList;
    }

    public void setModifyTxIdList(List<ModifyTxIdReq> modifyTxIdList) {
        this.modifyTxIdList = modifyTxIdList;
    }

    @Override
    public String toString() {
        return "ModifyTxIdListReq{" +
                "modifyTxIdList=" + modifyTxIdList +
                '}';
    }
}
