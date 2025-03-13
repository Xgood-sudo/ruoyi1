package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.PdaBloodCircuit;

public interface IPdaBloodCircuitService {

    int insert(PdaBloodCircuit record);

    int insertSelective(PdaBloodCircuit record);

    PdaBloodCircuit selectByBarcodeAndCircuitType(String barCode, String circuitType);

}
