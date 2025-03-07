package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetOrdoOrder;

public interface MetOrdoOrderMapper {
    int deleteByPrimaryKey(String moOrder);

    int insert(MetOrdoOrder record);

    int insertSelective(MetOrdoOrder record);

    MetOrdoOrder selectByPrimaryKey(String moOrder);

    int updateByPrimaryKeySelective(MetOrdoOrder record);

    int updateByPrimaryKey(MetOrdoOrder record);
}