package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.MetOrdiOrderMapper;
import com.neuhis.his.domain.entity.his.MetOrdiOrder;
import com.neuhis.his.service.his.IMetOrdiOrderService;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class MetOrdiOrderServiceImpl implements IMetOrdiOrderService {

    @Resource
    private MetOrdiOrderMapper metOrdiOrderMapper;

    @Override
    public int deleteByPrimaryKey(String moOrder) {
        return metOrdiOrderMapper.deleteByPrimaryKey(moOrder);
    }

    @Override
    public int insert(MetOrdiOrder record) {
        return metOrdiOrderMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOrdiOrder record) {
        return metOrdiOrderMapper.insertSelective(record);
    }

    @Override
    public MetOrdiOrder selectByPrimaryKey(String moOrder) {
        return metOrdiOrderMapper.selectByPrimaryKey(moOrder);
    }

    @Override
    public MetOrdiOrder selectByPrimaryKeyCache(String moOrder) {
        MetOrdiOrder model = RedisUtils.get(GlobalConstants.REDIS_METORDIORDER + moOrder, MetOrdiOrder.class);
        try {
            if (model == null) {
                model = metOrdiOrderMapper.selectByPrimaryKey(moOrder);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_METORDIORDER + moOrder, model, 60L * 60 * 24 * 3);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(MetOrdiOrder record) {
        return metOrdiOrderMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOrdiOrder record) {
        return metOrdiOrderMapper.updateByPrimaryKey(record);
    }

}
