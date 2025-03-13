package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinIpbMedicinelist;

import java.util.List;

public interface IFinIpbMedicinelistService {


    int deleteByPrimaryKey(String recipeNo,String transType,Integer sequenceNo);

    int insert(FinIpbMedicinelist record);

    int insertSelective(FinIpbMedicinelist record);

    FinIpbMedicinelist selectByPrimaryKey(String recipeNo,String transType,Integer sequenceNo);
    FinIpbMedicinelist selectByPrimaryKeyCache(String recipeNo,String transType,Integer sequenceNo);

    int updateByPrimaryKeySelective(FinIpbMedicinelist record);

    int updateByPrimaryKey(FinIpbMedicinelist record);

    List<FinIpbMedicinelist> selectList(FinIpbMedicinelist record);

    List<FinIpbMedicinelist> selectListNeedPush(FinIpbMedicinelist record);
}
