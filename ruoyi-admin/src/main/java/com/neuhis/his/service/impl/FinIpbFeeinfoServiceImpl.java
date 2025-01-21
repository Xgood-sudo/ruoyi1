package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.FinIpbFeeinfo;
import com.neuhis.his.mapper.FinIpbFeeinfoMapper;
import com.neuhis.his.service.IFinIpbFeeinfoService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinIpbFeeinfoServiceImpl implements IFinIpbFeeinfoService {

    @Autowired
    private FinIpbFeeinfoMapper finIpbFeeinfoMapper;

    @Override
    public int deleteByPrimaryKey(String recipeNo,String feeCode,String executeDeptcode,Short balanceNo) {
        return finIpbFeeinfoMapper.deleteByPrimaryKey(recipeNo,feeCode,executeDeptcode,balanceNo);
    }

    @Override
    public int insert(FinIpbFeeinfo record) {
        return finIpbFeeinfoMapper.insert(record);
    }

    @Override
    public int insertSelective(FinIpbFeeinfo record) {
        return finIpbFeeinfoMapper.insertSelective(record);
    }

    @Override
    public FinIpbFeeinfo selectByPrimaryKey(String recipeNo,String feeCode,String executeDeptcode,Short balanceNo) {
        return finIpbFeeinfoMapper.selectByPrimaryKey(recipeNo,feeCode,executeDeptcode,balanceNo);
    }

    @Override
    public int updateByPrimaryKeySelective(FinIpbFeeinfo record) {
        return finIpbFeeinfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinIpbFeeinfo record) {
        return finIpbFeeinfoMapper.updateByPrimaryKey(record);
    }

}
