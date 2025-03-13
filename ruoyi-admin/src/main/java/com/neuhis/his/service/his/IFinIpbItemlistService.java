package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinIpbItemlist;

import java.util.List;

public interface IFinIpbItemlistService {


    int deleteByPrimaryKey(String recipeNo,String transType,Integer sequenceNo);

    int insert(FinIpbItemlist record);

    int insertSelective(FinIpbItemlist record);

    FinIpbItemlist selectByPrimaryKey(String recipeNo,String transType,Integer sequenceNo);
    FinIpbItemlist selectByPrimaryKeyCache(String recipeNo,String transType,Integer sequenceNo);

    int updateByPrimaryKeySelective(FinIpbItemlist record);

    int updateByPrimaryKey(FinIpbItemlist record);

    List<FinIpbItemlist> selectList(FinIpbItemlist record);

    List<FinIpbItemlist> selectListNeedPush(FinIpbItemlist record);

    String selectSeq();
}
