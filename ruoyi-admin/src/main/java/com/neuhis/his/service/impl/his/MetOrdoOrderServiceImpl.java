package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.mapper.his.MetOrdoOrderMapper;
import com.neuhis.his.domain.entity.his.MetOrdoOrder;
import com.neuhis.his.service.his.IMetOrdoOrderService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class MetOrdoOrderServiceImpl implements IMetOrdoOrderService {

    @Resource
    private MetOrdoOrderMapper metOrdoOrderMapper;

    @Override
    public int deleteByPrimaryKey(String moOrder) {
        return metOrdoOrderMapper.deleteByPrimaryKey(moOrder);
    }

    @Override
    public int insert(MetOrdoOrder record) {
        return metOrdoOrderMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOrdoOrder record) {
        return metOrdoOrderMapper.insertSelective(record);
    }

    @Override
    public MetOrdoOrder selectByPrimaryKey(String moOrder) {
        if(StringUtils.isBlank(moOrder)) return null;
        return metOrdoOrderMapper.selectByPrimaryKey(moOrder);
    }

    @Override
    public MetOrdoOrder selectByPrimaryKeyCache(String moOrder) {
        if(StringUtils.isBlank(moOrder)) return null;
        MetOrdoOrder model = RedisUtils.get(GlobalConstants.REDIS_METORDOORDER + moOrder, MetOrdoOrder.class);
        try {
            if (model == null) {
                model = metOrdoOrderMapper.selectByPrimaryKey(moOrder);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_METORDOORDER + moOrder, model, 60L * 60 * 24 * 3);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(MetOrdoOrder record) {
        return metOrdoOrderMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOrdoOrder record) {
        return metOrdoOrderMapper.updateByPrimaryKey(record);
    }

}
