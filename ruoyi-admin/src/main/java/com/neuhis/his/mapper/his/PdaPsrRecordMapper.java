package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.PdaPsrRecord;

public interface PdaPsrRecordMapper {
    int deleteByPrimaryKey(String id);

    int insert(PdaPsrRecord record);

    int insertSelective(PdaPsrRecord record);

    PdaPsrRecord selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(PdaPsrRecord record);

    int updateByPrimaryKey(PdaPsrRecord record);
}