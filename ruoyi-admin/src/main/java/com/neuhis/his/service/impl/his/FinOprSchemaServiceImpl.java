package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.FinOprSchema;
import com.neuhis.his.mapper.his.FinOprSchemaMapper;
import com.neuhis.his.service.his.IFinOprSchemaService;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class FinOprSchemaServiceImpl implements IFinOprSchemaService {

    @Autowired
    private FinOprSchemaMapper finOprSchemaMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return finOprSchemaMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(FinOprSchema record) {
        return finOprSchemaMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOprSchema record) {
        return finOprSchemaMapper.insertSelective(record);
    }

    @Override
    public FinOprSchema selectByPrimaryKey(String id) {
        return finOprSchemaMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(FinOprSchema record) {
        return finOprSchemaMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinOprSchema record) {
        return finOprSchemaMapper.updateByPrimaryKey(record);
    }

}
