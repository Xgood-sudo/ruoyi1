package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetCasDiagnose;
public interface IMetCasDiagnoseService {


    int deleteByPrimaryKey(String inpatientNo,Long happenNo,String operType);

    int insert(MetCasDiagnose record);

    int insertSelective(MetCasDiagnose record);

    MetCasDiagnose selectByPrimaryKey(String inpatientNo,Long happenNo,String operType);

    int updateByPrimaryKeySelective(MetCasDiagnose record);

    int updateByPrimaryKey(MetCasDiagnose record);

    String getDiagnoseCode(String inpatientNo, String diagName);
}
