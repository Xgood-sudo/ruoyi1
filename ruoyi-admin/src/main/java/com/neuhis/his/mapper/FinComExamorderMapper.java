package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.FinComExamorder;
import com.neuhis.his.domain.entity.FinIpbItemlist;

import java.util.List;

public interface FinComExamorderMapper {
    int deleteByPrimaryKey(String id);

    int insert(FinComExamorder record);

    int insertSelective(FinComExamorder record);

    FinComExamorder selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(FinComExamorder record);

    int updateByPrimaryKey(FinComExamorder record);

    List<FinComExamorder> selectList(FinComExamorder record);

    String selectSeq();
}