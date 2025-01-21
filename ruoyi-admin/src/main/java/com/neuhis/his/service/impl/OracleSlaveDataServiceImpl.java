package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.VpComPatientinfo;
import com.neuhis.his.mapper.OracleSlaveDataMapper;
import com.neuhis.his.service.OracleSlaveDataService;

import java.util.List;
import java.util.Map;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class OracleSlaveDataServiceImpl implements OracleSlaveDataService {

    @Autowired
    private OracleSlaveDataMapper vpComPatientinfoMapper;

    @Override
    public List<VpComPatientinfo> selectList(){
        return vpComPatientinfoMapper.selectList();
    }

    @Override
    public List<Map<String, Object>> execQuery(String sql) {
        return vpComPatientinfoMapper.execQuery(sql);
    }

}
