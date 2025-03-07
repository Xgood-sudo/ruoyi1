package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.MetIpmExecundrug;
import com.neuhis.his.mapper.his.MetIpmExecundrugMapper;
import com.neuhis.his.service.his.IMetIpmExecundrugService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class MetIpmExecundrugServiceImpl implements IMetIpmExecundrugService {

    @Resource
    private MetIpmExecundrugMapper metIpmExecundrugMapper;

    @Override
    public int deleteByPrimaryKey(String execSqn) {
        return metIpmExecundrugMapper.deleteByPrimaryKey(execSqn);
    }

    @Override
    public int insert(MetIpmExecundrug record) {
        return metIpmExecundrugMapper.insert(record);
    }

    @Override
    public int insertSelective(MetIpmExecundrug record) {
        return metIpmExecundrugMapper.insertSelective(record);
    }

    @Override
    public MetIpmExecundrug selectByPrimaryKey(String execSqn) {
        return metIpmExecundrugMapper.selectByPrimaryKey(execSqn);
    }

    @Override
    public int updateByPrimaryKeySelective(MetIpmExecundrug record) {
        return metIpmExecundrugMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetIpmExecundrug record) {
        return metIpmExecundrugMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetIpmExecundrug> selectList(MetIpmExecundrug record) {
        return metIpmExecundrugMapper.selectList(record);
    }

}
