package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinIprBabyinfo;
import org.apache.ibatis.annotations.Param;

public interface FinIprBabyinfoMapper {
    int deleteByPrimaryKey(@Param("inpatientNo") String inpatientNo, @Param("happenNo") Integer happenNo);

    int insert(FinIprBabyinfo record);

    int insertSelective(FinIprBabyinfo record);

    FinIprBabyinfo selectByPrimaryKey(@Param("inpatientNo") String inpatientNo, @Param("happenNo") Integer happenNo);

    int updateByPrimaryKeySelective(FinIprBabyinfo record);

    int updateByPrimaryKey(FinIprBabyinfo record);
}