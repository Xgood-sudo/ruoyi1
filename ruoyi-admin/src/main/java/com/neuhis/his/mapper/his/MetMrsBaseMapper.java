package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetMrsBase;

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