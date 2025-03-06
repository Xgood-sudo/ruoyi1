package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOpsApply;
public interface IMetOpsApplyService {

    int deleteByPrimaryKey(String operationno);

    int insert(MetOpsApply record);

    int insertSelective(MetOpsApply record);

    MetOpsApply selectByPrimaryKey(String operationno);

    int updateByPrimaryKeySelective(MetOpsApply record);

    int updateByPrimaryKey(MetOpsApply record);

}
