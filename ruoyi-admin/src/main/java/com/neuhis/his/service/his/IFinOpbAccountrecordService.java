package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinOpbAccountrecord;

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
