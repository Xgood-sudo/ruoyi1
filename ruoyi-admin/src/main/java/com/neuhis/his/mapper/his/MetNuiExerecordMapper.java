package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetNuiExerecord;
import org.apache.ibatis.annotations.Param;

public interface MetNuiExerecordMapper {
    int deleteByPrimaryKey(String execSqn);

    int insert(MetNuiExerecord record);

    int insertSelective(MetNuiExerecord record);

    MetNuiExerecord selectByPrimaryKey(String execSqn);

    int updateByPrimaryKeySelective(MetNuiExerecord record);

    int updateByPrimaryKey(MetNuiExerecord record);

    MetNuiExerecord selectByExeTypeAndBarcode(@Param("barCode") String barCode, @Param("exeType") String exeType);
}