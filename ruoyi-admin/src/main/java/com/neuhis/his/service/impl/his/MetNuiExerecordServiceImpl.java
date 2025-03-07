package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.MetNuiExerecord;
import com.neuhis.his.mapper.his.MetNuiExerecordMapper;
import com.neuhis.his.service.his.IMetNuiExerecordService;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetNuiExerecordServiceImpl implements IMetNuiExerecordService {

    @Autowired
    private MetNuiExerecordMapper metNuiExerecordMapper;

    @Override
    public int insert(MetNuiExerecord record) {
        return metNuiExerecordMapper.insert(record);
    }

    @Override
    public int insertSelective(MetNuiExerecord record) {
        return metNuiExerecordMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String execSqn) {
        return metNuiExerecordMapper.deleteByPrimaryKey(execSqn);
    }

    @Override
    public MetNuiExerecord selectByPrimaryKey(String execSqn) {
        return metNuiExerecordMapper.selectByPrimaryKey(execSqn);
    }

    @Override
    public int updateByPrimaryKeySelective(MetNuiExerecord record) {
        return metNuiExerecordMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetNuiExerecord record) {
        return metNuiExerecordMapper.updateByPrimaryKey(record);
    }

    @Override
    public MetNuiExerecord selectByExeTypeAndBarcode(String barCode, String exeType) {
        return metNuiExerecordMapper.selectByExeTypeAndBarcode(barCode,exeType);
    }
}

