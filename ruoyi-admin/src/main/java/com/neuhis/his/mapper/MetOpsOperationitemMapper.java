package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.MetOpsArrange;
import com.neuhis.his.domain.entity.MetOpsOperationitem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MetOpsOperationitemMapper {
    int deleteByPrimaryKey(@Param("operationno") String operationno, @Param("itemCode") String itemCode);

    int insert(MetOpsOperationitem record);

    int insertSelective(MetOpsOperationitem record);

    MetOpsOperationitem selectByPrimaryKey(@Param("operationno") String operationno, @Param("itemCode") String itemCode);

    int updateByPrimaryKeySelective(MetOpsOperationitem record);

    int updateByPrimaryKey(MetOpsOperationitem record);

    List<MetOpsOperationitem> selectList(MetOpsOperationitem record);
}