package com.swftcoin.swap.api.vo.staking;

import java.io.Serializable;
import java.util.List;

public class PositionListVos implements Serializable {
    private String totalLockPosition;
    private String totalUnreceivedRevenue;
    private List<PositionListVo> positionListVos;

    public String getTotalLockPosition() {
        return totalLockPosition;
    }

    public void setTotalLockPosition(String totalLockPosition) {
        this.totalLockPosition = totalLockPosition;
    }

    public String getTotalUnreceivedRevenue() {
        return totalUnreceivedRevenue;
    }

    public void setTotalUnreceivedRevenue(String totalUnreceivedRevenue) {
        this.totalUnreceivedRevenue = totalUnreceivedRevenue;
    }

    public List<PositionListVo> getPositionListVos() {
        return positionListVos;
    }

    public void setPositionListVos(List<PositionListVo> positionListVos) {
        this.positionListVos = positionListVos;
    }
}
