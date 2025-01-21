package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.MetNuiExerecord;
import com.neuhis.his.domain.entity.PdaBloodCircuit;
import org.apache.ibatis.annotations.Param;

public interface PdaBloodCircuitMapper {
    int insert(PdaBloodCircuit record);

    int insertSelective(PdaBloodCircuit record);
    PdaBloodCircuit selectByBarcodeAndCircuitType(@Param("barCode") String barCode, @Param("circuitType")String circuitType);
}