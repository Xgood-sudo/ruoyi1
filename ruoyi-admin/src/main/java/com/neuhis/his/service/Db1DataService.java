package com.neuhis.his.service;

import com.neuhis.his.domain.entity.VpComPatientinfo;

import java.util.List;
import java.util.Map;

public interface Db1DataService {

    List<VpComPatientinfo> selectList();

    List<Map<String,Object>> execQuery(String sql);

}
