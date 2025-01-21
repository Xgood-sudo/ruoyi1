package com.neuhis.his.service;

import com.neuhis.his.domain.entity.MetOpsOperationitem;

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
