/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.model.ndau;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * @ClassName:EosBlockCountModel
 * @Description:
 * @author: Boris
 */
public class NdauBlockCountModel extends BaseChainModel {

    public NdauBlockCountModel(String serialNo, String timeStamp, String channelNo, String sign) {
        super(serialNo, timeStamp, channelNo, sign);
    }

    public NdauBlockCountModel(BaseChainModel model) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
    }

    public NdauBlockCountModel() {
        super();
    }
}
