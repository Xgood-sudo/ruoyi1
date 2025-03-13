package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOpsOperationitem;

import java.util.List;

public interface IMetOpsOperationitemService {

    int deleteByPrimaryKey(String operationno,String itemCode);

    int insert(MetOpsOperationitem record);

    int insertSelective(MetOpsOperationitem record);

    MetOpsOperationitem selectByPrimaryKey(String operationno,String itemCode);

    int updateByPrimaryKeySelective(MetOpsOperationitem record);

    int updateByPrimaryKey(MetOpsOperationitem record);

    List<MetOpsOperationitem> selectList(MetOpsOperationitem record);
}
