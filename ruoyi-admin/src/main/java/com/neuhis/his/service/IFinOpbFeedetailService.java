package com.neuhis.his.service;

import com.neuhis.his.domain.entity.FinOpbFeedetail;
import com.neuhis.his.domain.entity.Hl7MessageRecord;

import java.util.List;

public interface IFinOpbFeedetailService {


    int deleteByPrimaryKey(String recipeNo,Short sequenceNo,String transType,String moOrder,String invoiceSeq);

    int insert(FinOpbFeedetail record);

    int insertSelective(FinOpbFeedetail record);

    FinOpbFeedetail selectByPrimaryKey(String recipeNo,Short sequenceNo,String transType,String moOrder,String invoiceSeq);

    int updateByPrimaryKeySelective(FinOpbFeedetail record);

    int updateByPrimaryKey(FinOpbFeedetail record);

    List<FinOpbFeedetail> selectList(FinOpbFeedetail record);

    List<FinOpbFeedetail> selectListNeedPush(FinOpbFeedetail record);

    List<FinOpbFeedetail> selectNeedGenerVoinceList();
}
