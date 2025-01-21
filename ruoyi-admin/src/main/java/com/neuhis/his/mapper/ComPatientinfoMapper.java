package com.neuhis.his.mapper;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.ComPatientinfo;
import com.neuhis.his.domain.entity.HisSqlLogHis;

import java.util.Date;
import java.util.List;

public interface ComPatientinfoMapper {

    Date getSysDateTime();

    int deleteByPrimaryKey(String cardNo);

    int insert(ComPatientinfo record);

    int insertSelective(ComPatientinfo record);

    ComPatientinfo selectByPrimaryKey(String cardNo);

    int updateByPrimaryKeySelective(ComPatientinfo record);

    int updateByPrimaryKey(ComPatientinfo record);

    List<ComPatientinfo> selectList(ComPatientinfo record);

    List<ComPatientinfo> selectListLimit10(ComPatientinfo record);

    List<ComPatientinfo> selectInHospitalList(ComPatientinfo record);

    List<ComPatientinfo> selectListNeedPush(ComPatientinfo record);
    List<HisSqlLogHis> selectUpdateLog();
}