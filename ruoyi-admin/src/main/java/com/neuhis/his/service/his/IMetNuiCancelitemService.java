package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetNuiCancelitem;
public interface IMetNuiCancelitemService {

    int deleteByPrimaryKey(String applyNo);

    int insert(MetNuiCancelitem record);

    int insertSelective(MetNuiCancelitem record);

    MetNuiCancelitem selectByPrimaryKey(String applyNo);

    int updateByPrimaryKeySelective(MetNuiCancelitem record);

    int updateByPrimaryKey(MetNuiCancelitem record);

}
