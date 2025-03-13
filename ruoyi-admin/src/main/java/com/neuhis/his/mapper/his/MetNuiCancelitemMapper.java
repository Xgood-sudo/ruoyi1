package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetNuiCancelitem;

public interface MetNuiCancelitemMapper {
    int deleteByPrimaryKey(String applyNo);

    int insert(MetNuiCancelitem record);

    int insertSelective(MetNuiCancelitem record);

    MetNuiCancelitem selectByPrimaryKey(String applyNo);

    int updateByPrimaryKeySelective(MetNuiCancelitem record);

    int updateByPrimaryKey(MetNuiCancelitem record);
}