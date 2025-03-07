package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.service.his.IMetNuiCancelitemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.MetNuiCancelitemMapper;
import com.neuhis.his.domain.entity.his.MetNuiCancelitem;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetNuiCancelitemServiceImpl implements IMetNuiCancelitemService {

    @Autowired
    private MetNuiCancelitemMapper metNuiCancelitemMapper;

    @Override
    public int insert(MetNuiCancelitem record) {
        return metNuiCancelitemMapper.insert(record);
    }

    @Override
    public int insertSelective(MetNuiCancelitem record) {
        return metNuiCancelitemMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String applyNo) {
        return metNuiCancelitemMapper.deleteByPrimaryKey(applyNo);
    }

    @Override
    public MetNuiCancelitem selectByPrimaryKey(String applyNo) {
        return metNuiCancelitemMapper.selectByPrimaryKey(applyNo);
    }

    @Override
    public int updateByPrimaryKeySelective(MetNuiCancelitem record) {
        return metNuiCancelitemMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetNuiCancelitem record) {
        return metNuiCancelitemMapper.updateByPrimaryKey(record);
    }
}

