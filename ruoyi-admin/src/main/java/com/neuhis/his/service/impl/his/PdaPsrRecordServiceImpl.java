package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.his.PdaPsrRecord;
import com.neuhis.his.mapper.his.PdaPsrRecordMapper;
import com.neuhis.his.service.his.IPdaPsrRecordService;

@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class PdaPsrRecordServiceImpl implements IPdaPsrRecordService {

    @Autowired
    private PdaPsrRecordMapper pdaPsrRecordMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return pdaPsrRecordMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(PdaPsrRecord record) {
        return pdaPsrRecordMapper.insert(record);
    }

    @Override
    public int insertSelective(PdaPsrRecord record) {
        return pdaPsrRecordMapper.insertSelective(record);
    }

    @Override
    public PdaPsrRecord selectByPrimaryKey(String id) {
        return pdaPsrRecordMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(PdaPsrRecord record) {
        return pdaPsrRecordMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(PdaPsrRecord record) {
        return pdaPsrRecordMapper.updateByPrimaryKey(record);
    }

}
