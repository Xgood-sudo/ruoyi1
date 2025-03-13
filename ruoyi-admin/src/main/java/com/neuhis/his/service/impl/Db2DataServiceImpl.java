package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.VpComPatientinfo;
import com.neuhis.his.mapper.Db2DataMapper;
import com.neuhis.his.service.Db2DataService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@DataSource(value = DataSourceType.DB2)
public class Db2DataServiceImpl implements Db2DataService {

    @Resource
    private Db2DataMapper db2DataMapper;

    @Override
    public List<VpComPatientinfo> selectList(){
        //return vpComPatientinfoMapper.selectList();
        return new ArrayList<>();
    }

    @Override
    public List<Map<String, Object>> execQuery(String sql) {
        return db2DataMapper.execQuery(sql);
    }

}
