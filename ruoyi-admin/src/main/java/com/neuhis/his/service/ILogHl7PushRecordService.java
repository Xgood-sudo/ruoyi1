package com.neuhis.his.service;

import java.util.List;

import com.neuhis.his.domain.entity.LogHl7PushRecord;

/**
 * 日志互联互通Service接口
 * 
 * @author zhangbin
 * @date 2023-11-27
 */
public interface ILogHl7PushRecordService 
{
    /**
     * 查询日志互联互通
     * 
     * @param id 日志互联互通主键
     * @return 日志互联互通
     */
    public LogHl7PushRecord selectLogHl7PushRecordById(Long id);

    /**
     * 查询日志互联互通列表
     * 
     * @param logHl7PushRecord 日志互联互通
     * @return 日志互联互通集合
     */
    public List<LogHl7PushRecord> selectLogHl7PushRecordList(LogHl7PushRecord logHl7PushRecord);

    /**
     * 新增日志互联互通
     * 
     * @param logHl7PushRecord 日志互联互通
     * @return 结果
     */
    public int insertLogHl7PushRecord(LogHl7PushRecord logHl7PushRecord);

    /**
     * 修改日志互联互通
     * 
     * @param logHl7PushRecord 日志互联互通
     * @return 结果
     */
    public int updateLogHl7PushRecord(LogHl7PushRecord logHl7PushRecord);

    /**
     * 批量删除日志互联互通
     * 
     * @param ids 需要删除的日志互联互通主键集合
     * @return 结果
     */
    public int deleteLogHl7PushRecordByIds(String ids);

    /**
     * 删除日志互联互通信息
     * 
     * @param id 日志互联互通主键
     * @return 结果
     */
    public int deleteLogHl7PushRecordById(Long id);

    public int deleteLogHl7PushRecordHis();
}
