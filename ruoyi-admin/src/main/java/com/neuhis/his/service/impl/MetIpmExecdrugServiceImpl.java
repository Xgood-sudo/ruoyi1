package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.MetIpmExecdrug;
import com.neuhis.his.mapper.MetIpmExecdrugMapper;
import com.neuhis.his.service.IMetIpmExecdrugService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class MetIpmExecdrugServiceImpl implements IMetIpmExecdrugService {

    @Resource
    private MetIpmExecdrugMapper metIpmExecdrugMapper;

    @Override
    public int deleteByPrimaryKey(String execSqn) {
        return metIpmExecdrugMapper.deleteByPrimaryKey(execSqn);
    }

    @Override
    public int insert(MetIpmExecdrug record) {
        return metIpmExecdrugMapper.insert(record);
    }

    @Override
    public int insertSelective(MetIpmExecdrug record) {
        return metIpmExecdrugMapper.insertSelective(record);
    }

    @Override
    public MetIpmExecdrug selectByPrimaryKey(String execSqn) {
        return metIpmExecdrugMapper.selectByPrimaryKey(execSqn);
    }

    @Override
    public int updateByPrimaryKeySelective(MetIpmExecdrug record) {
        return metIpmExecdrugMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetIpmExecdrug record) {
        return metIpmExecdrugMapper.updateByPrimaryKey(record);
    }

}
