package com.swftcoin.swap.domain.translator;

import com.swftcoin.db.dao.blacklist.BlacklistPO;
import com.swftcoin.swap.domain.model.black.BlackDo;
import com.swftcoin.swap.domain.model.black.BlackListDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class BlackListTranslator {

    public BlacklistPO translator2PO(BlackDo blackDo){
        BlacklistPO blacklistPO = new BlacklistPO();
        blacklistPO.setId(blackDo.getId());
        blacklistPO.setCoinCode(blackDo.getCoinCode());
        blacklistPO.setContent(blackDo.getContent());
        blacklistPO.setAddType(blackDo.getAddType());
        blacklistPO.setAddTime(blackDo.getAddTime());
        blacklistPO.setDetail(blackDo.getDetail());
        blacklistPO.setTag(blackDo.getTag());
        blacklistPO.setIsIntercept(blackDo.getIsIntercept());
        blacklistPO.setCreateTime(blackDo.getCreateTime());
        blacklistPO.setUpdateTime(blackDo.getUpdateTime());
        return blacklistPO;
    }

    public BlackListDO translator2Do (List<BlacklistPO> list){
        List<BlackDo> blackDoList = new ArrayList<>();
        Optional.ofNullable(list)
                .ifPresent(coinListPOS -> coinListPOS.forEach(x -> {
                    BlackDo blackDo = new BlackDo();
                    blackDo.setId(x.getId());
                    blackDo.setCoinCode(x.getCoinCode());
                    blackDo.setContent(x.getContent());
                    blackDo.setAddTime(x.getAddTime());
                    blackDo.setAddType(x.getAddType());
                    blackDo.setTag(x.getTag());
                    blackDo.setDetail(x.getDetail());
                    blackDo.setIsIntercept(x.getIsIntercept());
                    blackDo.setCreateTime(x.getCreateTime());
                    blackDo.setUpdateTime(x.getUpdateTime());
                    blackDo.setType(x.getType());

                    blackDoList.add(blackDo);
                }));

        return new BlackListDO(blackDoList);
    }
}
