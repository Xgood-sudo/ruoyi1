package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MdcDiPath;

import java.util.List;

public interface MdcDiPathMapper {
    int deleteByPrimaryKey(Long id);

    int insert(MdcDiPath record);

    int insertSelective(MdcDiPath record);

    MdcDiPath selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MdcDiPath record);

    int updateByPrimaryKey(MdcDiPath record);

    List<MdcDiPath> selectList(MdcDiPath record);
}