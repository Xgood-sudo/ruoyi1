package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetIpmExecundrug;

import java.util.List;

public interface MetIpmExecundrugMapper {
    int deleteByPrimaryKey(String execSqn);

    int insert(MetIpmExecundrug record);

    int insertSelective(MetIpmExecundrug record);

    MetIpmExecundrug selectByPrimaryKey(String execSqn);

    int updateByPrimaryKeySelective(MetIpmExecundrug record);

    int updateByPrimaryKey(MetIpmExecundrug record);

    List<MetIpmExecundrug> selectList(MetIpmExecundrug record);
}