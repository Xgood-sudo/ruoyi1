package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetOrdiOrder;

public interface MetOrdiOrderMapper {
    int deleteByPrimaryKey(String moOrder);

    int insert(MetOrdiOrder record);

    int insertSelective(MetOrdiOrder record);

    MetOrdiOrder selectByPrimaryKey(String moOrder);

    int updateByPrimaryKeySelective(MetOrdiOrder record);

    int updateByPrimaryKey(MetOrdiOrder record);
}