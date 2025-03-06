package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetMrsBase;
public interface IMetMrsBaseService {


    int deleteByPrimaryKey(String inpatientNo);

    int insert(MetMrsBase record);

    int insertSelective(MetMrsBase record);

    MetMrsBase selectByPrimaryKey(String inpatientNo);

    int updateByPrimaryKeySelective(MetMrsBase record);

    int updateByPrimaryKey(MetMrsBase record);

}
