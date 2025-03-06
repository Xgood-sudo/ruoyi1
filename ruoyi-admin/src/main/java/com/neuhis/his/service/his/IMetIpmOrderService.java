package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetIpmOrder;
public interface IMetIpmOrderService {


    int deleteByPrimaryKey(String moOrder);

    int insert(MetIpmOrder record);

    int insertSelective(MetIpmOrder record);

    MetIpmOrder selectByPrimaryKey(String moOrder);
    MetIpmOrder selectByPrimaryKeyCache(String moOrder);

    int updateByPrimaryKeySelective(MetIpmOrder record);

    int updateByPrimaryKey(MetIpmOrder record);

}
