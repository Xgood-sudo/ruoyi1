package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.dto.ComUndrugZtFeeGroupItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.FinComUndrugztinfo;
import com.neuhis.his.mapper.his.FinComUndrugztinfoMapper;
import com.neuhis.his.service.his.IFinComUndrugztinfoService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinComUndrugztinfoServiceImpl implements IFinComUndrugztinfoService {

    @Autowired
    private FinComUndrugztinfoMapper finComUndrugztinfoMapper;

    @Override
    public int deleteByPrimaryKey(String packageCode,String itemCode) {
        return finComUndrugztinfoMapper.deleteByPrimaryKey(packageCode,itemCode);
    }

    @Override
    public int insert(FinComUndrugztinfo record) {
        return finComUndrugztinfoMapper.insert(record);
    }

    @Override
    public int insertSelective(FinComUndrugztinfo record) {
        return finComUndrugztinfoMapper.insertSelective(record);
    }

    @Override
    public FinComUndrugztinfo selectByPrimaryKey(String packageCode,String itemCode) {
        return finComUndrugztinfoMapper.selectByPrimaryKey(packageCode,itemCode);
    }

    @Override
    public int updateByPrimaryKeySelective(FinComUndrugztinfo record) {
        return finComUndrugztinfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinComUndrugztinfo record) {
        return finComUndrugztinfoMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinComUndrugztinfo> selectList(FinComUndrugztinfo record) {
        return finComUndrugztinfoMapper.selectList(record);
    }

    @Override
    public List<ComUndrugZtFeeGroupItem> selectFeeListGroupbyFeeCode(String packageCode) {
        return finComUndrugztinfoMapper.selectFeeListGroupbyFeeCode(packageCode);
    }

    @Override
    public String selectSeq(){
        return finComUndrugztinfoMapper.selectSeq();
    }
}
