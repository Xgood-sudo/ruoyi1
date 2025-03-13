package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinIprInmaininfo;
import com.neuhis.his.domain.entity.his.FinOprRegister;
import com.neuhis.his.domain.entity.his.MdcDiPath;

public interface IMdcDiPathService {

    int insert(MdcDiPath record);

    int insertSelective(MdcDiPath record);

    int deleteByPrimaryKey(Long id);

    MdcDiPath selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MdcDiPath record);

    int updateByPrimaryKey(MdcDiPath record);

    boolean checkAndSetDiagnosis(FinOprRegister finOprRegister);
    boolean checkAndSetDiagnosis(FinIprInmaininfo finIprInmaininfo);
}

