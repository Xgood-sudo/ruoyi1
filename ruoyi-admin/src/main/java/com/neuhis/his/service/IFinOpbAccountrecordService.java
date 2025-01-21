package com.neuhis.his.service;

import com.neuhis.his.domain.entity.ComPatientinfo;
import com.neuhis.his.domain.entity.FinOpbAccountrecord;

import java.util.List;

public interface IFinOpbAccountrecordService {


    int deleteByPrimaryKey(String sequenceNo);

    int insert(FinOpbAccountrecord record);

    int insertSelective(FinOpbAccountrecord record);

    FinOpbAccountrecord selectByPrimaryKey(String sequenceNo);

    int updateByPrimaryKeySelective(FinOpbAccountrecord record);

    int updateByPrimaryKey(FinOpbAccountrecord record);

    public List<FinOpbAccountrecord> selectList(FinOpbAccountrecord record);
}
