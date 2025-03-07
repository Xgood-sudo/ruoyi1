package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.neuhis.his.domain.entity.his.FinOpbAccountrecord;
import com.neuhis.his.mapper.his.FinOpbAccountrecordMapper;
import com.neuhis.his.service.his.IFinOpbAccountrecordService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
public class FinOpbAccountrecordServiceImpl implements IFinOpbAccountrecordService {

    @Resource
    private FinOpbAccountrecordMapper finOpbAccountrecordMapper;

    @Override
    public int deleteByPrimaryKey(String sequenceNo) {
        return finOpbAccountrecordMapper.deleteByPrimaryKey(sequenceNo);
    }

    @Override
    public int insert(FinOpbAccountrecord record) {
        return finOpbAccountrecordMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOpbAccountrecord record) {
        return finOpbAccountrecordMapper.insertSelective(record);
    }

    @Override
    public FinOpbAccountrecord selectByPrimaryKey(String sequenceNo) {
        return finOpbAccountrecordMapper.selectByPrimaryKey(sequenceNo);
    }

    @Override
    public int updateByPrimaryKeySelective(FinOpbAccountrecord record) {
        return finOpbAccountrecordMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinOpbAccountrecord record) {
        return finOpbAccountrecordMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinOpbAccountrecord> selectList(FinOpbAccountrecord record){
        return finOpbAccountrecordMapper.selectList(record);
    }
}
