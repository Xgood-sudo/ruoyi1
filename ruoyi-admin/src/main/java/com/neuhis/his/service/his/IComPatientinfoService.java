package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.*;
import com.neuhis.his.domain.entity.his.ComPatientinfo;
import com.neuhis.his.domain.entity.his.FinIprInmaininfo;
import com.neuhis.his.domain.entity.his.FinOprRegister;

import java.util.Date;
import java.util.List;

public interface IComPatientinfoService {

    Date getSysDateTime();

    int deleteByPrimaryKey(String cardNo);

    int insert(ComPatientinfo record);

    int insertSelective(ComPatientinfo record);

    ComPatientinfo selectByPrimaryKey(String cardNo);

    ComPatientinfo selectAllInfoByPrimaryKey(FinOprRegister finOprRegister);

    ComPatientinfo selectAllInfoByPrimaryKey(FinIprInmaininfo finIprInmaininfo);

    ComPatientinfo selectAllInfoByPrimaryKey(String cardNo);

    ComPatientinfo selectAllInfoByPrimaryKey(String cardNo,FinOprRegister finOprRegister,FinIprInmaininfo finIprInmaininfo);

    ComPatientinfo selectAllInfoByPrimaryKeyCache(FinOprRegister finOprRegister);

    ComPatientinfo selectAllInfoByPrimaryKeyCache(FinIprInmaininfo finIprInmaininfo);

    ComPatientinfo selectAllInfoByPrimaryKeyCache(String cardNo);

    ComPatientinfo selectAllInfoByPrimaryKeyCache(String cardNo,FinOprRegister finOprRegister,FinIprInmaininfo finIprInmaininfo);

    int updateByPrimaryKeySelective(ComPatientinfo record);

    int updateByPrimaryKey(ComPatientinfo record);

    List<ComPatientinfo> selectList(ComPatientinfo record);

    List<ComPatientinfo> selectListLimit10(ComPatientinfo record);

    List<ComPatientinfo> selectInHospitalList(ComPatientinfo record);

    boolean updateSex(ComPatientinfo record);

    List<ComPatientinfo> selectListNeedPush(ComPatientinfo record);

    List<HisSqlLogHis> selectUpdateLog();
}
