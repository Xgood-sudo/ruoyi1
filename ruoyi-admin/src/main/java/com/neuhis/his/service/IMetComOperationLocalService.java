package com.neuhis.his.service;

import com.neuhis.his.domain.entity.MetComOperationLocal;
public interface IMetComOperationLocalService {

    int insert(MetComOperationLocal record);

    int insertSelective(MetComOperationLocal record);

}
