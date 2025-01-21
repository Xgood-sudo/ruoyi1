package com.neuhis.his.service;

import com.neuhis.his.domain.entity.PdaBloodCircuit;
import io.lettuce.core.dynamic.annotation.Param;

public interface IPdaBloodCircuitService {

    int insert(PdaBloodCircuit record);

    int insertSelective(PdaBloodCircuit record);

    PdaBloodCircuit selectByBarcodeAndCircuitType(String barCode, String circuitType);

}
