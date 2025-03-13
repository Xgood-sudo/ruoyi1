package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetIpmBooked;

public interface MetIpmBookedMapper {
    int deleteByPrimaryKey(String bookedSqn);

    int insert(MetIpmBooked record);

    int insertSelective(MetIpmBooked record);

    MetIpmBooked selectByPrimaryKey(String bookedSqn);

    int updateByPrimaryKeySelective(MetIpmBooked record);

    int updateByPrimaryKey(MetIpmBooked record);
}