package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetOpsApply;

public interface MetOpsApplyMapper {
    int deleteByPrimaryKey(String operationno);

    int insert(MetOpsApply record);

    int insertSelective(MetOpsApply record);

    MetOpsApply selectByPrimaryKey(String operationno);

    int updateByPrimaryKeySelective(MetOpsApply record);

    int updateByPrimaryKey(MetOpsApply record);
}