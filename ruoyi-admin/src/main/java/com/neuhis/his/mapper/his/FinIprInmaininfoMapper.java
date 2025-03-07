package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinIprInmaininfo;import java.util.List;

public interface FinIprInmaininfoMapper {
    int deleteByPrimaryKey(String inpatientNo);

    int insert(FinIprInmaininfo record);

    int insertSelective(FinIprInmaininfo record);

    FinIprInmaininfo selectByPrimaryKey(String inpatientNo);

    int updateByPrimaryKeySelective(FinIprInmaininfo record);

    int updateByPrimaryKey(FinIprInmaininfo record);

    List<FinIprInmaininfo> selectList(FinIprInmaininfo record);

    int updateCostByPrimaryKey(FinIprInmaininfo record);
}