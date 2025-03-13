package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.MetOpsApply;
import com.neuhis.his.mapper.his.MetOpsApplyMapper;
import com.neuhis.his.service.his.IMetOpsApplyService;
@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetOpsApplyServiceImpl implements IMetOpsApplyService {

    @Autowired
    private MetOpsApplyMapper metOpsApplyMapper;

    @Override
    public int deleteByPrimaryKey(String operationno) {
        return metOpsApplyMapper.deleteByPrimaryKey(operationno);
    }

    @Override
    public int insert(MetOpsApply record) {
        return metOpsApplyMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOpsApply record) {
        return metOpsApplyMapper.insertSelective(record);
    }

    @Override
    public MetOpsApply selectByPrimaryKey(String operationno) {
        return metOpsApplyMapper.selectByPrimaryKey(operationno);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOpsApply record) {
        return metOpsApplyMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOpsApply record) {
        return metOpsApplyMapper.updateByPrimaryKey(record);
    }

}
