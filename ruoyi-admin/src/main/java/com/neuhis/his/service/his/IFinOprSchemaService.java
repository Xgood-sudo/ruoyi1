package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinOprSchema;
public interface IFinOprSchemaService {

    int deleteByPrimaryKey(String id);

    int insert(FinOprSchema record);

    int insertSelective(FinOprSchema record);

    FinOprSchema selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(FinOprSchema record);

    int updateByPrimaryKey(FinOprSchema record);

}
