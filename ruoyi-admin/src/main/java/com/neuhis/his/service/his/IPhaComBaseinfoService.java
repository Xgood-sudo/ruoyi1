package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.PhaComBaseinfo;

import java.util.List;
import java.util.Map;

public interface IPhaComBaseinfoService {


    int deleteByPrimaryKey(String drugCode);

    int insert(PhaComBaseinfo record);

    int insertSelective(PhaComBaseinfo record);

    PhaComBaseinfo selectByPrimaryKey(String drugCode);

    PhaComBaseinfo selectByPrimaryKeyCache(String drugCode);

    int updateByPrimaryKeySelective(PhaComBaseinfo record);

    int updateByPrimaryKey(PhaComBaseinfo record);

    List<Map<String,String>> selectDrugList();
    List<Map<String,String>> selectDrugListCache();

}
