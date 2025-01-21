package com.neuhis.his.service.impl;

import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.MetComOperationLocal;
import com.neuhis.his.mapper.MetComOperationLocalMapper;
import com.neuhis.his.service.IMetComOperationLocalService;
@Service
public class MetComOperationLocalServiceImpl implements IMetComOperationLocalService {

    @Autowired
    private MetComOperationLocalMapper metComOperationLocalMapper;

    @Override
    public int insert(MetComOperationLocal record) {
        return metComOperationLocalMapper.insert(record);
    }

    @Override
    public int insertSelective(MetComOperationLocal record) {
        return metComOperationLocalMapper.insertSelective(record);
    }

}
