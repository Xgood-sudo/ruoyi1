package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinIpbMedicinelist;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FinIpbMedicinelistMapper {
    int deleteByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("transType") String transType, @Param("sequenceNo") Integer sequenceNo);

    int insert(FinIpbMedicinelist record);

    int insertSelective(FinIpbMedicinelist record);

    FinIpbMedicinelist selectByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("transType") String transType, @Param("sequenceNo") Integer sequenceNo);

    int updateByPrimaryKeySelective(FinIpbMedicinelist record);

    int updateByPrimaryKey(FinIpbMedicinelist record);

    List<FinIpbMedicinelist> selectList(FinIpbMedicinelist record);

    List<FinIpbMedicinelist> selectListNeedPush(FinIpbMedicinelist record);
}