package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetIpmBooked;

public interface IMetIpmBookedService {

    int insert(MetIpmBooked record);

    int insertSelective(MetIpmBooked record);

    int deleteByPrimaryKey(String bookedSqn);

    MetIpmBooked selectByPrimaryKey(String bookedSqn);

    int updateByPrimaryKeySelective(MetIpmBooked record);

    int updateByPrimaryKey(MetIpmBooked record);
}

