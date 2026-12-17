package com.swftcoin.db.dao.pettyBaseWallet;

import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import lombok.Data;

@Data
public class PettyBaseWalletExtPO extends BaseWalletPO {
    private String orderBy = "id asc";

    private String coinCodeLike;

    private String minCreateTime;

    private String maxCreateTime;
}
