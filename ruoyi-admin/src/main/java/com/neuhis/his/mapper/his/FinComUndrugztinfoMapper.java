package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.dto.ComUndrugZtFeeGroupItem;
import com.neuhis.his.domain.entity.his.FinComUndrugztinfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FinComUndrugztinfoMapper {
    int deleteByPrimaryKey(@Param("packageCode") String packageCode, @Param("itemCode") String itemCode);

    int insert(FinComUndrugztinfo record);

    int insertSelective(FinComUndrugztinfo record);

    FinComUndrugztinfo selectByPrimaryKey(@Param("packageCode") String packageCode, @Param("itemCode") String itemCode);

    int updateByPrimaryKeySelective(FinComUndrugztinfo record);

    int updateByPrimaryKey(FinComUndrugztinfo record);

    List<FinComUndrugztinfo> selectList(FinComUndrugztinfo record);
    List<ComUndrugZtFeeGroupItem> selectFeeListGroupbyFeeCode(@Param("packageCode") String packageCode);

    String selectSeq();
}