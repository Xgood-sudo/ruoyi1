package com.neuhis.his.service;

import com.neuhis.his.domain.entity.DawnCodeInfo;

import java.util.List;

public interface IDawnCodeInfoService {

    int insert(DawnCodeInfo record);

    int insertSelective(DawnCodeInfo record);

    List<DawnCodeInfo> selectList(DawnCodeInfo record);
}
