package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.ComControlargument;
public interface IComControlargumentService {


    int deleteByPrimaryKey(String controlCode);

    int insert(ComControlargument record);

    int insertSelective(ComControlargument record);

    ComControlargument selectByPrimaryKey(String controlCode);

    int updateByPrimaryKeySelective(ComControlargument record);

    int updateByPrimaryKey(ComControlargument record);

}
