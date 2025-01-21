package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.LogPushRecord;

/**
 * 推送日志Mapper接口
 * 
 * @author zhangbin
 * @date 2023-12-04
 */
public interface LogPushRecordMapper 
{
    /**
     * 查询推送日志
     * 
     * @param id 推送日志主键
     * @return 推送日志
     */
    public LogPushRecord selectLogPushRecordById(Long id);

    /**
     * 查询推送日志列表
     * 
     * @param logPushRecord 推送日志
     * @return 推送日志集合
     */
    public List<LogPushRecord> selectLogPushRecordList(LogPushRecord logPushRecord);

    /**
     * 新增推送日志
     * 
     * @param logPushRecord 推送日志
     * @return 结果
     */
    public int insertLogPushRecord(LogPushRecord logPushRecord);

    /**
     * 修改推送日志
     * 
     * @param logPushRecord 推送日志
     * @return 结果
     */
    public int updateLogPushRecord(LogPushRecord logPushRecord);

    /**
     * 删除推送日志
     * 
     * @param id 推送日志主键
     * @return 结果
     */
    public int deleteLogPushRecordById(Long id);

    /**
     * 批量删除推送日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLogPushRecordByIds(String[] ids);

    public int deleteLogPushRecordHis();
}
