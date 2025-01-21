package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.MetComOperationLocal;

public interface MetComOperationLocalMapper {
    int insert(MetComOperationLocal record);

    int insertSelective(MetComOperationLocal record);
}