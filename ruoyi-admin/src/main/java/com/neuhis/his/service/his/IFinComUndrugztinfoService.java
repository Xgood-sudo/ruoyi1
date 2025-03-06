package com.neuhis.his.service.his;

import com.neuhis.his.domain.dto.ComUndrugZtFeeGroupItem;
import com.neuhis.his.domain.entity.his.FinComUndrugztinfo;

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
