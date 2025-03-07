package com.neuhis.his.service.impl.his;

import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.MetComIcd10;
import com.neuhis.his.mapper.his.MetComIcd10Mapper;
import com.neuhis.his.service.his.IMetComIcd10Service;

@Service
public class MetComIcd10ServiceImpl implements IMetComIcd10Service {

    @Autowired
    private MetComIcd10Mapper metComIcd10Mapper;

    @Override
    public int insert(MetComIcd10 record) {
        return metComIcd10Mapper.insert(record);
    }

    @Override
    public int insertSelective(MetComIcd10 record) {
        return metComIcd10Mapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String sequenceNo) {
        return metComIcd10Mapper.deleteByPrimaryKey(sequenceNo);
    }

    @Override
    public MetComIcd10 selectByPrimaryKey(String sequenceNo) {
        return metComIcd10Mapper.selectByPrimaryKey(sequenceNo);
    }

    @Override
    public int updateByPrimaryKeySelective(MetComIcd10 record) {
        return metComIcd10Mapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetComIcd10 record) {
        return metComIcd10Mapper.updateByPrimaryKey(record);
    }
}

