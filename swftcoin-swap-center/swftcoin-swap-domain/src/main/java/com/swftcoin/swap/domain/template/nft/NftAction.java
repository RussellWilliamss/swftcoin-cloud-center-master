package com.swftcoin.swap.domain.template.nft;

import com.swftcoin.swap.api.vo.path.GetBaseInfoVO;
import com.swftcoin.swap.api.vo.path.GetListVO;
import com.swftcoin.swap.domain.model.nft.NftBaseInfoDO;
import com.swftcoin.swap.domain.model.nft.NftListDO;

public interface NftAction {

    /**
     * 查询基本信息
     * @return
     */
    GetBaseInfoVO getBaseInfo(NftBaseInfoDO nftBaseInfoDO);


    /**
     * 查询列表
     * @return
     */
    GetListVO getList(NftListDO nftListDO);

}
