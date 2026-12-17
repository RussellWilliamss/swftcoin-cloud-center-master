package com.swftcoin.swap.api.vo.staking;

import java.io.Serializable;
import java.util.List;

public class ProjectListVos implements Serializable {
    private String totalLockPosition;
    private String totalRevenue;
    private List<ProjectListVo> projectList;

    public String getTotalLockPosition() {
        return totalLockPosition;
    }

    public void setTotalLockPosition(String totalLockPosition) {
        this.totalLockPosition = totalLockPosition;
    }

    public String getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(String totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public List<ProjectListVo> getProjectList() {
        return projectList;
    }

    public void setProjectList(List<ProjectListVo> projectList) {
        this.projectList = projectList;
    }
}
