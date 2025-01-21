package com.neuhis.his.service;

import com.neuhis.his.domain.dto.ComUndrugZtFeeGroupItem;
import com.neuhis.his.domain.entity.FinComUndrugztinfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IFinComUndrugztinfoService {

    int deleteByPrimaryKey(String packageCode,String itemCode);

    int insert(FinComUndrugztinfo record);

    int insertSelective(FinComUndrugztinfo record);

    FinComUndrugztinfo selectByPrimaryKey(String packageCode,String itemCode);

    int updateByPrimaryKeySelective(FinComUndrugztinfo record);

    int updateByPrimaryKey(FinComUndrugztinfo record);

    List<FinComUndrugztinfo> selectList(FinComUndrugztinfo record);

    List<ComUndrugZtFeeGroupItem> selectFeeListGroupbyFeeCode(String packageCode);

    String selectSeq();
}
