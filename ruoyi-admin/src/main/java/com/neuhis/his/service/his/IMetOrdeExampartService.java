package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOrdeExampart;

import java.util.List;

public interface IMetOrdeExampartService {

    int deleteByPrimaryKey(String examPartId);

    int insert(MetOrdeExampart record);

    int insertSelective(MetOrdeExampart record);

    MetOrdeExampart selectByPrimaryKey(String examPartId);

    int updateByPrimaryKeySelective(MetOrdeExampart record);

    int updateByPrimaryKey(MetOrdeExampart record);

    List<MetOrdeExampart> selectList(MetOrdeExampart record);
    String selectSeq();
}
