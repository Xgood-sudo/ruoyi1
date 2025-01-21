package com.neuhis.his.mapper;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.ComPatientinfo;
import com.neuhis.his.domain.entity.MetMrsBase;

import java.util.List;

public interface MetMrsBaseMapper {

    int deleteByPrimaryKey(String inpatientNo);

    int insert(MetMrsBase record);

    int insertSelective(MetMrsBase record);

    MetMrsBase selectByPrimaryKey(String inpatientNo);

    int updateByPrimaryKeySelective(MetMrsBase record);

    int updateByPrimaryKey(MetMrsBase record);

    List<MetMrsBase> selectList(MetMrsBase record);
}