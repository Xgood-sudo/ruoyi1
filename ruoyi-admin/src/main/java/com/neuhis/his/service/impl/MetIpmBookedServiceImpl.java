package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.MetIpmBookedMapper;
import com.neuhis.his.domain.entity.MetIpmBooked;
import com.neuhis.his.service.IMetIpmBookedService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class MetIpmBookedServiceImpl implements IMetIpmBookedService {

    @Autowired
    private MetIpmBookedMapper metIpmBookedMapper;

    @Override
    public int insert(MetIpmBooked record) {
        return metIpmBookedMapper.insert(record);
    }

    @Override
    public int insertSelective(MetIpmBooked record) {
        return metIpmBookedMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String bookedSqn) {
        return metIpmBookedMapper.deleteByPrimaryKey(bookedSqn);
    }

    @Override
    public MetIpmBooked selectByPrimaryKey(String bookedSqn) {
        return metIpmBookedMapper.selectByPrimaryKey(bookedSqn);
    }

    @Override
    public int updateByPrimaryKeySelective(MetIpmBooked record) {
        return metIpmBookedMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetIpmBooked record) {
        return metIpmBookedMapper.updateByPrimaryKey(record);
    }
}

