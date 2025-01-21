package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.neuhis.his.domain.entity.VpMessageRecord;
import com.neuhis.his.mapper.VpMessageRecordMapper;
import com.neuhis.his.service.VpMessageRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// Robin 2024-7-5
@Service("Db2")
@DataSource(value = DataSourceType.Db2)
public class Db2VpMessageRecordServiceImpl implements VpMessageRecordService {
    @Autowired
    private VpMessageRecordMapper vpMessageRecordMapper;

    @Override
    public int insert(VpMessageRecord record) {
        return vpMessageRecordMapper.insert(record);
    }

    @Override
    public int insertSelective(VpMessageRecord record) {
        return vpMessageRecordMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(String msgId) {
        return vpMessageRecordMapper.deleteByPrimaryKey(msgId);
    }

    @Override
    public VpMessageRecord selectByPrimaryKey(String msgId) {
        return vpMessageRecordMapper.selectByPrimaryKey(msgId);
    }

    @Override
    public int updateByPrimaryKeySelective(VpMessageRecord record) {
        return vpMessageRecordMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(VpMessageRecord record) {
        return vpMessageRecordMapper.updateByPrimaryKey(record);
    }

    @Override
    public int insertOrUpdateByPrimaryKey(VpMessageRecord record) {
        if(record.isInsert()){
            vpMessageRecordMapper.insert(record);
        }else{
            vpMessageRecordMapper.updateByPrimaryKey(record);
        }
        return 1;
    }
    @Override
    public int LogsTimerDel(String tableName, String colName, String days) {
        return vpMessageRecordMapper.LogsTimerDel( tableName,  colName,  days);
    }
}
