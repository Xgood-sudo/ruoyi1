package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetCasDiagnose;
import org.apache.ibatis.annotations.Param;

public interface MetCasDiagnoseMapper {
    int deleteByPrimaryKey(@Param("inpatientNo") String inpatientNo, @Param("happenNo") Long happenNo, @Param("operType") String operType);

    int insert(MetCasDiagnose record);

    int insertSelective(MetCasDiagnose record);

    MetCasDiagnose selectByPrimaryKey(@Param("inpatientNo") String inpatientNo, @Param("happenNo") Long happenNo, @Param("operType") String operType);

    int updateByPrimaryKeySelective(MetCasDiagnose record);

    int updateByPrimaryKey(MetCasDiagnose record);

    String getDiagnoseCode(@Param("inpatientNo") String inpatientNo, @Param("diagName") String diagName);
}