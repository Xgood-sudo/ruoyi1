package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.ComDepartment;

public interface ComDepartmentMapper {
    int deleteByPrimaryKey(String deptCode);

    int insert(ComDepartment record);

    int insertSelective(ComDepartment record);

    ComDepartment selectByPrimaryKey(String deptCode);

    int updateByPrimaryKeySelective(ComDepartment record);

    int updateByPrimaryKey(ComDepartment record);

}