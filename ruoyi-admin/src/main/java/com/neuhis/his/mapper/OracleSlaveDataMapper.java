package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.VpComPatientinfo;

import java.util.List;
import java.util.Map;

public interface OracleSlaveDataMapper {
    List<VpComPatientinfo> selectList();
    List<Map<String,Object>> execQuery(String sql);
    String test();
}