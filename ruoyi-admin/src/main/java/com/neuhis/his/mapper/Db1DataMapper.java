package com.neuhis.his.mapper;

import java.util.List;
import java.util.Map;

public interface Db1DataMapper {
    //List<VpComPatientinfo> selectList();
    List<Map<String,Object>> execQuery(String sql);
    //String test();
}