package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.MetOpsArrangeMapper;
import com.neuhis.his.domain.entity.his.MetOpsArrange;
import com.neuhis.his.service.his.IMetOpsArrangeService;

import java.util.List;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class MetOpsArrangeServiceImpl implements IMetOpsArrangeService {

    @Autowired
    private MetOpsArrangeMapper metOpsArrangeMapper;

    @Override
    public int insert(MetOpsArrange record) {
        return metOpsArrangeMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOpsArrange record) {
        return metOpsArrangeMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String operationno, String roleCode, String emplCode) {
        return metOpsArrangeMapper.deleteByPrimaryKey(operationno, roleCode, emplCode);
    }

    @Override
    public MetOpsArrange selectByPrimaryKey(String operationno, String roleCode, String emplCode) {
        return metOpsArrangeMapper.selectByPrimaryKey(operationno, roleCode, emplCode);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOpsArrange record) {
        return metOpsArrangeMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOpsArrange record) {
        return metOpsArrangeMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetOpsArrange> selectList(MetOpsArrange record) {
        return metOpsArrangeMapper.selectList(record);
    }
}

