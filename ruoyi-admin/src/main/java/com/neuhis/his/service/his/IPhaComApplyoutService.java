package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.PhaComApplyout;
public interface IPhaComApplyoutService {

    int deleteByPrimaryKey(Long applyNumber);

    int insert(PhaComApplyout record);

    int insertSelective(PhaComApplyout record);

    PhaComApplyout selectByPrimaryKey(Long applyNumber);

    int updateByPrimaryKeySelective(PhaComApplyout record);

    int updateByPrimaryKey(PhaComApplyout record);

}
