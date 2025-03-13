package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.ComEmployee;

import java.util.List;

public interface IComEmployeeService {


    int deleteByPrimaryKey(String emplCode);

    int insert(ComEmployee record);

    int insertSelective(ComEmployee record);

    ComEmployee selectByPrimaryKey(String emplCode);

    ComEmployee selectByPrimaryKeyCache(String emplCode);

    ComEmployee selectAllInfoByPrimaryKey(String emplCode);

    int updateByPrimaryKeySelective(ComEmployee record);

    int updateByPrimaryKey(ComEmployee record);

    List<ComEmployee> selectList(ComEmployee record);

    String selectEmpName(String emplCode);

    String selectEmpNameCache(String emplCode);



}
