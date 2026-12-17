package com.swftcoin.swap.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.blacklist.BlacklistMapper;
import com.swftcoin.db.dao.blacklist.BlacklistPO;
import com.swftcoin.swap.infrastructure.utils.BlacklistUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.starter.SwftcoinSwapStarterApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
public class ManWuTest {

    private String url = "https://aml.slowmist.com/api/query";
    private String key = "8323556d44c567991139c3f8863ba0f36ce988546882d957f047da8f577b426e";


    @Autowired
    private BlacklistMapper blacklistMapper;

    @Autowired
    private ManagerUtils managerUtils;

//    @Test
    public void test() throws Exception {
        JSONObject paramMap = new JSONObject();
//        paramMap.put("coin", "ETH");
        paramMap.put("start", "2023-12-29");
        String result = HttpRequest.get(url)
                .header("Authorization-Key", "8323556d44c567991139c3f8863ba0f36ce988546882d957f047da8f577b426e")//头信息，多个头信息多次调用此方法即可
                .form(paramMap)//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();

        Optional.ofNullable(result)
                .map(JSONObject::parseObject)
                .filter(x -> !ObjectUtil.isEmpty(x))
                .map(x -> x.getJSONArray("data"))
                .filter(x -> !CollectionUtils.isEmpty(x))
                .ifPresent(x ->{
//                    System.out.println(x.toJSONString());
                    x.forEach(item -> {
                        JSONObject jsonObject = JSONObject.parseObject(item.toString());
                        String address = jsonObject.getString("address");
                        String addTime = jsonObject.getString("addTime");
                        JSONArray tag = jsonObject.getJSONArray("tag");
                        if(!ObjectUtil.isEmpty(address)){
                            BlacklistPO entity = new BlacklistPO();
                            entity.setContent(address);
                            List<BlacklistPO> blacklistPOS = blacklistMapper.selectByParams(entity);
                            if(!CollectionUtils.isEmpty(blacklistPOS)){
                                return;
                            }


                            BlacklistPO record = new BlacklistPO();
                            record.setContent(address);
                            record.setType("address");
                            if(!ObjectUtil.isEmpty(addTime)){
                                record.setAddTime(DateUtil.parse(addTime));
                            }
                            if(!CollectionUtils.isEmpty(tag)){
                                record.setTag(tag.toJSONString());
                            }
                            record.setDetail("集成漫雾黑名单");
                            record.setAddType("BLACK-SlowMist");
                            record.setIsIntercept("Y");
                            record.setCreateTime(new Date());
                            record.setUpdateTime(new Date());
                            blacklistMapper.insertSelective(record);
                        }
                        System.out.println(jsonObject);
                    });
                });
        System.out.println();
    }



    @Test
    public void test2() throws Exception {

        String s = SecureUtil.md5("0x04EcC5ba3258840725FD808BE0fAE3430B8346F2".toLowerCase(Locale.ROOT) + "SlowMist");
        System.out.println(s);

//        boolean b = BlacklistUtils.checkAddr("0x0f85F56B4b89D66e18656337f0E7c98499348302", managerUtils);
//        System.out.println(b);
    }
}
