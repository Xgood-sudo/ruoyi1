package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinComUndruginfo;

import java.util.List;

public interface FinComUndruginfoMapper {
    int deleteByPrimaryKey(String itemCode);

    int insert(FinComUndruginfo record);

    int insertSelective(FinComUndruginfo record);

    FinComUndruginfo selectByPrimaryKey(String itemCode);

    int updateByPrimaryKeySelective(FinComUndruginfo record);

    int updateByPrimaryKey(FinComUndruginfo record);

    List<FinComUndruginfo> selectList(FinComUndruginfo record);

    String selectSeq();
}