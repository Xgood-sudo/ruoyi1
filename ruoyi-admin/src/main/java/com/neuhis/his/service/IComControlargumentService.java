package com.neuhis.his.service;

import com.neuhis.his.domain.entity.ComControlargument;
public interface IComControlargumentService {


    int deleteByPrimaryKey(String controlCode);

    int insert(ComControlargument record);

    int insertSelective(ComControlargument record);

    ComControlargument selectByPrimaryKey(String controlCode);

    int updateByPrimaryKeySelective(ComControlargument record);

    int updateByPrimaryKey(ComControlargument record);

}
