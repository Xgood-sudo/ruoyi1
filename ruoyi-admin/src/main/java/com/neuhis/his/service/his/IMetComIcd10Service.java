package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetComIcd10;

public interface IMetComIcd10Service {

    int insert(MetComIcd10 record);

    int insertSelective(MetComIcd10 record);

    int deleteByPrimaryKey(String sequenceNo);

    MetComIcd10 selectByPrimaryKey(String sequenceNo);

    int updateByPrimaryKeySelective(MetComIcd10 record);

    int updateByPrimaryKey(MetComIcd10 record);
}

