package com.swftcoin.swap.infrastructure.client.path.resp;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import lombok.Data;

@Data
public class OrderDetailResp {

    private PriceInfo priceInfo;
    private String market;
    private String address;
    private String tokenId;
    private Integer amount;
    private String baseCoinCode;

    public static PriceInfo buildPriceInfo(JSONObject params) {
        PriceInfo priceInfo = new PriceInfo();
        priceInfo.setPrice(params.getString("price"));
        priceInfo.setAddress(params.getString("address"));
        priceInfo.setDecimals(params.getInteger("decimals"));

        //计算精度
        String divide = NumberValidationUtils.divide(priceInfo.getPrice(), NumberValidationUtils.pow(10, priceInfo.getDecimals()), Constants.SYS_DECIMAL_NUMBER_18);
        if(NumberValidationUtils.compare(divide, "0") <= 0){
            return null;
        }
        priceInfo.setConvertPrice(divide);
        return priceInfo;
    }

    @Data
    public static class PriceInfo {
        private String price;
        private String address;
        private Integer decimals;
        private String convertPrice;

    }
}
