package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.MetIpmOrder;
import com.neuhis.his.mapper.his.MetIpmOrderMapper;
import com.neuhis.his.service.his.IMetIpmOrderService;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetIpmOrderServiceImpl implements IMetIpmOrderService {

    @Resource
    private MetIpmOrderMapper metIpmOrderMapper;

    @Override
    public int deleteByPrimaryKey(String moOrder) {
        return metIpmOrderMapper.deleteByPrimaryKey(moOrder);
    }

    @Override
    public int insert(MetIpmOrder record) {
        return metIpmOrderMapper.insert(record);
    }

    @Override
    public int insertSelective(MetIpmOrder record) {
        return metIpmOrderMapper.insertSelective(record);
    }

    @Override
    public MetIpmOrder selectByPrimaryKey(String moOrder) {
        return metIpmOrderMapper.selectByPrimaryKey(moOrder);
    }

    @Override
    public MetIpmOrder selectByPrimaryKeyCache(String moOrder) {
        MetIpmOrder model = RedisUtils.get(GlobalConstants.REDIS_METIPMORDER + moOrder, MetIpmOrder.class);
        try {
            if (model == null) {
                model = metIpmOrderMapper.selectByPrimaryKey(moOrder);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_METIPMORDER + moOrder, model, 60L * 60 * 24 * 3);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(MetIpmOrder record) {
        return metIpmOrderMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetIpmOrder record) {
        return metIpmOrderMapper.updateByPrimaryKey(record);
    }

}

