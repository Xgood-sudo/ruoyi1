package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.LogHl7PushRecord;

/**
 * 日志互联互通Mapper接口
 * 
 * @author zhangbin
 * @date 2023-11-27
 */
public interface LogHl7PushRecordMapper 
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
     * 删除日志互联互通
     * 
     * @param id 日志互联互通主键
     * @return 结果
     */
    public int deleteLogHl7PushRecordById(Long id);

    /**
     * 批量删除日志互联互通
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLogHl7PushRecordByIds(String[] ids);


    public int deleteLogHl7PushRecordHis();
}
