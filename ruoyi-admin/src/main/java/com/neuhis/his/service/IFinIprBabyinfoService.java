package com.neuhis.his.service;

import com.neuhis.his.domain.entity.FinIprBabyinfo;
public interface IFinIprBabyinfoService {

    int deleteByPrimaryKey(String inpatientNo,Integer happenNo);

    int insert(FinIprBabyinfo record);

    int insertSelective(FinIprBabyinfo record);

    FinIprBabyinfo selectByPrimaryKey(String inpatientNo,Integer happenNo);

    int updateByPrimaryKeySelective(FinIprBabyinfo record);

    int updateByPrimaryKey(FinIprBabyinfo record);

}
