package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOrdoOrder;
public interface IMetOrdoOrderService {


    int deleteByPrimaryKey(String moOrder);

    int insert(MetOrdoOrder record);

    int insertSelective(MetOrdoOrder record);

    MetOrdoOrder selectByPrimaryKey(String moOrder);

    MetOrdoOrder selectByPrimaryKeyCache(String moOrder);

    int updateByPrimaryKeySelective(MetOrdoOrder record);

    int updateByPrimaryKey(MetOrdoOrder record);

}
