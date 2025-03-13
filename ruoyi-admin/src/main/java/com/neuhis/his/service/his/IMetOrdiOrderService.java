package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOrdiOrder;
public interface IMetOrdiOrderService {


    int deleteByPrimaryKey(String moOrder);

    int insert(MetOrdiOrder record);

    int insertSelective(MetOrdiOrder record);

    MetOrdiOrder selectByPrimaryKey(String moOrder);

    MetOrdiOrder selectByPrimaryKeyCache(String moOrder);

    int updateByPrimaryKeySelective(MetOrdiOrder record);

    int updateByPrimaryKey(MetOrdiOrder record);

}
