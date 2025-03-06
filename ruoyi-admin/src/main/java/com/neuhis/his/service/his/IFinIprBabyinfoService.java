package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinIprBabyinfo;
public interface IFinIprBabyinfoService {

    int deleteByPrimaryKey(String inpatientNo,Integer happenNo);

    int insert(FinIprBabyinfo record);

    int insertSelective(FinIprBabyinfo record);

    FinIprBabyinfo selectByPrimaryKey(String inpatientNo,Integer happenNo);

    int updateByPrimaryKeySelective(FinIprBabyinfo record);

    int updateByPrimaryKey(FinIprBabyinfo record);

}
