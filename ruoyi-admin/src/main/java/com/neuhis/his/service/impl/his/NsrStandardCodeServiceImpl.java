package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.NsrStandardCode;
import com.neuhis.his.mapper.his.NsrStandardCodeMapper;
import com.neuhis.his.service.his.INsrStandardCodeService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class NsrStandardCodeServiceImpl implements INsrStandardCodeService {

    @Autowired
    private NsrStandardCodeMapper nsrStandardCodeMapper;

    @Override
    public int deleteByPrimaryKey(String ncode) {
        return nsrStandardCodeMapper.deleteByPrimaryKey(ncode);
    }

    @Override
    public int insert(NsrStandardCode record) {
        return nsrStandardCodeMapper.insert(record);
    }

    @Override
    public int insertSelective(NsrStandardCode record) {
        return nsrStandardCodeMapper.insertSelective(record);
    }

    @Override
    public NsrStandardCode selectByPrimaryKey(String ncode) {
        return nsrStandardCodeMapper.selectByPrimaryKey(ncode);
    }

    @Override
    public int updateByPrimaryKeySelective(NsrStandardCode record) {
        return nsrStandardCodeMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(NsrStandardCode record) {
        return nsrStandardCodeMapper.updateByPrimaryKey(record);
    }

}
