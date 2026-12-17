package com.swftcoin.swap.api.vo.nft;

public class SwapVO {

    private String callData;

    public static SwapVO build() {
        return null;
    }

    @Override
    public String toString() {
        return "SwapVO{" +
                "callData='" + callData + '\'' +
                '}';
    }

    public String getCallData() {
        return callData;
    }

    public void setCallData(String callData) {
        this.callData = callData;
    }
}
