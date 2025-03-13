package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinIpbFeeinfo;
import org.apache.ibatis.annotations.Param;

public interface FinIpbFeeinfoMapper {
    int deleteByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("feeCode") String feeCode, @Param("executeDeptcode") String executeDeptcode, @Param("balanceNo") Short balanceNo);

    int insert(FinIpbFeeinfo record);

    int insertSelective(FinIpbFeeinfo record);

    FinIpbFeeinfo selectByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("feeCode") String feeCode, @Param("executeDeptcode") String executeDeptcode, @Param("balanceNo") Short balanceNo);

    int updateByPrimaryKeySelective(FinIpbFeeinfo record);

    int updateByPrimaryKey(FinIpbFeeinfo record);
}