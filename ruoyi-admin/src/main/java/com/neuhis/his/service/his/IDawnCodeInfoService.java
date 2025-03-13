package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.DawnCodeInfo;

import java.util.List;

public interface IDawnCodeInfoService {

    int insert(DawnCodeInfo record);

    int insertSelective(DawnCodeInfo record);

    List<DawnCodeInfo> selectList(DawnCodeInfo record);
}
