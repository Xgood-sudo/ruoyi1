package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.Hl7MessageRecord;
import com.neuhis.his.mapper.Hl7MessageRecordMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.neuhis.his.service.IHl7MessageRecordService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class Hl7MessageRecordServiceImpl implements IHl7MessageRecordService {

    @Resource
    private Hl7MessageRecordMapper hl7MessageRecordMapper;

    @Override
    public int insert(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.insert(record);
    }

    @Override
    public int insertSelective(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String msgId) {
        return hl7MessageRecordMapper.deleteByPrimaryKey(msgId);
    }

    @Override
    public Hl7MessageRecord selectByPrimaryKey(String msgId) {
        return hl7MessageRecordMapper.selectByPrimaryKey(msgId);
    }

    @Override
    public int updateByPrimaryKeySelective(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<Hl7MessageRecord> selectList(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.selectList(record);
    }

    @Override
    public List<Hl7MessageRecord> selectListNeedPush() {
        return hl7MessageRecordMapper.selectListNeedPush();
    }

    @Override
    public List<Hl7MessageRecord> selectListNeedPushSuccse(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.selectListNeedPushSuccse(record);
    }

    @Override
    public List<Hl7MessageRecord> selectListNeedPushFail(Hl7MessageRecord record) {
        return hl7MessageRecordMapper.selectListNeedPushFail(record);
    }

    @Override
    public int deleteHl7MessageRecordHis() {
        return hl7MessageRecordMapper.deleteHl7MessageRecordHis();
    }
}

