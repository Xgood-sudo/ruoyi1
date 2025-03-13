package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetNuiExerecord;
import io.lettuce.core.dynamic.annotation.Param;

public interface IMetNuiExerecordService {

    int insert(MetNuiExerecord record);

    int insertSelective(MetNuiExerecord record);

    int deleteByPrimaryKey(String execSqn);

    MetNuiExerecord selectByPrimaryKey(String execSqn);

    int updateByPrimaryKeySelective(MetNuiExerecord record);

    int updateByPrimaryKey(MetNuiExerecord record);

    MetNuiExerecord selectByExeTypeAndBarcode(@Param("barCode") String barCode, @Param("exeType")String exeType);
}

