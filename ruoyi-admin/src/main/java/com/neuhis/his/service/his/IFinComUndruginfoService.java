package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinComUndruginfo;

import java.util.List;

public interface IFinComUndruginfoService {


    int deleteByPrimaryKey(String itemCode);

    int insert(FinComUndruginfo record);

    int insertSelective(FinComUndruginfo record);

    FinComUndruginfo selectByPrimaryKey(String itemCode);

    FinComUndruginfo selectByPrimaryKeyCache(String itemCode);

    int updateByPrimaryKeySelective(FinComUndruginfo record);

    int updateByPrimaryKey(FinComUndruginfo record);

    List<FinComUndruginfo> selectList(FinComUndruginfo record);

    String selectSeq();
}
