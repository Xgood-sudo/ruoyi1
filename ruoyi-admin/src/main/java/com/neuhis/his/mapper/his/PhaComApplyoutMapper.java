package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.PhaComApplyout;

public interface PhaComApplyoutMapper {
    int deleteByPrimaryKey(Long applyNumber);

    int insert(PhaComApplyout record);

    int insertSelective(PhaComApplyout record);

    PhaComApplyout selectByPrimaryKey(Long applyNumber);

    int updateByPrimaryKeySelective(PhaComApplyout record);

    int updateByPrimaryKey(PhaComApplyout record);
}