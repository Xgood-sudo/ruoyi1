package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.MetCasDiagnose;
import com.neuhis.his.mapper.MetCasDiagnoseMapper;
import com.neuhis.his.service.IMetCasDiagnoseService;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class MetCasDiagnoseServiceImpl implements IMetCasDiagnoseService {

    @Resource
    private MetCasDiagnoseMapper metCasDiagnoseMapper;

    @Override
    public int deleteByPrimaryKey(String inpatientNo,Long happenNo,String operType) {
        return metCasDiagnoseMapper.deleteByPrimaryKey(inpatientNo,happenNo,operType);
    }

    @Override
    public int insert(MetCasDiagnose record) {
        return metCasDiagnoseMapper.insert(record);
    }

    @Override
    public int insertSelective(MetCasDiagnose record) {
        return metCasDiagnoseMapper.insertSelective(record);
    }

    @Override
    public MetCasDiagnose selectByPrimaryKey(String inpatientNo,Long happenNo,String operType) {
        return metCasDiagnoseMapper.selectByPrimaryKey(inpatientNo,happenNo,operType);
    }

    @Override
    public int updateByPrimaryKeySelective(MetCasDiagnose record) {
        return metCasDiagnoseMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetCasDiagnose record) {
        return metCasDiagnoseMapper.updateByPrimaryKey(record);
    }

    @Override
    public String getDiagnoseCode(String inpatientNo, String diagName) {
        return metCasDiagnoseMapper.getDiagnoseCode(inpatientNo,diagName);
    }
}
