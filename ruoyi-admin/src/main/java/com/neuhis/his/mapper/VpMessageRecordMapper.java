package com.neuhis.his.mapper;

import com.neuhis.his.domain.entity.VpMessageRecord;
import org.apache.ibatis.annotations.Param;

public interface VpMessageRecordMapper {
    int deleteByPrimaryKey(String msgId);

    int insert(VpMessageRecord record);

    int insertSelective(VpMessageRecord record);

    VpMessageRecord selectByPrimaryKey(String msgId);

    int updateByPrimaryKeySelective(VpMessageRecord record);

    int updateByPrimaryKey(VpMessageRecord record);

    int LogsTimerDel(@Param("logName")String logName, @Param("colName")String colName, @Param("days")String days);
}