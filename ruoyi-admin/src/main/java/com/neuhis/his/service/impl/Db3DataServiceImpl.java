package com.neuhis.his.service.impl;

import com.neuhis.his.domain.entity.VpComPatientinfo;
import com.neuhis.his.mapper.Db2DataMapper;
import com.neuhis.his.mapper.Db3DataMapper;
import com.neuhis.his.service.Db2DataService;
import com.neuhis.his.service.Db3DataService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@DataSource(value = DataSourceType.Db3)
public class Db3DataServiceImpl implements Db3DataService {

    @Resource
    private Db3DataMapper db3DataMapper;

    @Override
    public List<VpComPatientinfo> selectList(){
        //return vpComPatientinfoMapper.selectList();
        return new ArrayList<>();
    }

    @Override
    public List<Map<String, Object>> execQuery(String sql) {
        return db3DataMapper.execQuery(sql);
    }

}
