package com.swftcoin.swap.domain.repository;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderExtPO;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderMapper;
import com.swftcoin.db.dao.scatterOrder.ScatterOrderPO;
import com.swftcoin.swap.api.vo.PageInfo;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import com.swftcoin.swap.domain.model.order.ScatterOrderListDO;
import com.swftcoin.swap.domain.translator.ScatterOrderTranslator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Component
public class ScatterOrderRepository {

    @Autowired
    private ScatterOrderTranslator scatterOrderTranslator;

    @Autowired
    private ScatterOrderMapper scatterOrderMapper;


    /**
     * 分页查询所有订单
     * @param scatterOrderDO
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PageInfo<ScatterOrderListDO> findTradePage(ScatterOrderDO scatterOrderDO, Integer pageNum, Integer pageSize) {

        ScatterOrderExtPO scatterOrderExtPO = scatterOrderTranslator.translator2PO(scatterOrderDO);
        PageHelper.startPage(pageNum,pageSize );
        //查询所有订单用需要用户名即可
        scatterOrderExtPO.setEquipmentNo(null);
        scatterOrderExtPO.setIp(null);
        //设置格式
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //获取当前时间
        Date date = new Date();
        //创建实例
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MONTH, -6);//当前时间减去一个月，即一个月前的时间
        scatterOrderExtPO.setEndDate(simpleDateFormat.format(calendar.getTime()));
        scatterOrderExtPO.setNowDate(simpleDateFormat.format(date));
        Page<ScatterOrderPO> scatterOrderPOList = scatterOrderMapper.selectByParamsPage(scatterOrderExtPO);
        return scatterOrderTranslator.translator2PageDO(scatterOrderPOList);
    }

    /**
     * 保存
     * @param scatterOrderDO
     */
    public void save(ScatterOrderDO scatterOrderDO) {
        ScatterOrderExtPO scatterOrderExtPO = scatterOrderTranslator.translator2PO(scatterOrderDO);
        scatterOrderMapper.insertSelective(scatterOrderExtPO);
    }

    public void saveBatch(List<ScatterOrderDO> scatterOrderDOList) {
        List<ScatterOrderExtPO> scatterOrderExtPOList = scatterOrderTranslator.translator2PO(scatterOrderDOList);
        scatterOrderMapper.insertBatch(scatterOrderExtPOList);

    }

    public ScatterOrderListDO find(ScatterOrderDO scatterOrderDO) {
        ScatterOrderExtPO scatterOrderExtPO = scatterOrderTranslator.translator2PO(scatterOrderDO);
        //查询所有订单用需要用户名即可
        scatterOrderExtPO.setEquipmentNo(null);
        scatterOrderExtPO.setIp(null);
        List<ScatterOrderPO> scatterOrderPOList = scatterOrderMapper.selectByParams(scatterOrderExtPO);
        return scatterOrderTranslator.translator2DO(scatterOrderPOList);

    }
}
