package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinComExamorder;

import java.util.List;

public interface IFinComExamorderService {

    int deleteByPrimaryKey(String id);

    int insert(FinComExamorder record);

    int insertSelective(FinComExamorder record);

    FinComExamorder selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(FinComExamorder record);

    int updateByPrimaryKey(FinComExamorder record);

    List<FinComExamorder> selectListByItemCode(String itemcode);

    List<FinComExamorder> selectList(FinComExamorder record);

    String selectSeq();

}
