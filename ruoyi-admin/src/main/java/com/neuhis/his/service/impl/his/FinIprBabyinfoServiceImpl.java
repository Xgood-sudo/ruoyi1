package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.FinIprBabyinfoMapper;
import com.neuhis.his.domain.entity.his.FinIprBabyinfo;
import com.neuhis.his.service.his.IFinIprBabyinfoService;
@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinIprBabyinfoServiceImpl implements IFinIprBabyinfoService {

    @Autowired
    private FinIprBabyinfoMapper finIprBabyinfoMapper;

    @Override
    public int deleteByPrimaryKey(String inpatientNo,Integer happenNo) {
        return finIprBabyinfoMapper.deleteByPrimaryKey(inpatientNo,happenNo);
    }

    @Override
    public int insert(FinIprBabyinfo record) {
        return finIprBabyinfoMapper.insert(record);
    }

    @Override
    public int insertSelective(FinIprBabyinfo record) {
        return finIprBabyinfoMapper.insertSelective(record);
    }

    @Override
    public FinIprBabyinfo selectByPrimaryKey(String inpatientNo,Integer happenNo) {
        return finIprBabyinfoMapper.selectByPrimaryKey(inpatientNo,happenNo);
    }

    @Override
    public int updateByPrimaryKeySelective(FinIprBabyinfo record) {
        return finIprBabyinfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinIprBabyinfo record) {
        return finIprBabyinfoMapper.updateByPrimaryKey(record);
    }

}
