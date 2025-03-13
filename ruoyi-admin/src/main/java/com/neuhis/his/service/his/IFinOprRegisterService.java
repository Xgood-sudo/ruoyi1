package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.FinOprRegister;

import java.util.List;

public interface IFinOprRegisterService {


    int deleteByPrimaryKey(String clinicCode,String transType);

    int insert(FinOprRegister record);

    int insertSelective(FinOprRegister record);

    FinOprRegister selectByPrimaryKey(String clinicCode,String transType);

    FinOprRegister selectByPrimaryKeyCache(String clinicCode, String transType);

    int updateByPrimaryKeySelective(FinOprRegister record);

    int updateByPrimaryKey(FinOprRegister record);

    List<FinOprRegister> selectNeedGenerVoinceList();

    String CallInvoiceServer(FinOprRegister finOprRegister);
}
