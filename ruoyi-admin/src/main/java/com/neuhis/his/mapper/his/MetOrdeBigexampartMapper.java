package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetOrdeBigexampart;

import java.util.List;

public interface MetOrdeBigexampartMapper {
    int deleteByPrimaryKey(String bigExamPartId);

    int insert(MetOrdeBigexampart record);

    int insertSelective(MetOrdeBigexampart record);

    MetOrdeBigexampart selectByPrimaryKey(String bigExamPartId);

    int updateByPrimaryKeySelective(MetOrdeBigexampart record);

    int updateByPrimaryKey(MetOrdeBigexampart record);

    List<MetOrdeBigexampart> selectList(MetOrdeBigexampart record);

    String selectSeq();
}