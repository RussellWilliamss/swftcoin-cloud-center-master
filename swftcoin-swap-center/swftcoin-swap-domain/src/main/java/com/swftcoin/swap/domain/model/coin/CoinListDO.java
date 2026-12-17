package com.swftcoin.swap.domain.model.coin;

import com.swftcoin.swap.domain.model.coin.CoinDO;
import lombok.Data;

import java.util.List;

/**
 * 币种清单实体
 */
@Data
public class CoinListDO {


   private List<CoinDO> coinDOList;


   public CoinListDO(List<CoinDO> coinDOList) {
      this.coinDOList = coinDOList;
   }

   public CoinListDO() {
   }
}

