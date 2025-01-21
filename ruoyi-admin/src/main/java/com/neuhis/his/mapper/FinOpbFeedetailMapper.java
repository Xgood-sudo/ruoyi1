package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.ComPatientinfo;
import com.neuhis.his.domain.entity.FinOpbFeedetail;
import com.neuhis.his.domain.entity.PushMessageRecorShf;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FinOpbFeedetailMapper {
    int deleteByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("sequenceNo") Short sequenceNo, @Param("transType") String transType, @Param("moOrder") String moOrder, @Param("invoiceSeq") String invoiceSeq);

    int insert(FinOpbFeedetail record);

    int insertSelective(FinOpbFeedetail record);

    FinOpbFeedetail selectByPrimaryKey(@Param("recipeNo") String recipeNo, @Param("sequenceNo") Short sequenceNo, @Param("transType") String transType, @Param("moOrder") String moOrder, @Param("invoiceSeq") String invoiceSeq);

    int updateByPrimaryKeySelective(FinOpbFeedetail record);

    int updateByPrimaryKey(FinOpbFeedetail record);

    List<FinOpbFeedetail> selectList(FinOpbFeedetail record);

    List<FinOpbFeedetail> selectListNeedPush(FinOpbFeedetail record);
    List<FinOpbFeedetail> selectNeedGenerVoinceList();
}