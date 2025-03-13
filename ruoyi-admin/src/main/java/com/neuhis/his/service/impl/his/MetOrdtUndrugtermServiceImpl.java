package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.MetOrdtUndrugtermMapper;
import com.neuhis.his.domain.entity.his.MetOrdtUndrugterm;
import com.neuhis.his.service.his.IMetOrdtUndrugtermService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class MetOrdtUndrugtermServiceImpl implements IMetOrdtUndrugtermService {

    @Autowired
    private MetOrdtUndrugtermMapper metOrdtUndrugtermMapper;

    @Override
    public int deleteByPrimaryKey(String termId) {
        return metOrdtUndrugtermMapper.deleteByPrimaryKey(termId);
    }

    @Override
    public int insert(MetOrdtUndrugterm record) {
        return metOrdtUndrugtermMapper.insert(record);
    }

    @Override
    public int insertSelective(MetOrdtUndrugterm record) {
        return metOrdtUndrugtermMapper.insertSelective(record);
    }

    @Override
    public MetOrdtUndrugterm selectByPrimaryKey(String termId) {
        return metOrdtUndrugtermMapper.selectByPrimaryKey(termId);
    }

    @Override
    public int updateByPrimaryKeySelective(MetOrdtUndrugterm record) {
        return metOrdtUndrugtermMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MetOrdtUndrugterm record) {
        return metOrdtUndrugtermMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<MetOrdtUndrugterm> selectList(MetOrdtUndrugterm record){
        return metOrdtUndrugtermMapper.selectList(record);
    }

    @Override
    public String selectSeq(){
        return metOrdtUndrugtermMapper.selectSeq();
    }
}
