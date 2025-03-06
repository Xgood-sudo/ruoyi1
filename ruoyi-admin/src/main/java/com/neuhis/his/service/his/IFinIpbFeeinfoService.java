package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinIpbFeeinfo;
public interface IFinIpbFeeinfoService {

    int deleteByPrimaryKey(String recipeNo,String feeCode,String executeDeptcode,Short balanceNo);

    int insert(FinIpbFeeinfo record);

    int insertSelective(FinIpbFeeinfo record);

    FinIpbFeeinfo selectByPrimaryKey(String recipeNo,String feeCode,String executeDeptcode,Short balanceNo);

    int updateByPrimaryKeySelective(FinIpbFeeinfo record);

    int updateByPrimaryKey(FinIpbFeeinfo record);

}
