package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetComIcd10;

public interface MetComIcd10Mapper {
    int deleteByPrimaryKey(String sequenceNo);

    int insert(MetComIcd10 record);

    int insertSelective(MetComIcd10 record);

    MetComIcd10 selectByPrimaryKey(String sequenceNo);

    int updateByPrimaryKeySelective(MetComIcd10 record);

    int updateByPrimaryKey(MetComIcd10 record);
}