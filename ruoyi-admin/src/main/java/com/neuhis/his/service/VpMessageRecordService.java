package com.neuhis.his.service;

import com.neuhis.his.domain.entity.VpMessageRecord;

public interface VpMessageRecordService {

    int insert(VpMessageRecord record);

    int insertSelective(VpMessageRecord record);

    int deleteByPrimaryKey(String msgId);

    VpMessageRecord selectByPrimaryKey(String msgId);

    int updateByPrimaryKeySelective(VpMessageRecord record);

    int updateByPrimaryKey(VpMessageRecord record);
    int insertOrUpdateByPrimaryKey(VpMessageRecord record);

     int LogsTimerDel(String tableName, String colName, String days);
}

