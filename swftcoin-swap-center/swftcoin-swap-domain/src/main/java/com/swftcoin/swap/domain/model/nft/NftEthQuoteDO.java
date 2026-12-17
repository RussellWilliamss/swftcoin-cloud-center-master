package com.swftcoin.swap.domain.model.nft;

import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import lombok.Data;

@Data
public class NftEthQuoteDO {

    private String swapGasLimit;
    private String sendNftGasLimit;
    private String gaseFee;
    //主币兑换的手续费
    private String transactionFee;
    //nft原始价格
    private String originalPrice;
    private String baseCoinCode;
    //计算手续费,gas费后的价格
    private String price;


    public static NftEthQuoteDO build(String swapGasLimit,
                                      String sendNftGasLimit,
                                      String gaseFee,
                                      String baseCoinCode,
                                      String price,
                                      String transactionFee) {

        NftEthQuoteDO nftEthQuoteDO = new NftEthQuoteDO();
        nftEthQuoteDO.setSendNftGasLimit(swapGasLimit);
        nftEthQuoteDO.setSendNftGasLimit(sendNftGasLimit);

        nftEthQuoteDO.setGaseFee(gaseFee);
        nftEthQuoteDO.setBaseCoinCode(baseCoinCode);
        nftEthQuoteDO.setOriginalPrice(price);
        nftEthQuoteDO.setTransactionFee(transactionFee);
        nftEthQuoteDO.setPrice(NumberValidationUtils.add(Constants.SYS_DECIMAL_NUMBER_18, price, gaseFee, transactionFee));
        return nftEthQuoteDO;
    }
}
