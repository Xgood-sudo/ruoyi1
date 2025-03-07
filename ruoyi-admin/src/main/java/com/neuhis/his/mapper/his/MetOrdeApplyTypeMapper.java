package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetOrdeApplyType;

import java.util.List;

public interface MetOrdeApplyTypeMapper {
    int deleteByPrimaryKey(String applyTypeId);

    int insert(MetOrdeApplyType record);

    int insertSelective(MetOrdeApplyType record);

    MetOrdeApplyType selectByPrimaryKey(String applyTypeId);

    int updateByPrimaryKeySelective(MetOrdeApplyType record);

    int updateByPrimaryKey(MetOrdeApplyType record);
    List<MetOrdeApplyType> selectList(MetOrdeApplyType record);
}