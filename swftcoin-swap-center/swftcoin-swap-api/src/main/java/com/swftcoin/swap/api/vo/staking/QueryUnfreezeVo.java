package com.swftcoin.swap.api.vo.staking;

public class QueryUnfreezeVo {
    private String address;
    private String energyCount;
    private String bandwidthCount;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEnergyCount() {
        return energyCount;
    }

    public void setEnergyCount(String energyCount) {
        this.energyCount = energyCount;
    }

    public String getBandwidthCount() {
        return bandwidthCount;
    }

    public void setBandwidthCount(String bandwidthCount) {
        this.bandwidthCount = bandwidthCount;
    }
}
