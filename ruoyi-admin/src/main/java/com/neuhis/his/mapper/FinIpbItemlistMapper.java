package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.FinIpbItemlist;
import com.neuhis.his.domain.entity.FinOpbFeedetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FinIpbItemlistMapper {
    int deleteByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("transType") String transType, @Param("sequenceNo") Integer sequenceNo);

    int insert(FinIpbItemlist record);

    int insertSelective(FinIpbItemlist record);

    FinIpbItemlist selectByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("transType") String transType, @Param("sequenceNo") Integer sequenceNo);

    int updateByPrimaryKeySelective(FinIpbItemlist record);

    int updateByPrimaryKey(FinIpbItemlist record);

    List<FinIpbItemlist> selectList(FinIpbItemlist record);

    List<FinIpbItemlist> selectListNeedPush(FinIpbItemlist record);

    String selectSeq();
}