package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.DawnCodeInfo;

import java.util.List;

public interface DawnCodeInfoMapper {
    int insert(DawnCodeInfo record);

    int insertSelective(DawnCodeInfo record);

    List<DawnCodeInfo> selectList(DawnCodeInfo record);
}