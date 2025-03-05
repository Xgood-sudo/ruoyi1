package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.FinIprInmaininfo;
import com.neuhis.his.domain.entity.FinOprRegister;
import com.neuhis.his.domain.entity.MdcDiPath;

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

