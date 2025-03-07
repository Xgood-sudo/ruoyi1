package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.service.his.IPhaComApplyoutService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.PhaComApplyoutMapper;
import com.neuhis.his.domain.entity.his.PhaComApplyout;
import org.springframework.transaction.annotation.Transactional;


@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class PhaComApplyoutServiceImpl implements IPhaComApplyoutService {

    @Autowired
    private PhaComApplyoutMapper phaComApplyoutMapper;

    @Override
    public int insert(PhaComApplyout record) {
        return phaComApplyoutMapper.insert(record);
    }

    @Override
    public int insertSelective(PhaComApplyout record) {
        return phaComApplyoutMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(Long applyNumber) {
        return phaComApplyoutMapper.deleteByPrimaryKey(applyNumber);
    }

    @Override
    public PhaComApplyout selectByPrimaryKey(Long applyNumber) {
        return phaComApplyoutMapper.selectByPrimaryKey(applyNumber);
    }

    @Override
    public int updateByPrimaryKeySelective(PhaComApplyout record) {
        return phaComApplyoutMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(PhaComApplyout record) {
        return phaComApplyoutMapper.updateByPrimaryKey(record);
    }
}

