package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.FinOpbAccountlist;

public interface FinOpbAccountlistMapper {
    int insert(FinOpbAccountlist record);

    int insertSelective(FinOpbAccountlist record);
}