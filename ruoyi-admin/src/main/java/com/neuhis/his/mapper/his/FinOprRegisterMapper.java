package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinOprRegister;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FinOprRegisterMapper {
    int deleteByPrimaryKey(@Param("clinicCode") String clinicCode, @Param("transType") String transType);

    int insert(FinOprRegister record);

    int insertSelective(FinOprRegister record);

    FinOprRegister selectByPrimaryKey(@Param("clinicCode") String clinicCode, @Param("transType") String transType);

    int updateByPrimaryKeySelective(FinOprRegister record);

    int updateByPrimaryKey(FinOprRegister record);

    List<FinOprRegister> selectList(FinOprRegister record);
    List<FinOprRegister> selectNeedGenerVoinceList();
}