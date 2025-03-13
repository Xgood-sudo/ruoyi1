package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetIpmOrder;

public interface MetIpmOrderMapper {
    int deleteByPrimaryKey(String moOrder);

    int insert(MetIpmOrder record);

    int insertSelective(MetIpmOrder record);

    MetIpmOrder selectByPrimaryKey(String moOrder);

    int updateByPrimaryKeySelective(MetIpmOrder record);

    int updateByPrimaryKey(MetIpmOrder record);
}