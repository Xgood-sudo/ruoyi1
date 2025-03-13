package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.PdaBloodCircuitMapper;
import com.neuhis.his.domain.entity.his.PdaBloodCircuit;
import com.neuhis.his.service.his.IPdaBloodCircuitService;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class PdaBloodCircuitServiceImpl implements IPdaBloodCircuitService {

    @Autowired
    private PdaBloodCircuitMapper pdaBloodCircuitMapper;

    @Override
    public int insert(PdaBloodCircuit record) {
        return pdaBloodCircuitMapper.insert(record);
    }

    @Override
    public int insertSelective(PdaBloodCircuit record) {
        return pdaBloodCircuitMapper.insertSelective(record);
    }

    @Override
    public PdaBloodCircuit selectByBarcodeAndCircuitType(String barCode, String circuitType) {
        return pdaBloodCircuitMapper.selectByBarcodeAndCircuitType(barCode,circuitType);
    }

}
