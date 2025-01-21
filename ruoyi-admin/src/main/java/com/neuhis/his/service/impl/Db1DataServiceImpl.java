package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.VpComPatientinfo;

import com.neuhis.his.mapper.Db1DataMapper;
import com.neuhis.his.service.Db1DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@DataSource(value = DataSourceType.Db1)
public class Db1DataServiceImpl implements Db1DataService {

    @Resource
    private Db1DataMapper db1DataMapper;

    @Override
    public List<VpComPatientinfo> selectList(){
        //return vpComPatientinfoMapper.selectList();
        return new ArrayList<>();
    }

    @Override
    public List<Map<String, Object>> execQuery(String sql) {
        return db1DataMapper.execQuery(sql);
    }

}
