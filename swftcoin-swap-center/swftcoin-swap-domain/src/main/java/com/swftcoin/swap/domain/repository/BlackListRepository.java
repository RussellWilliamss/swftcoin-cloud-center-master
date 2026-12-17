package com.swftcoin.swap.domain.repository;

import com.swftcoin.db.dao.blacklist.BlacklistMapper;
import com.swftcoin.db.dao.blacklist.BlacklistPO;
import com.swftcoin.swap.domain.model.black.BlackDo;
import com.swftcoin.swap.domain.model.black.BlackListDO;
import com.swftcoin.swap.domain.translator.BlackListTranslator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BlackListRepository {

    @Autowired
    private BlacklistMapper blacklistMapper;

    @Autowired
    private BlackListTranslator blackListTranslator;


    public BlackListDO find(BlackDo blackDo) {
        List<BlacklistPO> list = new ArrayList<>();
        BlacklistPO blacklistPO = blackListTranslator.translator2PO(blackDo);
        list.add(blacklistPO);
        List<BlacklistPO> blacklistPOS = blacklistMapper.selectByLikeParams(list);
        return blackListTranslator.translator2Do(blacklistPOS);
    }
}
