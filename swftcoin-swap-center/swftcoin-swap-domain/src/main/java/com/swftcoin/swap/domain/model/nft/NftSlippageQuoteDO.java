package com.swftcoin.swap.domain.model.nft;

import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import lombok.Data;

@Data
public class NftSlippageQuoteDO {


    private String slippage;

    //滑点上浮的数量
    private String slippageAmt;

    private String amt;

    private String originalAmt;

    private String baseCoinCode;

    private String baseCoinCodePrice;


    public static NftSlippageQuoteDO build(String userTokenAmt,
                                           String slippage,
                                           String originalAmt,
                                           String baseCoinCode,
                                           String baseAmt) {

        NftSlippageQuoteDO nftSlippageQuoteDO = new NftSlippageQuoteDO();
        nftSlippageQuoteDO.setSlippage(slippage);
        nftSlippageQuoteDO.setSlippageAmt(NumberValidationUtils.subtract(userTokenAmt, originalAmt, Constants.NUMBER_6));
        nftSlippageQuoteDO.setAmt(userTokenAmt);
        nftSlippageQuoteDO.setOriginalAmt(originalAmt);
        nftSlippageQuoteDO.setBaseCoinCode(baseCoinCode);
        nftSlippageQuoteDO.setBaseCoinCodePrice(baseAmt);
        return nftSlippageQuoteDO;
    }
}
