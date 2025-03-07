package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.PdaBloodCircuit;
import org.apache.ibatis.annotations.Param;

public interface PdaBloodCircuitMapper {
    int insert(PdaBloodCircuit record);

    int insertSelective(PdaBloodCircuit record);
    PdaBloodCircuit selectByBarcodeAndCircuitType(@Param("barCode") String barCode, @Param("circuitType")String circuitType);
}