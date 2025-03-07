package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.MetOrdeApplyType;
import com.neuhis.his.mapper.his.MetOrdeApplyTypeMapper;
import com.neuhis.his.service.his.IMetOrdeApplyTypeService;

import java.util.List;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetOrdeApplyTypeServiceImpl implements IMetOrdeApplyTypeService {

    @Autowired
    private MetOrdeApplyTypeMapper metOrdeApplyTypeMapper;

    @Override
    public int deleteByPrimaryKey(String applyTypeId) {
        return metOrdeApplyTypeMapper.deleteByPrimaryKey(applyTypeId);
    }

    @Override
    public int insert(MetOrdeApplyType record) {
        return metOrdeApplyTypeMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOrdeApplyType record) {
        return metOrdeApplyTypeMapper.insertSelective(record);
    }

    @Override
    public MetOrdeApplyType selectByPrimaryKey(String applyTypeId) {
        return metOrdeApplyTypeMapper.selectByPrimaryKey(applyTypeId);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOrdeApplyType record) {
        return metOrdeApplyTypeMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOrdeApplyType record) {
        return metOrdeApplyTypeMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetOrdeApplyType> selectList(MetOrdeApplyType record){
        return metOrdeApplyTypeMapper.selectList(record);
    }
}
