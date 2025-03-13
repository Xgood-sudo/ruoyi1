package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.PdaPsrRecord;
public interface IPdaPsrRecordService {

    int deleteByPrimaryKey(String id);

    int insert(PdaPsrRecord record);

    int insertSelective(PdaPsrRecord record);

    PdaPsrRecord selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(PdaPsrRecord record);

    int updateByPrimaryKey(PdaPsrRecord record);

}
