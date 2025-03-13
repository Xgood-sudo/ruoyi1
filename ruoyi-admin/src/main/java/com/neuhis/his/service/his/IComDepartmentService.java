package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.ComDepartment;
public interface IComDepartmentService {


    int deleteByPrimaryKey(String deptCode);

    int insert(ComDepartment record);

    int insertSelective(ComDepartment record);

    ComDepartment selectByPrimaryKey(String deptCode);

    ComDepartment selectByPrimaryKeyCache(String deptCode);

    int updateByPrimaryKeySelective(ComDepartment record);

    int updateByPrimaryKey(ComDepartment record);

    String getDeptName(String deptCode);

    String getDeptNameCache(String deptCode);
    String getBrachNameCache(String deptCode);

}
