package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.FinIprInmaininfo;

import java.util.Date;

public interface IFinIprInmaininfoService {

    public Date getSysDateTime();

    int deleteByPrimaryKey(String inpatientNo);

    int insert(FinIprInmaininfo record);

    int insertSelective(FinIprInmaininfo record);

    FinIprInmaininfo selectByPrimaryKey(String inpatientNo);

    FinIprInmaininfo selectByPrimaryKeyCache(String inpatientNo);

    int updateByPrimaryKeySelective(FinIprInmaininfo record);

    int updateByPrimaryKey(FinIprInmaininfo record);

    int updateCostByPrimaryKey(FinIprInmaininfo record);
}
