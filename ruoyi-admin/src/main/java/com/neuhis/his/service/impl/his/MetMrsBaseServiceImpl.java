package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.MetMrsBase;
import com.neuhis.his.mapper.his.MetMrsBaseMapper;
import com.neuhis.his.service.his.IMetMrsBaseService;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class MetMrsBaseServiceImpl implements IMetMrsBaseService {

    @Resource
    private MetMrsBaseMapper metMrsBaseMapper;

    @Override
    public int deleteByPrimaryKey(String inpatientNo) {
        return metMrsBaseMapper.deleteByPrimaryKey(inpatientNo);
    }

    @Override
    public int insert(MetMrsBase record) {
        return metMrsBaseMapper.insert(record);
    }

    @Override
    public int insertSelective(MetMrsBase record) {
        return metMrsBaseMapper.insertSelective(record);
    }

    @Override
    public MetMrsBase selectByPrimaryKey(String inpatientNo) {
        return metMrsBaseMapper.selectByPrimaryKey(inpatientNo);
    }

    @Override
    public int updateByPrimaryKeySelective(MetMrsBase record) {
        return metMrsBaseMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetMrsBase record) {
        return metMrsBaseMapper.updateByPrimaryKey(record);
    }

}
