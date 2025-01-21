package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.MdcDiPath;

import javax.validation.constraints.AssertTrue;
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