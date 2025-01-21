package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.LogShfPushRecord;

/**
 * 日志审方Mapper接口
 * 
 * @author zhangbin
 * @date 2023-11-27
 */
public interface LogShfPushRecordMapper 
{
    /**
     * 查询日志审方
     * 
     * @param id 日志审方主键
     * @return 日志审方
     */
    public LogShfPushRecord selectLogShfPushRecordById(Long id);

    /**
     * 查询日志审方列表
     * 
     * @param logShfPushRecord 日志审方
     * @return 日志审方集合
     */
    public List<LogShfPushRecord> selectLogShfPushRecordList(LogShfPushRecord logShfPushRecord);

    /**
     * 新增日志审方
     * 
     * @param logShfPushRecord 日志审方
     * @return 结果
     */
    public int insertLogShfPushRecord(LogShfPushRecord logShfPushRecord);

    /**
     * 修改日志审方
     * 
     * @param logShfPushRecord 日志审方
     * @return 结果
     */
    public int updateLogShfPushRecord(LogShfPushRecord logShfPushRecord);

    /**
     * 删除日志审方
     * 
     * @param id 日志审方主键
     * @return 结果
     */
    public int deleteLogShfPushRecordById(Long id);

    /**
     * 批量删除日志审方
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLogShfPushRecordByIds(String[] ids);

    public int deleteLogShfPushRecordHis();
}
