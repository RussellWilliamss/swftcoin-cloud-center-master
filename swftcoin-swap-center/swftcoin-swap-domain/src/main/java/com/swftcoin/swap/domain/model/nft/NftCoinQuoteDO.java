package com.swftcoin.swap.domain.model.nft;

import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import lombok.Data;

@Data
public class NftCoinQuoteDO {


    private String gaseFee;
    private String transactionFee;
    private String price;
    private String depositCoinCode;
    private String baseCoinCode;
    private String baseCoinCodePrice;


    public static NftCoinQuoteDO build(String userTokenGasAmt,
                                       String transactionFee,
                                       String price,
                                       String depositCoinCode,
                                       String baseCoinCode,
                                       String baseCoinCodePrice) {

        NftCoinQuoteDO nftCoinQuoteDO = new NftCoinQuoteDO();
        nftCoinQuoteDO.setGaseFee(userTokenGasAmt);
        nftCoinQuoteDO.setTransactionFee(transactionFee);
        nftCoinQuoteDO.setPrice(price);
        nftCoinQuoteDO.setDepositCoinCode(depositCoinCode);
        nftCoinQuoteDO.setBaseCoinCode(baseCoinCode);
        nftCoinQuoteDO.setBaseCoinCodePrice(baseCoinCodePrice);

        return nftCoinQuoteDO;
    }
}
